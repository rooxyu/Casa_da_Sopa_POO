param([ValidateRange(1, 65535)][int]$Porta = 8080)

$ErrorActionPreference = 'Stop'
$registro = Join-Path $PSScriptRoot ".runtime\api-$Porta.json"
if (-not (Test-Path -LiteralPath $registro)) {
    Write-Host 'Não há uma API registrada por iniciar-api.ps1 nesta porta.'
    return
}
$estado = Get-Content -LiteralPath $registro -Raw | ConvertFrom-Json
$processo = Get-Process -Id $estado.Id -ErrorAction SilentlyContinue
if (-not $processo) {
    Remove-Item -LiteralPath $registro
    Write-Host 'A API já estava parada.'
    return
}
# Confere o horário de criação para não encerrar outro processo que reutilize o PID.
if ($processo.ProcessName -ne 'java' -or $processo.StartTime.ToUniversalTime().ToString('o') -ne $estado.InicioUtc) {
    throw 'O processo registrado mudou. Nenhum processo foi encerrado.'
}
Stop-Process -Id $processo.Id
Remove-Item -LiteralPath $registro
Write-Host 'API encerrada. Os dados continuam salvos na pasta dados.'
