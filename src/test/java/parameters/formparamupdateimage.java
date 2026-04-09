package parameters;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class formparamupdateimage {
	@Test
    public void testImageUpload() {
        // Points to the file you just created in Eclipse
       
        RestAssured.given()
            .pathParam("petId", "3720")
            
    		.multiPart("file",new File("C:/Users/acer/Desktop/pet.png"))
    		           

        .when()
            .post("https://petstore.swagger.io/v2/pet/{petId}/uploadImage")

        .then()
            .log().all()
            .statusCode(200);
    }
}
