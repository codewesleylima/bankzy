# Bankzy

API em Java 25, Spring Boot 4.2 e Gradle. O projeto ainda está no início: por enquanto contém o bootstrap da aplicação e um teste de inicialização.

## Executar e testar

No Windows, com Java 25 instalado:

```powershell
.\gradlew.bat clean check bootJar
```

O teste local usa H2 em memória e verifica a conexão. Para executar a aplicação fora dos testes, configure `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD` para um PostgreSQL disponível.

## CI

Há **um workflow** em `.github/workflows/ci.yml`. Um push em `feature/<descricao>` executa a esteira. Um PR para `main` também executa a esteira e só aceita origem `feature/<descricao>`.

O workflow valida build e `bootJar`, inicialização com PostgreSQL real em um serviço temporário do runner, teste de conexão, dependências adicionadas, vulnerabilidades de severidade alta ou crítica, segredos e configuração. As ações de terceiros estão fixadas em commits completos. O grafo de dependências e os alertas do GitHub estão habilitados.

O arquivo `.github/rulesets/main.json` registra a proteção aplicada no GitHub: integração em `main` apenas por PR, checks de rota e verificação obrigatórios, sem exigir aprovação de outra pessoa. Revisão por colegas continua recomendada.

O gate JaCoCo exige **90% das linhas do código de negócio** quando houver classes além do bootstrap `BankzyApplication`. Atualmente ele informa `N/A`, pois não existe código de negócio a medir. Esse resultado não deve ser apresentado como 90% de cobertura.

Ainda não existem endpoints, infraestrutura, deploy nem observabilidade no repositório. Regressão HTTP, Terraform, integração externa e validação de telemetria serão acrescentados quando houver implementações reais para verificar. Nenhum recurso AWS é criado por este CI.
