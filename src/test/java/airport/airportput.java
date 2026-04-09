package airport;

import io.restassured.RestAssured;

public class airportput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()

		// Authorization Header
		.header("Authorization", "Bearer token=<Your Airport Gap Token>")

		// Form Parameter
		.formParam("note", "My usual layover when visiting family, although it's really far away...")

		// HTTP Method
		.when()
		.patch("https://airportgap.com/api/favorites/25")

		// Response Validation
		.then()
		.statusCode(200)
		.log().all();
	}

}
