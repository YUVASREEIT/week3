package testng;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class getalltheproduct {

    @Test
    public void getAirports() {

        RestAssured.given()

        // HTTP method
        .when()
            .get("https://airportgap.com/api/airports")

        // Response
        .then()
            .statusCode(200)
            .log().all();
    }
}