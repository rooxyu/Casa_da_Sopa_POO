param([ValidateRange(1, 65535)][int]$Porta = 8080)

$ErrorActionPreference = 'Stop'
$baseUrl = "http://127.0.0.1:$Porta"

function Testar-Api {
    try {
        $resposta = Invoke-WebRequest -Uri "$baseUrl/produtos" -UseBasicParsing -TimeoutSec 2
        return ([int]$resposta.StatusCode -eq 200 -and $resposta.Content.TrimStart().StartsWith('['))
    } catch { return $false }
}

if (Testar-Api) {
    Write-Host "A API já está disponível em $baseUrl"
    return
}

# Corrige JAVA_HOME somente neste terminal, caso ele aponte para um instalador.
$javaExe = $null
if ($env:JAVA_HOME) {
    $candidato = Join-Path $env:JAVA_HOME 'bin\java.exe'
    if (Test-Path -LiteralPath $candidato -PathType Leaf) { $javaExe = $candidato }
}
if (-not $javaExe) {
    $javaComando = Get-Command java.exe -ErrorAction SilentlyContinue
    if ($javaComando) {
        $javaExe = $javaComando.Source
        $env:JAVA_HOME = Split-Path -Parent (Split-Path -Parent $javaExe)
    }
}
if (-not $javaExe) { throw 'Java não encontrado. Instale ou configure o JDK 21.' }

$jar = Join-Path $PSScriptRoot 'build\libs\casa-da-sopa-api-1.0.0.jar'
$precisaCompilar = -not (Test-Path -LiteralPath $jar)
if (-not $precisaCompilar) {
    $dataJar = (Get-Item -LiteralPath $jar).LastWriteTimeUtc
    $entradas = @(Get-ChildItem -LiteralPath (Join-Path $PSScriptRoot 'src\main') -Recurse -File)
    $entradas += Get-Item -LiteralPath (Join-Path $PSScriptRoot 'build.gradle'), (Join-Path $PSScriptRoot 'settings.gradle')
    $precisaCompilar = @($entradas | Where-Object { $_.LastWriteTimeUtc -gt $dataJar }).Count -gt 0
}
if ($precisaCompilar) {
    Write-Host 'Preparando o executável da API. Aguarde a compilação...'
    Push-Location -LiteralPath $PSScriptRoot
    try {
        & (Join-Path $PSScriptRoot 'gradlew.bat') bootJar --console=plain --no-daemon
        if ($LASTEXITCODE -ne 0) { throw 'A compilação falhou. Confira a mensagem do Gradle acima.' }
    } finally { Pop-Location }
}

$runtime = Join-Path $PSScriptRoot '.runtime'
New-Item -ItemType Directory -Path $runtime -Force | Out-Null
$marca = Get-Date -Format 'yyyyMMdd-HHmmss-fff'
$saida = Join-Path $runtime "api-$marca.log"
$erros = Join-Path $runtime "api-$marca.erros.log"
$argumentos = @('-jar', ('"' + $jar + '"'), "--server.port=$Porta")
$processo = Start-Process -FilePath $javaExe -ArgumentList $argumentos `
    -WorkingDirectory $PSScriptRoot -WindowStyle Hidden -PassThru `
    -RedirectStandardOutput $saida -RedirectStandardError $erros
@{
    Id = $processo.Id
    InicioUtc = $processo.StartTime.ToUniversalTime().ToString('o')
    Porta = $Porta
    Log = $saida
} | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $runtime "api-$Porta.json") -Encoding UTF8

Write-Host "Iniciando API e banco H2 em $baseUrl ..."
for ($tentativa = 0; $tentativa -lt 90; $tentativa++) {
    $processo.Refresh()
    if ($processo.HasExited) {
        if (Test-Path -LiteralPath $saida) { Get-Content -LiteralPath $saida -Tail 12 | Write-Host }
        if (Test-Path -LiteralPath $erros) { Get-Content -LiteralPath $erros -Tail 12 | Write-Host }
        throw "A API encerrou antes de iniciar. Consulte os logs em $runtime"
    }
    if (Testar-Api) {
        Write-Host "API pronta. Swagger: $baseUrl/swagger-ui.html"
        Write-Host 'A API continuará ligada em segundo plano. Para parar: .\parar-api.ps1'
        return
    }
    Start-Sleep -Milliseconds 500
}
throw "A API ainda não respondeu. Consulte o log: $saida"
