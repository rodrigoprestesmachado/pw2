package dev.pw2;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class CheckerTest {

    @Test
    public void testEvenNumber() {
        given()
          .when().get("/4")
          .then()
             .statusCode(200)
             .body(is("4: Even"));
    }

    @Test
    public void testMetricsEndpoint() {
        given()
          .when().get("/q/metrics")
          .then()
             .statusCode(200)
             .body(containsString("counter"));
    }

}
