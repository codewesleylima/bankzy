"""Validate Bankzy's branch route and create versioned promotion PRs."""

import json
import os
import re
import sys
import urllib.error
import urllib.parse
import urllib.request


FEATURE = re.compile(r"feature/[a-z0-9][a-z0-9._/-]*\Z")
RELEASE = re.compile(r"release/v(\d+)\.(\d+)\.(\d+)\Z")
FLOW = "feature/<descricao> → develop → release/vX.Y.Z → main"


def route(source, target):
    allowed = ((target == "develop" and FEATURE.fullmatch(source))
               or (RELEASE.fullmatch(target) and source == "develop")
               or (target == "main" and RELEASE.fullmatch(source)))
    if not allowed:
        raise ValueError(f"Rota proibida: {source} → {target}. Fluxo correto: {FLOW}")


def bump(version, title, labels):
    major, minor, patch = version
    names = {str(label).lower() for label in labels}
    if ("semver:major" in names or "breaking" in names
            or re.search(r"\bBREAKING CHANGE\b|^[a-z]+(?:\([^)]+\))?!:", title, re.I | re.M)):
        return major + 1, 0, 0
    if "semver:minor" in names or re.search(r"^feat(?:\([^)]+\))?:", title, re.I | re.M):
        return major, minor + 1, 0
    return major, minor, patch + 1


def request(method, path, body=None):
    repo = os.environ["GITHUB_REPOSITORY"]
    token = os.environ["GH_TOKEN"]
    data = json.dumps(body).encode("utf-8") if body is not None else None
    headers = {"Authorization": f"Bearer {token}",
               "Accept": "application/vnd.github+json",
               "X-GitHub-Api-Version": "2022-11-28",
               "User-Agent": "bankzy-ci"}
    if data is not None:
        headers["Content-Type"] = "application/json"
    call = urllib.request.Request(f"https://api.github.com/repos/{repo}/{path}",
                                  data=data, headers=headers, method=method)
    with urllib.request.urlopen(call, timeout=30) as response:
        return json.load(response)


def branch(name):
    try:
        return request("GET", f"branches/{urllib.parse.quote(name, safe='')}")
    except urllib.error.HTTPError as error:
        if error.code == 404:
            return None
        raise


def latest_version():
    refs = request("GET", "git/matching-refs/heads/release/v")
    branches = [RELEASE.fullmatch(ref["ref"].removeprefix("refs/heads/")) for ref in refs]
    branch_versions = [tuple(map(int, match.groups())) for match in branches if match]
    tags = request("GET", "git/matching-refs/tags/v")
    tag_versions = [RELEASE.fullmatch("release/" + ref["ref"].removeprefix("refs/tags/")) for ref in tags]
    return max(branch_versions + [tuple(map(int, match.groups())) for match in tag_versions if match],
               default=(0, 0, 0))


def ensure_branch(name):
    if branch(name):
        return
    base = branch("main")
    if not base:
        raise RuntimeError("A branch main não existe")
    request("POST", "git/refs", {"ref": f"refs/heads/{name}", "sha": base["commit"]["sha"]})
    print(f"Release criada: {name}")


def open_pr(head, base, title):
    owner = os.environ["GITHUB_REPOSITORY"].split("/")[0]
    query = urllib.parse.urlencode({"state": "open", "head": f"{owner}:{head}",
                                    "base": base, "per_page": 100})
    existing = request("GET", f"pulls?{query}")
    if existing:
        print(f"PR existente: {existing[0]['html_url']}")
        return
    if not branch(head) or not branch(base):
        raise RuntimeError(f"Branch ausente para PR {head} → {base}")
    comparison = request("GET", f"compare/{urllib.parse.quote(base, safe='')}...{urllib.parse.quote(head, safe='')}")
    if comparison["ahead_by"] == 0:
        print(f"Sem commits para promover de {head} para {base}")
        return
    pr = request("POST", "pulls", {"head": head, "base": base, "title": title,
                                    "body": f"Promoção automática após validação da esteira.\n\nFluxo: {FLOW}\n\nO merge requer revisão manual."})
    print(f"PR criado: {pr['html_url']}")


def merged_pr(sha, base):
    pulls = request("GET", f"commits/{sha}/pulls?per_page=100")
    matches = [pr for pr in pulls if pr.get("merged_at") and pr["base"]["ref"] == base
               and pr.get("merge_commit_sha") == sha]
    if not matches:
        raise RuntimeError(f"Push em {base} não veio do merge de um PR; promoção interrompida")
    pr = matches[0]
    route(pr["head"]["ref"], base)
    return pr


def promote(ref, event):
    if FEATURE.fullmatch(ref):
        open_pr(ref, "develop", f"integrate: {ref} → develop")
        return
    if ref == "develop" or RELEASE.fullmatch(ref):
        if event.get("created"):
            return
        pr = merged_pr(event["after"], ref)
        if ref == "develop":
            commits = request("GET", f"pulls/{pr['number']}/commits?per_page=100")
            text = "\n".join([pr["title"]] + [entry["commit"]["message"] for entry in commits])
            labels = [label["name"] for label in pr.get("labels", [])]
            version = bump(latest_version(), text, labels)
            release = "release/v" + ".".join(map(str, version))
            ensure_branch(release)
            open_pr("develop", release, f"release: {release}")
        else:
            open_pr(ref, "main", f"promote: {ref} → main")


def tag(event):
    if event.get("created"):
        return
    pr = merged_pr(event["after"], "main")
    version = pr["head"]["ref"].removeprefix("release/")
    tag_ref = f"refs/tags/{version}"
    try:
        existing = request("GET", f"git/ref/tags/{version}")
    except urllib.error.HTTPError as error:
        if error.code != 404:
            raise
        existing = None
    if existing:
        if existing["object"]["sha"] != event["after"]:
            raise RuntimeError(f"A tag {version} já existe em outro commit")
        print(f"Tag existente: {version}")
        return
    request("POST", "git/refs", {"ref": tag_ref, "sha": event["after"]})
    print(f"Tag criada: {version}")


def main():
    command = sys.argv[1]
    if command == "route":
        _, _, event_name, source, target = sys.argv
        if event_name == "pull_request":
            route(source, target)
        elif event_name == "push" and not (FEATURE.fullmatch(source) or source in ("develop", "main") or RELEASE.fullmatch(source)):
            raise ValueError(f"Branch inválida: {source}. Fluxo correto: {FLOW}")
        print("Rota válida")
    elif command in ("promote", "tag"):
        with open(os.environ["GITHUB_EVENT_PATH"], encoding="utf-8") as file:
            event = json.load(file)
        if command == "promote":
            promote(os.environ["GITHUB_REF_NAME"], event)
        else:
            tag(event)
    else:
        raise ValueError(command)


if __name__ == "__main__":
    try:
        main()
    except (ValueError, RuntimeError) as error:
        print(f"::error::{error}", file=sys.stderr)
        sys.exit(1)
