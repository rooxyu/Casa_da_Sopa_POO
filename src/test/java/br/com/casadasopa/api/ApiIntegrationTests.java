package br.com.casadasopa.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ApiIntegrationTests {
    @Value("${local.server.port}") private int port;
    @Autowired private JdbcTemplate jdbc;
    @Autowired private PasswordEncoder encoder;
    private final HttpClient client = HttpClient.newHttpClient();
    private final JsonMapper mapper = JsonMapper.builder().build();

    static Stream<String> rotas() {
        return Stream.of("usuarios", "clientes", "enderecos", "produtos", "vendas");
    }

    private HttpResponse<String> request(String method, String path, String body) throws Exception {
        return client.send(HttpRequest.newBuilder(URI.create("http://localhost:" + port + path))
                .header("Content-Type", "application/json")
                .method(method, body == null ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(body))
                .build(), HttpResponse.BodyHandlers.ofString());
    }

    private String exemplo(String rota) throws Exception {
        return Files.readString(Path.of("exemplos", rota + ".json"));
    }

    private void status(int expected, HttpResponse<String> response) {
        assertEquals(expected, response.statusCode(), response.body());
    }

    private void mesmoJson(JsonNode expected, JsonNode actual) {
        // DECIMAL pode voltar do banco como 5.00 após receber 5 no JSON.
        assertTrue(expected.equals((left, right) -> {
            if (left.isNumber() && right.isNumber()) {
                return left.decimalValue().compareTo(right.decimalValue());
            }
            return left.equals(right) ? 0 : 1;
        }, actual), () -> "Esperado: " + expected + "; recebido: " + actual);
    }

    @ParameterizedTest
    @MethodSource("rotas")
    void crudCompletoPersisteEValidaCadaEntidade(String rota) throws Exception {
        String body = exemplo(rota);
        var created = request("POST", "/" + rota, body);
        status(201, created);
        String location = created.headers().firstValue("Location").orElseThrow();
        JsonNode novo = mapper.readTree(created.body());

        status(200, request("GET", location, null));
        var list = request("GET", "/" + rota, null);
        status(200, list);
        assertFalse(mapper.readTree(list.body()).isEmpty());
        mesmoJson(novo, mapper.readTree(request("GET", location, null).body()));

        if (rota.equals("usuarios")) {
            assertFalse(novo.has("senha"));
            assertFalse(list.body().contains("senha"));
            String hash = jdbc.queryForObject("SELECT senha FROM Usuario WHERE idUsuario = ?",
                    String.class, novo.get("idUsuario").asInt());
            assertNotEquals("Senha@123", hash);
            assertTrue(encoder.matches("Senha@123", hash));
        }
        if (rota.equals("usuarios") || rota.equals("clientes")) {
            status(409, request("POST", "/" + rota, body));
        }

        ObjectNode edit = (ObjectNode) mapper.readTree(body);
        String field = switch (rota) {
            case "usuarios", "clientes", "produtos" -> "nome";
            case "enderecos" -> "cidade";
            case "vendas" -> "observacao";
            default -> throw new IllegalArgumentException("Rota inesperada: " + rota);
        };
        edit.put(field, "Alterado");
        if (rota.equals("usuarios")) edit.put("senha", "NovaSenha@456");
        var updated = request("PUT", location, mapper.writeValueAsString(edit));
        status(200, updated);
        assertEquals(edit.get(field), mapper.readTree(updated.body()).get(field));
        mesmoJson(mapper.readTree(updated.body()),
                mapper.readTree(request("GET", location, null).body()));
        if (rota.equals("usuarios")) {
            assertFalse(mapper.readTree(updated.body()).has("senha"));
            String hash = jdbc.queryForObject("SELECT senha FROM Usuario WHERE idUsuario = ?",
                    String.class, novo.get("idUsuario").asInt());
            assertTrue(encoder.matches("NovaSenha@456", hash));
        }

        status(204, request("DELETE", location, null));
        status(404, request("GET", location, null));
        status(404, request("PUT", location, body));
        status(404, request("DELETE", location, null));
    }

    @ParameterizedTest
    @MethodSource("rotas")
    void rejeitaCamposObrigatoriosAusentes(String rota) throws Exception {
        status(400, request("POST", "/" + rota, "{}"));
    }

    @Test
    void validaValoresEFormatosSemGravarDadosInvalidos() throws Exception {
        ObjectNode produto = (ObjectNode) mapper.readTree(exemplo("produtos"));
        produto.put("precoUnitario", -1);
        status(400, request("POST", "/produtos", mapper.writeValueAsString(produto)));
        produto.put("precoUnitario", 10.999);
        status(400, request("POST", "/produtos", mapper.writeValueAsString(produto)));
        status(400, request("POST", "/produtos", "{invalido"));
        status(400, request("GET", "/produtos/abc", null));

        ObjectNode endereco = (ObjectNode) mapper.readTree(exemplo("enderecos"));
        endereco.put("cep", "14430-000");
        status(400, request("POST", "/enderecos", mapper.writeValueAsString(endereco)));

        ObjectNode venda = (ObjectNode) mapper.readTree(exemplo("vendas"));
        venda.put("status", "pago");
        status(400, request("POST", "/vendas", mapper.writeValueAsString(venda)));

        ObjectNode usuario = (ObjectNode) mapper.readTree(exemplo("usuarios"));
        usuario.put("cargo", "administradora");
        status(400, request("POST", "/usuarios", mapper.writeValueAsString(usuario)));
        usuario.put("cargo", "vendedora").put("senha", "á".repeat(40));
        status(400, request("POST", "/usuarios", mapper.writeValueAsString(usuario)));
    }

    @Test
    void documentacaoOpenApiContemTodasAsRotas() throws Exception {
        var response = request("GET", "/v3/api-docs", null);
        status(200, response);
        JsonNode paths = mapper.readTree(response.body()).get("paths");
        assertEquals(10, paths.size()); // Cinco rotas base e cinco rotas com ID.
        rotas().forEach(rota -> assertTrue(paths.has("/" + rota)));
        status(200, request("GET", "/swagger-ui/index.html", null));
    }
}
