package airport;

import io.restassured.RestAssured;

public class airportauthentication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()

		// Authorization Header
		.header("Authorization", "Bearer token=<Your Airport Gap Token>")

		// Form Parameters
		.formParam("airport_id", "JFK")
		.formParam("note", "My usual layover when visiting family")

		// HTTP Method
		.when()
		.post("https://airportgap.com/api/favorites")

		// Response Validation
		.then()
		.statusCode(201)
		.log().all();
	}

}
