package serverest.support;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import serverest.model.Produto;
import serverest.model.Usuario;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

/** Chamadas à API usadas para preparar, conferir e apagar os dados dos cenários. */
public class ApiServeRest {

    private static final String API_URL = System.getProperty("api.url", "http://localhost:3000");

    public void cadastrar(Usuario usuario) {
        requisicao().body(usuario).post("/usuarios").then().statusCode(201);
    }

    public void cadastrar(Produto produto, String token) {
        requisicao().header("Authorization", token).body(produto).post("/produtos").then().statusCode(201);
    }

    public String login(Usuario usuario) {
        return requisicao().body(Map.of("email", usuario.email(), "password", usuario.password()))
                .post("/login").then().statusCode(200).extract().path("authorization");
    }

    public List<Map<String, Object>> usuariosComEmail(String email) {
        return requisicao().queryParam("email", email)
                .get("/usuarios").then().statusCode(200).extract().path("usuarios");
    }

    public List<Map<String, Object>> produtosComNome(String nome) {
        return requisicao().queryParam("nome", nome)
                .get("/produtos").then().statusCode(200).extract().path("produtos");
    }

    public void excluirUsuario(Object id) {
        requisicao().delete("/usuarios/{id}", id).then().statusCode(200);
    }

    public void excluirProduto(Object id, String token) {
        requisicao().header("Authorization", token).delete("/produtos/{id}", id).then().statusCode(200);
    }

    private static RequestSpecification requisicao() {
        return given().baseUri(API_URL).contentType(ContentType.JSON);
    }
}
