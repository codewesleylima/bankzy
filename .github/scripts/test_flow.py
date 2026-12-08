"""Regression checks for route, SemVer and safe promotion."""

import unittest
from unittest.mock import patch

import flow


class FlowTests(unittest.TestCase):
    def test_only_expected_pr_routes_are_allowed(self):
        for source, target in [("feature/contas", "develop"), ("develop", "release/v0.1.0"),
                               ("release/v0.1.0", "main")]:
            flow.route(source, target)
        for source, target in [("feature/contas", "main"), ("develop", "main"),
                               ("feature/contas", "release/v0.1.0"),
                               ("release/v0.1.0", "develop")]:
            with self.assertRaises(ValueError):
                flow.route(source, target)

    def test_semver(self):
        self.assertEqual(flow.bump((0, 0, 0), "feat(api): criar conta", []), (0, 1, 0))
        self.assertEqual(flow.bump((0, 1, 0), "fix(api): corrigir", []), (0, 1, 1))
        self.assertEqual(flow.bump((0, 1, 1), "feat(api)!: alterar contrato", []), (1, 0, 0))
        self.assertEqual(flow.bump((1, 0, 0), "docs: explicar", ["semver:minor"]), (1, 1, 0))

    def test_feature_push_creates_develop_pr(self):
        with patch.object(flow, "open_pr") as opened:
            flow.promote("feature/contas", {"after": "abc"})
            opened.assert_called_once_with("feature/contas", "develop", "integrate: feature/contas → develop")

    def test_develop_merge_creates_versioned_release(self):
        pr = {"number": 7, "title": "integrate: feature/contas → develop", "labels": []}
        commits = [{"commit": {"message": "feat(contas): criar endpoint"}}]
        with patch.object(flow, "merged_pr", return_value=pr), \
             patch.object(flow, "request", return_value=commits), \
             patch.object(flow, "latest_version", return_value=(0, 1, 0)), \
             patch.object(flow, "ensure_branch") as ensure, \
             patch.object(flow, "open_pr") as opened:
            flow.promote("develop", {"after": "abc", "created": False})
            ensure.assert_called_once_with("release/v0.2.0")
            opened.assert_called_once_with("develop", "release/v0.2.0", "release: release/v0.2.0")

    def test_release_merge_creates_main_pr(self):
        with patch.object(flow, "merged_pr"), patch.object(flow, "open_pr") as opened:
            flow.promote("release/v0.2.0", {"after": "abc", "created": False})
            opened.assert_called_once_with("release/v0.2.0", "main", "promote: release/v0.2.0 → main")

    def test_direct_environment_push_does_not_promote(self):
        with patch.object(flow, "request", return_value=[]), patch.object(flow, "open_pr") as opened:
            with self.assertRaises(RuntimeError):
                flow.promote("develop", {"after": "abc", "created": False})
            opened.assert_not_called()

    def test_tag_matches_main_merge_commit(self):
        pr = {"head": {"ref": "release/v0.2.0"}}
        with patch.object(flow, "merged_pr", return_value=pr), \
             patch.object(flow, "request", side_effect=[__import__("urllib.error").error.HTTPError("", 404, "", {}, None), {}]) as request:
            flow.tag({"after": "abc", "created": False})
            request.assert_any_call("POST", "git/refs", {"ref": "refs/tags/v0.2.0", "sha": "abc"})


if __name__ == "__main__":
    unittest.main()
