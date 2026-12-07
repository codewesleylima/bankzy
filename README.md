# Bankzy

API em Java 25, Spring Boot 4.2 e Gradle. O projeto ainda está no início: por enquanto contém o bootstrap da aplicação e um teste de inicialização.

## Executar e testar

No Windows, com Java 25 instalado:

```powershell
.\gradlew.bat clean check bootJar
```

O teste Gradle isolado usa H2 em memória. Para validar a aplicação com o PostgreSQL exclusivo do Bankzy, use o Docker Desktop e execute:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-local.ps1 -TestOnly
```

O script cria `.env` com uma senha aleatória na primeira execução, inicia o serviço `db` de `compose.yaml`, aguarda o banco ficar saudável e executa o teste de conexão com PostgreSQL. Para iniciar a API com esse mesmo banco:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-local.ps1
Invoke-RestMethod http://localhost:8080/actuator/health
```

Execute a consulta HTTP em outro terminal enquanto a API estiver aberta. O banco usa `bankzy`/`bankzy_app` em `localhost:55432` e persiste no volume `bankzy_bankzy_postgres_data`. A senha fica só no `.env`, ignorado pelo Git. `docker compose down` para o container sem apagar os dados. Os testes da CI continuam usando um PostgreSQL temporário e exclusivo do runner. Ainda não há tabelas de negócio; o modelo e as migrações serão definidos com os primeiros recursos da API.

## Fluxo de branches e CI

O caminho até a versão principal é `feature/<descricao> → develop → release/vX.Y.Z → main`. `develop` reúne as funcionalidades; cada branch `release` identifica uma versão de homologação. Não existe branch `prod` separada. O merge de cada PR é manual. Depois de um push validado em `feature/*`, o workflow abre o PR para `develop`. Depois do merge validado em `develop`, cria a próxima `release/vX.Y.Z` a partir de `main` e abre o PR de `develop` para essa release. Depois do merge validado na release, abre o PR para `main`. O merge final cria a tag `vX.Y.Z` no commit de `main`.

O número da próxima release usa SemVer: `feat:` incrementa **minor**, `fix:` e demais mudanças incrementam **patch**, `BREAKING CHANGE`, `feat!:` ou o rótulo `semver:major` incrementam **major**. O rótulo `semver:minor` também força minor. As mensagens dos commits do PR de feature são examinadas, e a maior versão anterior é obtida das branches `release/v*` e tags `v*`. A primeira funcionalidade gera `v0.1.0`. Não reutilize uma versão já publicada.

Há **um workflow** em `.github/workflows/ci.yml`. Pushes em `feature/*`, `develop` e `release/*`, além de PRs para os três destinos protegidos, validam a rota, build, testes com PostgreSQL, `bootJar`, cobertura, vulnerabilidades, segredos e configuração. A revisão de dependências roda em PRs. O push final em `main` apenas registra a tag; o PR de release para `main` é validado antes do merge.

O workflow valida build e `bootJar`, inicialização com PostgreSQL real em um serviço temporário do runner, teste de conexão, dependências adicionadas, vulnerabilidades de severidade alta ou crítica, segredos e configuração. As ações de terceiros estão fixadas em commits completos. O grafo de dependências e os alertas do GitHub estão habilitados.

Os arquivos `.github/rulesets/*.json` registram as proteções para `develop`, `release/*` e `main`: merge somente por PR, checks de rota e verificação obrigatórios, sem exigir aprovação de outra pessoa. Revisão por colegas continua recomendada. A Action usa permissão de escrita somente no job que cria branches e PRs ou registra a tag.

PRs abertos pelo `GITHUB_TOKEN` podem mostrar **Approve workflows to run** no GitHub. Nesse caso, alguém com acesso de escrita precisa liberar a execução uma vez para aquele PR. Para eliminar essa intervenção, configure futuramente um GitHub App específico para promoção, com acesso mínimo a Contents e Pull requests, e substitua o token do job de promoção.

O gate JaCoCo exige **90% das linhas do código de negócio** quando houver classes além do bootstrap `BankzyApplication`. Atualmente ele informa `N/A`, pois não existe código de negócio a medir. Esse resultado não deve ser apresentado como 90% de cobertura.

Ainda não existem endpoints, infraestrutura, deploy nem observabilidade no repositório. Regressão HTTP, Terraform, integração externa e validação de telemetria serão acrescentados quando houver implementações reais para verificar. Nenhum recurso AWS é criado por este CI.
