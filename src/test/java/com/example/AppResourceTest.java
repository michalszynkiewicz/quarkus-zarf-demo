package com.example;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import java.util.Base64;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;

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

    @Test
    void testTokenEndpointWithoutAuth() {
        given()
            .when().get("/api/token")
            .then()
            .statusCode(200)
            .body("authenticated", is(false))
            .body("claims", nullValue());
    }

    @Test
    void testTokenEndpointWithValidJwt() {
        String header = Base64.getUrlEncoder().withoutPadding()
                .encodeToString("{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes());
        String payload = Base64.getUrlEncoder().withoutPadding()
                .encodeToString("{\"sub\":\"1234567890\",\"name\":\"John Doe\",\"iat\":1516239022}".getBytes());
        String signature = "fake-signature";
        String jwt = header + "." + payload + "." + signature;

        given()
            .header("Authorization", "Bearer " + jwt)
            .when().get("/api/token")
            .then()
            .statusCode(200)
            .body("authenticated", is(true))
            .body("claims.sub", is("1234567890"))
            .body("claims.name", is("John Doe"));
    }
}
