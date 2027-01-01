package dev.rpmhub;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class ServiceTest {

    @Test
    public void testSumEndpoint() {
        given()
          .when().get("/service/sum/2/2")
          .then()
             .statusCode(200)
             .body(is("4"));
    }

}
