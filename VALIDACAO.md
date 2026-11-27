# Validação da API Casa da Sopa

Verificação realizada em 19/11/2026 com Java 21.

- Compilação e geração do JAR executável concluídas com Gradle.
- 12 testes automatizados aprovados, sem falhas ou erros, usando H2.
- CRUD das cinco entidades verificado também no banco H2 em arquivo, iniciado pela própria aplicação.
- Persistência dos cinco registros atualizados confirmada após encerrar e reiniciar o processo da API.
- Login no console H2 e consulta das cinco tabelas conferidos por HTTP.
- Duplicações, validações e respostas 200, 201, 204, 400, 404 e 409 conferidas.
- Senha armazenada como hash bcrypt e omitida das respostas.
- Swagger e especificação OpenAPI verificados.
- Cinco entidades mantidas na API, com tabelas criadas automaticamente pelo Hibernate.

Para reproduzir os testes automatizados, execute `./gradlew.bat test` na pasta do projeto. A verificação do banco em arquivo utilizou uma pasta temporária separada dos dados do usuário. O MySQL é um perfil opcional; a execução padrão usa H2.

## Execução pelo PowerShell em 24/11/2026

- Inicialização automática pelo script de cadastro conferida em cópia isolada sem JAR prévio.
- Compilação e detecção do Java verificadas com JAVA_HOME inicialmente inválido.
- Duas execuções criaram dez registros e reutilizaram o mesmo processo da API.
- IDs retornados pela API conferidos nos objetos de cliente e venda.
- Encerramento pelo script parar-api.ps1 conferido; arquivo do banco preservado.
