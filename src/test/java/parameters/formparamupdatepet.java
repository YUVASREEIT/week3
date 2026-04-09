package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class formparamupdatepet {
	@Test
    public void updatePetUsingFormParam() {
        RestAssured.given()
            // Path parameter for the URL
            .pathParam("petId", 3720)
            
            // Form parameters (Sent in the body of the request)
            .formParam("name", "star")
            .formParam("status", "available")
            
            // Optional: Explicitly setting the content type if needed
            .contentType("application/x-www-form-urlencoded")

        .when()
            // Note: This matches the Swagger snippet you provided
            .post("https://petstore.swagger.io/v2/pet/{petId}")

        .then()
            .statusCode(200)
            .log().all();
}
}