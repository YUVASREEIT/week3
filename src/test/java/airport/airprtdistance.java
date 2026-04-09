package airport;

import io.restassured.RestAssured;

public class airprtdistance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.formParam("from", "KIX")
		.formParam("to", "NRT")

		// HTTP Method
		.when()
		.post("https://airportgap.com/api/airports/distance")

		// Response
		.then()
		.statusCode(200)
		.log().all();
	}

}
