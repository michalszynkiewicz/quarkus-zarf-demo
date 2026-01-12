package com.example;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class AppResourceTest {

    @Test
    void testHelloEndpoint() {
        given()
            .when().get("/api/hello")
            .then()
            .statusCode(200)
            .body(is("Hello from Quarkus REST"));
    }

    @Test
    void testColorEndpoint() {
        given()
            .when().get("/api/color")
            .then()
            .statusCode(200)
            .body("color", is("steelblue"));
    }
}
