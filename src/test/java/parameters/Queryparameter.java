package parameters;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class Queryparameter {

    @Test
    public void filterPetsByStatus() {
        
        given()
            // The Swagger Petstore Base URL
            .baseUri("https://petstore.swagger.io/v2")
            
            // Your Query Parameter (The Filter)
            // Options are: "available", "pending", or "sold"
            .queryParam("status", "available") 
            
        .when()
            // The specific endpoint for filtering by status
            .get("/pet/findByStatus") 
            
        .then()
            .assertThat()
            .statusCode(200)
            .log().all(); // This prints all pets that are "available"
    }
}