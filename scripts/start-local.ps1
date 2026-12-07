param(
    [switch]$TestOnly
)

$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path -Parent $PSScriptRoot
$envFile = Join-Path $projectRoot '.env'

if (-not (Test-Path -LiteralPath $envFile)) {
    $bytes = New-Object byte[] 24
    $generator = [System.Security.Cryptography.RandomNumberGenerator]::Create()
    try {
        $generator.GetBytes($bytes)
    } finally {
        $generator.Dispose()
    }
    $password = [Convert]::ToBase64String($bytes).TrimEnd('=').Replace('+', '-').Replace('/', '_')
    Set-Content -LiteralPath $envFile -Value "BANKZY_DB_PASSWORD=$password" -Encoding Ascii -NoNewline
}

$passwordLine = Get-Content -LiteralPath $envFile | Where-Object { $_ -match '^BANKZY_DB_PASSWORD=' } | Select-Object -First 1
if (-not $passwordLine) {
    throw 'Defina BANKZY_DB_PASSWORD no arquivo .env.'
}
$password = $passwordLine.Substring('BANKZY_DB_PASSWORD='.Length).Trim()
if ($password.Length -lt 16 -or $password -eq 'troque-por-uma-senha-forte') {
    throw 'BANKZY_DB_PASSWORD deve ter pelo menos 16 caracteres e não pode ser o valor de exemplo.'
}

$env:SPRING_DATASOURCE_URL = 'jdbc:postgresql://localhost:55432/bankzy'
$env:SPRING_DATASOURCE_USERNAME = 'bankzy_app'
$env:SPRING_DATASOURCE_PASSWORD = $password
$env:BANKZY_EXPECT_DB = 'PostgreSQL'
$env:BANKZY_EXPECT_DB_NAME = 'bankzy'

Push-Location $projectRoot
try {
    docker compose up -d --wait db
    if ($LASTEXITCODE -ne 0) {
        throw 'Falha ao iniciar o PostgreSQL do Bankzy.'
    }

    if ($TestOnly) {
        & .\gradlew.bat test --no-daemon
    } else {
        & .\gradlew.bat bootRun --no-daemon
    }
    if ($LASTEXITCODE -ne 0) {
        throw 'Falha ao executar o Bankzy.'
    }
} finally {
    Pop-Location
}
