package testng;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class putproduct {

    @Test
    public void updatePet() {

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body("{"
                    + "\"id\": 9223372036854775807,"
                    + "\"category\": {"
                    + "\"id\": 0,"
                    + "\"name\": \"string\""
                    + "},"
                    + "\"name\": \"sun\","
                    + "\"photoUrls\": [\"string\"],"
                    + "\"tags\": [{"
                    + "\"id\": 0,"
                    + "\"name\": \"string\""
                    + "}],"
                    + "\"status\": \"available\""
                    + "}")

        // HTTP Method
        .when()
            .put("https://petstore.swagger.io/v2/pet")

        // Response Validation
        .then()
            .statusCode(200)
            .log().all();
    }
}