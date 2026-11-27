
param(
    [string]$BaseUrl = 'http://127.0.0.1:8080'
)

# A API é iniciada automaticamente quando ainda não está disponível.
# Todos os dados abaixo são fictícios e podem ser editados.
$ErrorActionPreference = 'Stop'
$BaseUrl = $BaseUrl.TrimEnd('/')

$apiDisponivel = $false
try {
    $resposta = Invoke-WebRequest -Uri "$BaseUrl/produtos" -UseBasicParsing -TimeoutSec 2
    $apiDisponivel = ([int]$resposta.StatusCode -eq 200 -and $resposta.Content.TrimStart().StartsWith('['))
} catch { }
if (-not $apiDisponivel) {
    $enderecoApi = [Uri]$BaseUrl
    if (-not $enderecoApi.IsLoopback -or $enderecoApi.Scheme -ne 'http' -or $enderecoApi.AbsolutePath -ne '/') {
        throw "A API não respondeu em $BaseUrl. Inicie essa API antes de cadastrar os exemplos."
    }
    & (Join-Path $PSScriptRoot 'iniciar-api.ps1') -Porta $enderecoApi.Port
}

function Novo-Registro {
    param([string]$Rota, [hashtable]$Objeto)

    $json = $Objeto | ConvertTo-Json -Depth 5
    $bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
    Invoke-RestMethod -Method Post -Uri "$BaseUrl/$Rota" `
        -ContentType 'application/json; charset=utf-8' -Body $bytes -TimeoutSec 15
}

# E-mail e telefones diferentes a cada execução evitam conflitos de cadastro.
$marca = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds().ToString()
$numero = $marca.Substring($marca.Length - 9)

# 1. Usuário
$objetoUsuario = @{
    nome = 'Ana Souza - exemplo'
    email = "teste.$marca@example.com"
    telefone = "16$numero"
    senha = 'Senha@123'
    cargo = 'vendedora'
    comissao = 5
    isAtivo = $true
}
$usuario = Novo-Registro -Rota 'usuarios' -Objeto $objetoUsuario

# 2. Cliente
$objetoCliente = @{
    nome = 'Carlos Lima - exemplo'
    telefone = "17$numero"
    isAtivo = $true
    idUsuario = $usuario.idUsuario
}
$cliente = Novo-Registro -Rota 'clientes' -Objeto $objetoCliente

# 3. Endereço
$objetoEndereco = @{
    cidade = 'Restinga'
    bairro = 'Centro'
    nomeLogradouro = 'Rua de Exemplo'
    tipoLogradouro = 'Rua'
    cep = '14430000'
    isAtivo = $true
}
$endereco = Novo-Registro -Rota 'enderecos' -Objeto $objetoEndereco

# 4. Produto
$objetoProduto = @{
    nome = 'Saco de lixo 100 L - exemplo'
    descricao = 'Pacote de sacos de lixo para demonstração'
    precoUnitario = 25.50
    estoqueAtual = 10
    estoqueMinimo = 2
    isAtivo = $true
}
$produto = Novo-Registro -Rota 'produtos' -Objeto $objetoProduto

# 5. Venda: usa os IDs devolvidos pelos cadastros acima.
$objetoVenda = @{
    dataVenda = Get-Date -Format 'yyyy-MM-ddTHH:mm:ss'
    valorTotal = 51.00
    formaPagamento = 'pix'
    status = 'em_aberto'
    observacao = 'Venda de exemplo criada pelo terminal'
    idCliente = $cliente.idCliente
    idUsuario = $usuario.idUsuario
    idEndereco = $endereco.idEndereco
    dataPagamento = $null
}
$venda = Novo-Registro -Rota 'vendas' -Objeto $objetoVenda

Write-Host 'Os cinco objetos foram cadastrados no banco pela API.'
@(
    [pscustomobject]@{ Entidade = 'Usuário'; Id = $usuario.idUsuario }
    [pscustomobject]@{ Entidade = 'Cliente'; Id = $cliente.idCliente }
    [pscustomobject]@{ Entidade = 'Endereço'; Id = $endereco.idEndereco }
    [pscustomobject]@{ Entidade = 'Produto'; Id = $produto.idProduto }
    [pscustomobject]@{ Entidade = 'Venda'; Id = $venda.idVenda }
) | Format-Table -AutoSize
