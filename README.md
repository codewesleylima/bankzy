# Bankzy

API em Java 25, Spring Boot 4.2 e Gradle. A branch de funcionalidades contém os modelos de usuário, repositório, serviço de criação de conta e endpoint de cadastro.

## Banco local

O projeto usa um MySQL exclusivo em Docker: banco `bankzy`, usuário `bankzy_app`, porta local `3307` e volume persistente próprio. O script gera senhas únicas no `.env`, copia o template para o `application.properties` local e inicia o banco. Esses dois arquivos locais são ignorados pelo Git.

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-local.ps1 -TestOnly
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-local.ps1
```

O primeiro comando valida o contexto Spring e a conexão; o segundo inicia a API. Para conectar a outro MySQL, configure `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD`. O arquivo `src/main/resources/application.properties.example` explica os campos em inglês. O `ddl-auto=update` é usado somente no protótipo local; um deploy exigirá migrações controladas.

## Fluxo de branches e CI

O fluxo é `feature/<descricao> → develop → release/vX.Y.Z → main`. Cada push em `feature/*` executa a esteira. **Depois de passar**, a Action abre ou reutiliza automaticamente o PR para `develop`; o merge é manual. Depois do merge em `develop`, a automação cria a próxima release SemVer e o PR de homologação. Depois do merge na release, cria o PR para `main`. O merge final registra a tag `vX.Y.Z`.

Os PRs para `develop`, `release/*` e `main` exigem os checks de rota, build, testes e segurança e **uma aprovação** de alguém com acesso de escrita. O autor não pode aprovar o próprio PR. Os arquivos `.github/rulesets/*.json` guardam as regras. PRs abertos pelo `GITHUB_TOKEN` podem exigir uma liberação adicional para executar a Action.

A CI usa PostgreSQL temporário para validar conexão e persistência, além de build, `bootJar`, vulnerabilidades, segredos, configuração e pelo menos 90% de cobertura das linhas de código de negócio. A revisão de dependências roda nos PRs. O MySQL local é validado pelo script acima. Nenhum recurso AWS é criado por esse workflow.

O versionamento segue SemVer: `feat:` incrementa minor, `fix:` e demais mudanças incrementam patch, e `BREAKING CHANGE` ou `!` incrementam major. Os rótulos `semver:major` e `semver:minor` permitem definir explicitamente o incremento.
