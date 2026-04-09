package httpbin;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class bearertoken {
	@Test
	public void testBearerAuth() {
	    given()
	        .auth().oauth2("my_secret_token")
	    .when()
	        .get("https://httpbin.org/bearer")
	    .then()
	        .log().all();
	
	
}
}
	