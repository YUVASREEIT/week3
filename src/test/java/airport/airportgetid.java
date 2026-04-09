package airport;

import io.restassured.RestAssured;

public class airportgetid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 RestAssured.given()
		  
		 
		 
		 
		 
			//HTTP method 
			     .when()
			         .get("https://airportgap.com/api/airports")
			     
			     
			     
			     // Response
			     .then()
			         .statusCode(200)
			            .log().all();


	}

}
