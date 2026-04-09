package testng;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class create {

    @Test
    public void createPet() {

        RestAssured.given()
        .contentType(ContentType.JSON)
        .body("{"
                + "\"id\": 0,"
                + "\"category\": {"
                + "\"id\": 0,"
                + "\"name\": \"string\""
                + "},"
                + "\"name\": \"jam\","
                + "\"photoUrls\": ["
                + "\"string\""
                + "],"
                + "\"tags\": ["
                + "{"
                + "\"id\": 0,"
                + "\"name\": \"string\""
                + "}"
                + "],"
                + "\"status\": \"available\""
                + "}")

        // HTTP Method
        .when()
        .post("https://petstore.swagger.io/v2/pet")

        // Response Validation
        .then()
        .statusCode(200)
        .log().all();
    }
}