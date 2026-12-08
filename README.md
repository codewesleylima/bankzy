# Bankzy

## Banco local

O projeto usa um MySQL exclusivo em Docker: banco `bankzy`, usuário `bankzy_app`, porta local `3307` e volume persistente próprio. O script gera senhas únicas no `.env`, copia o template para o `application.properties` local e inicia o banco. Esses dois arquivos locais são ignorados pelo Git.

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-local.ps1 -TestOnly
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-local.ps1
```

O primeiro comando valida o contexto Spring e a conexão; o segundo inicia a aplicação. Para conectar a outro MySQL, preencha `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD` no seu ambiente. O arquivo `src/main/resources/application.properties.example` explica cada campo em inglês. A opção local `ddl-auto=update` serve apenas para o protótipo; antes de publicar, o esquema precisará de migrações controladas.
