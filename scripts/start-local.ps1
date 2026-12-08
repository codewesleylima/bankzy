param([switch]$TestOnly)

$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path -Parent $PSScriptRoot
$envFile = Join-Path $projectRoot '.env'
$propertiesFile = Join-Path $projectRoot 'src\main\resources\application.properties'
$templateFile = Join-Path $projectRoot 'src\main\resources\application.properties.example'

function New-LocalPassword {
    $bytes = New-Object byte[] 24
    $generator = [System.Security.Cryptography.RandomNumberGenerator]::Create()
    try { $generator.GetBytes($bytes) } finally { $generator.Dispose() }
    return [Convert]::ToBase64String($bytes).TrimEnd('=').Replace('+', '-').Replace('/', '_')
}

if (-not (Test-Path -LiteralPath $envFile)) {
    $appPassword = New-LocalPassword
    $rootPassword = New-LocalPassword
    @("BANKZY_DB_PASSWORD=$appPassword", "BANKZY_DB_ROOT_PASSWORD=$rootPassword") |
        Set-Content -LiteralPath $envFile -Encoding Ascii
}
if (-not (Test-Path -LiteralPath $propertiesFile)) {
    Copy-Item -LiteralPath $templateFile -Destination $propertiesFile
}

$values = @{}
Get-Content -LiteralPath $envFile | ForEach-Object {
    if ($_ -match '^([A-Z_]+)=(.+)$') { $values[$Matches[1]] = $Matches[2] }
}
foreach ($key in @('BANKZY_DB_PASSWORD', 'BANKZY_DB_ROOT_PASSWORD')) {
    if (-not $values.ContainsKey($key) -or $values[$key].Length -lt 16 -or
        $values[$key].StartsWith('replace-with-')) {
        throw "Set a unique password for $key in .env."
    }
}

$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://localhost:3307/bankzy'
$env:SPRING_DATASOURCE_USERNAME = 'bankzy_app'
$env:SPRING_DATASOURCE_PASSWORD = $values['BANKZY_DB_PASSWORD']
$env:BANKZY_DDL_AUTO = 'update'
$env:BANKZY_EXPECT_DB = 'MySQL'
$env:BANKZY_EXPECT_DB_NAME = 'bankzy'

Push-Location $projectRoot
try {
    docker compose up -d --wait db
    if ($LASTEXITCODE -ne 0) { throw 'MySQL did not start.' }
    if ($TestOnly) {
        & .\gradlew.bat clean check bootJar --no-daemon
    } else {
        & .\gradlew.bat bootRun --no-daemon
    }
    if ($LASTEXITCODE -ne 0) { throw 'Bankzy did not start successfully.' }
} finally {
    Pop-Location
}
