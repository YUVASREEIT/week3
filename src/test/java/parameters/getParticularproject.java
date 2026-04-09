package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class getParticularproject {
 
	@Test
	public void getParticularprojectById() {
		RestAssured.given()
	    .pathParam("projectId","NH_PROJ_3446")

	// HTTP Method
	.when()
	    .post("http://49.249.28.218:8091/Project/{projectId}")

	// Response Validation
	.then()
	   
	    .log().all();
	}
	
	
	
	
}
