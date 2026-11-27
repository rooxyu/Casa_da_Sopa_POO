# API Casa da Sopa

Projeto único para o trabalho de API com banco de dados do PI Casa da Sopa. As cinco entidades principais possuem `controller`, `dto`, `model`, `repository` e `service`, seguindo a organização do ZIP de referência. Todas são executadas pela mesma aplicação Spring Boot e usam um banco H2 embutido, salvo em arquivo na pasta do projeto.


## Responsabilidades por módulo

Distribuição para estudo, apresentação e manutenção do código. Esta atribuição não constitui registro de autoria original ou de contribuições anteriores. Cada responsável acompanha as cinco camadas do seu CRUD: model, dto, repository, service e controller.

| Integrante | CRUD | Rota |
| --- | --- | --- |
| Agatha | Venda | `/vendas` |
| Ana Vitória | Cliente | `/clientes` |
| Anna Clara | Endereço | `/enderecos` |
| Davi | Produto | `/produtos` |
| João Pedro | Usuário | `/usuarios` |

## Entidades e rotas

| Entidade | Tabela | Rota | Identificador na URL |
| --- | --- | --- | --- |
| Usuario | Usuario | `/usuarios` | `/{id}` |
| Cliente | Cliente | `/clientes` | `/{id}` |
| Endereco | Endereco | `/enderecos` | `/{id}` |
| Produto | Produto | `/produtos` | `/{id}` |
| Venda | Vendas | `/vendas` | `/{id}` |

O enunciado define N pelo número de integrantes. Como a equipe tem cinco integrantes, esta entrega contém exatamente cinco entidades: Usuário, Cliente, Endereço, Produto e Venda.

Os identificadores de outras entidades são campos numéricos comuns. Não há `@ManyToOne`, `@OneToMany` nem chaves estrangeiras entre as tabelas. Por exemplo, uma venda pode usar `idCliente = 9999` mesmo sem esse cliente cadastrado. Todas as cinco entidades têm chave primária simples gerada pelo banco.

## Tecnologias

- Java 21 e Gradle Wrapper 9.8.2.
- Spring Boot 4.1.2, Spring MVC, Spring Data JPA e Bean Validation.
- H2 embutido, com armazenamento em arquivo e console de consulta SQL.
- Swagger/OpenAPI com springdoc 3.2.0.
- MySQL opcional, por meio do perfil `mysql`.

Foram mantidas as versões de Java, Gradle, Spring Boot e springdoc do projeto de referência. Compatibilidade: [Spring Boot](https://docs.spring.io/spring-boot/system-requirements.html), [Gradle](https://gradle.org/releases/) e [springdoc](https://springdoc.org/faq.html).

## Executar pelo Visual Studio Code

Abra a pasta `api` no Visual Studio Code e abra o terminal PowerShell em **Terminal > Novo Terminal**. É necessário ter JDK 21. O Gradle Wrapper baixa o Gradle e as dependências no primeiro uso, com acesso à internet.

Execute no terminal:

```powershell
./iniciar-api.ps1
```

A API e o banco iniciam juntos, em segundo plano. O script aguarda a API responder e mostra `API pronta` quando o início termina. Na primeira execução, ele compila o projeto e as cinco tabelas são criadas automaticamente. Para executar esse modo, não é necessário instalar MySQL, abrir o Workbench nem executar o script SQL.

Também há uma tarefa pronta no VS Code: pressione **Ctrl + Shift + B** para executar **Iniciar API e banco H2**. Ela considera que a pasta aberta é `api` e que o JDK está configurado no ambiente.

O script usa o Java de `JAVA_HOME` ou procura `java.exe` no PATH quando essa variável está incorreta. Se precisar configurar o JDK 21 manualmente, aponte para a pasta do JDK, sem `bin` e sem indicar o instalador `.msi`. Exemplo nesta máquina:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot'
./iniciar-api.ps1
```

Abra o [Swagger](http://127.0.0.1:8080/swagger-ui.html) para experimentar as operações. A especificação está em [OpenAPI JSON](http://127.0.0.1:8080/v3/api-docs). Para encerrar a aplicação e o banco, execute `./parar-api.ps1`. Os logs ficam em `.runtime/`.

Se preferir acompanhar a saída diretamente no terminal, execute `./gradlew.bat bootRun` e mantenha esse terminal ocupado; nesse modo, **Ctrl + C** encerra a API. O indicador `80% EXECUTING` do Gradle é normal enquanto o servidor está ligado.

No IntelliJ, abra esta pasta como projeto Gradle, selecione JDK 21 e execute `ApiApplication`.

## Consultar o banco embutido

Com a API em execução, abra o [Console H2](http://127.0.0.1:8080/h2-console/) no navegador ou no navegador integrado do editor. Na tela de conexão, informe:

| Campo | Valor |
| --- | --- |
| Driver Class | `org.h2.Driver` |
| JDBC URL | `jdbc:h2:file:./dados/casa_da_sopa;MODE=MySQL;DB_CLOSE_ON_EXIT=FALSE;WRITE_DELAY=0` |
| User Name | `sa` |
| Password | Deixe vazio |

Clique em **Connect**. Se a tela sugerir outra URL, substitua pelo valor da tabela. Você verá as cinco tabelas e poderá executar consultas, por exemplo:

```sql
SELECT * FROM Usuario;
SELECT * FROM Cliente;
SELECT * FROM Endereco;
SELECT * FROM Produto;
SELECT * FROM Vendas;
```

Os dados ficam em `dados/casa_da_sopa.mv.db`, relativo à pasta em que a aplicação é executada. Ao rodar pelo comando ou pela tarefa acima, o arquivo fica dentro de `api/dados/`. Os registros permanecem ao parar e iniciar novamente a API. Guarde essa pasta para preservar os cadastros; ela não é incluída no ZIP nem no Git.

O console fica disponível enquanto a API está ligada e aceita acesso local. Configuração baseada na documentação de [H2 em arquivo](https://h2database.com/html/features.html#database_url) e do [console no Spring Boot](https://docs.spring.io/spring-boot/reference/data/sql.html#data.sql.h2-web-console).

## Manter os cadastros salvos

O banco padrão já grava os cadastros no arquivo `api/dados/casa_da_sopa.mv.db`. Os registros permanecem ao fechar a API, sair do VS Code ou reiniciar o computador. Não é necessário cadastrar os objetos novamente a cada uso.

Execute os comandos abaixo no terminal PowerShell, dentro da pasta `api`.

1. Para criar os cinco objetos de demonstração, execute:

```powershell
.\criar-exemplos.ps1
```

Esse comando inicia a API se necessário, espera a conexão, cadastra um objeto de cada entidade e mostra os IDs. Os registros são gravados no banco em arquivo.

2. Ao terminar, encerre a API com:

```powershell
.\parar-api.ps1
```

Parar a API não apaga os cadastros.

3. No próximo uso, inicie somente a API:

```powershell
.\iniciar-api.ps1
```

Os cadastros anteriores continuarão disponíveis no Swagger e no console H2. Por exemplo, para consultar os produtos salvos pelo terminal, execute:

```powershell
Invoke-RestMethod -Uri 'http://127.0.0.1:8080/produtos'
```

Use `criar-exemplos.ps1` novamente apenas quando quiser adicionar outros objetos: cada execução cria cinco registros novos. Para apenas abrir o sistema e consultar os dados existentes, use `iniciar-api.ps1`.

## Copiar o projeto e preservar os dados

A pasta `dados` contém os cadastros e deve ser preservada. O ZIP distribuído contém o código do projeto, mas não inclui o seu banco local.

Para fazer uma cópia de segurança ou levar os cadastros para outro computador:

1. Pare a API com `.\parar-api.ps1`. Se ela foi iniciada por `bootRun`, encerre-a com **Ctrl + C** no terminal correspondente.
2. Copie a pasta `api/dados` inteira para o local de backup ou para a pasta `api` do outro computador.
3. No destino, confira se o arquivo está em `api/dados/casa_da_sopa.mv.db` e execute `.\iniciar-api.ps1` dentro da pasta `api`.

Ao atualizar o código por um ZIP novo, mantenha a pasta `dados` existente. Extrair apenas o código em uma pasta vazia cria um banco novo e vazio na primeira execução; para continuar com os mesmos cadastros, copie também a pasta `dados` com a API parada. Excluir ou substituir essa pasta remove ou troca o banco utilizado pelo projeto.

## Resolver erro ao iniciar uma segunda API

Se aparecer `Unable to determine Dialect without JDBC metadata`, confira as mensagens anteriores do log. Quando a causa for `The file is locked` ou `Database may be already in use`, outra execução está usando o arquivo do H2. O modo embutido abre o banco em um único processo, conforme a [documentação do H2](https://h2database.com/html/features.html#connection_modes).

Isso pode acontecer ao executar `gradlew.bat bootRun` depois de iniciar a API com `iniciar-api.ps1` ou `criar-exemplos.ps1`: os scripts deixam o servidor em segundo plano. A execução nova falha, mas a API anterior pode continuar funcionando normalmente.

Para usar a API que já está aberta, execute:

```powershell
.\iniciar-api.ps1
```

Se ela estiver disponível, o script informa `A API já está disponível` e reaproveita a execução existente. Abra o [Swagger](http://127.0.0.1:8080/swagger-ui.html) para consultar ou cadastrar registros.

Se quiser mudar para o modo com logs no terminal, primeiro pare a API em segundo plano e depois execute o Gradle:

```powershell
.\parar-api.ps1
.\gradlew.bat bootRun
```

Mantenha esse terminal aberto enquanto usa a API. Ao terminar, pressione **Ctrl + C**. Use apenas um modo de execução de cada vez. Preserve a pasta `dados`: a solução para esse bloqueio é encerrar a execução anterior, mantendo os cadastros salvos.

## MySQL opcional

O modo padrão usa H2. Se você quiser usar MySQL, execute `banco/criar_banco.sql` uma vez em um banco novo, configure o usuário e a senha e ative o perfil específico:

```powershell
$env:DB_USER = 'root'
$env:DB_PASSWORD = 'SUA_SENHA_DO_MYSQL'
./gradlew.bat bootRun --args='--spring.profiles.active=mysql'
```

Esse perfil usa `casa_da_sopa_api` no MySQL e valida as tabelas criadas pelo script. Cada banco mantém seus próprios registros; a troca de perfil não transfere dados. O console H2 é desativado nesse perfil.

## Operações de cada entidade

| Método | Caminho | Resultado |
| --- | --- | --- |
| GET | rota base | Lista os registros, status 200 |
| GET | rota base + identificador | Consulta um registro, status 200 ou 404 |
| POST | rota base | Cadastra e devolve o registro com `Location`, status 201 |
| PUT | rota base + identificador | Atualiza com um corpo completo, status 200 ou 404 |
| DELETE | rota base + identificador | Exclui fisicamente, status 204 ou 404 |

Dados inválidos retornam 400; duplicação de e-mail ou telefone retorna 409. Os nomes dos campos estão nos arquivos JSON de `exemplos/`. Os IDs são gerados pelo banco e não devem ser enviados no corpo.

O arquivo `requisicoes.http` contém exemplos dos cinco métodos para todas as entidades, utilizáveis com a extensão REST Client. Ajuste os IDs dos exemplos de acordo com o `Location` recebido no cadastro.

Exemplo de cadastro pelo PowerShell:

```powershell
$json = Get-Content './exemplos/produtos.json' -Raw -Encoding UTF8
Invoke-RestMethod -Method Post -Uri 'http://localhost:8080/produtos' -ContentType 'application/json; charset=utf-8' -Body ([Text.Encoding]::UTF8.GetBytes($json))
Invoke-RestMethod -Uri 'http://localhost:8080/produtos'
```

Para cadastrar um objeto de cada uma das cinco entidades de uma vez, abra um terminal PowerShell na pasta `api` e execute:

```powershell
./criar-exemplos.ps1
```

O script inicia a API automaticamente quando ela está parada, aguarda a conexão, envia os cinco objetos editáveis e mostra os IDs criados. Não é necessário manter dois terminais abertos. Cliente e venda usam os IDs retornados nas etapas anteriores. Os dados são fictícios; e-mail e telefones variam a cada execução, permitindo repetir o comando. Cada execução adiciona cinco registros. Se a API estiver em outra porta, use `./criar-exemplos.ps1 -BaseUrl 'http://127.0.0.1:8081'`. Para parar a API que o script iniciou, use `./parar-api.ps1` (ou `./parar-api.ps1 -Porta 8081`).

## Comportamentos desta atividade

- Valores monetários usam `BigDecimal`; campos monetários aceitam até duas casas decimais. Estoques são validados.
- Datas usam o formato `2026-11-18T10:00:00`. `dataPagamento` é opcional.
- Senhas são recebidas no campo `senha`, gravadas com bcrypt e omitidas em todas as respostas. No PUT de usuário, a senha é obrigatória, como os demais campos obrigatórios. Há validação de 8 a 72 caracteres e limite de 72 bytes UTF-8.
- Comissão é opcional, de 0 a 100, e permitida somente para o cargo `vendedora`.
- O CRUD é independente: os campos de estoque do produto e total da venda são informados diretamente. Não há atualização automática entre entidades. O script do banco completo do PI continua separado.
- Esta API acadêmica oferece CRUD sem login ou controle de acesso. Não implementa o sistema completo de gestão do PI.

## Testar e gerar o executável

```powershell
./gradlew.bat test
./gradlew.bat bootJar
```

Os testes iniciam a aplicação em uma porta aleatória com banco H2 temporário. Cobrem o CRUD das cinco entidades, persistência, validações, registros ausentes, duplicações, hash de senha e documentação OpenAPI.

O JAR é criado em `build/libs/casa-da-sopa-api-1.0.0.jar`. Execute a partir da pasta `api` para usar o mesmo arquivo de banco:

```powershell
java -jar ./build/libs/casa-da-sopa-api-1.0.0.jar
```
