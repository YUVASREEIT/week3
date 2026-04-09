package testng;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class delete {

    @Test
    public void deletePet() {

        RestAssured.given()

        // HTTP method
        .when()
            .delete("https://petstore.swagger.io/v2/pet/9223372036854775807")

        // Response
        .then()
            .statusCode(200)
            .log().all();
    }
}