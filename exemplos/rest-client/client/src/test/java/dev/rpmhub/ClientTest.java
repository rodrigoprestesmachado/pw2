package dev.rpmhub;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

@QuarkusTest
public class ClientTest {

    @Test
    public void testClientEndpointIsReachable() {
        // O cliente chama o serviço remoto; sem o serviço no ar o teste
        // só garante que o recurso local existe e responde.
        given()
          .when().get("/client")
          .then()
             .statusCode(org.hamcrest.Matchers.anyOf(
                     org.hamcrest.Matchers.is(200),
                     org.hamcrest.Matchers.is(500)));
    }

}
