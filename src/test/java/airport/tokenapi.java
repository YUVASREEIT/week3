package airport;

import io.restassured.RestAssured;

public class tokenapi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.formParam("email", "test@airportgap.com")
		.formParam("password", "airportgappassword")

		// HTTP Method
		.when()
		.post("https://airportgap.com/api/tokens")

		// Response
		.then()
		.statusCode(200)
		.log().all();

	}

}
