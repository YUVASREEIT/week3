package airport;

import io.restassured.RestAssured;

public class airportdelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()

		// Authorization Header
		.header("Authorization", "Bearer token=<Your Airport Gap Token>")

		// HTTP Method
		.when()
		.delete("https://airportgap.com/api/favorites/25")

		// Response Validation
		.then()
		.statusCode(204)
		.log().all();
	}

}
