
package httpbin;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class getauth {
@Test
public void basicauth()
{
	given()
	
	.pathParam("user","admin")
	.pathParam("passwd","pass123")
	.auth().basic("admin","pass123")
	
	.when()
	.get("https://httpbin.org/basic-auth/{user}/{passwd}")
	
	.then()
	.log().all();
	
}
}