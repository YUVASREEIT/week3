package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.io.File;

import static io.restassured.RestAssured.*;

public class ninjacrud {
    
   
    String project_Id;
    String baseURI = "http://49.249.28.218:8091";

    @Test(priority = 1)
    public void createProject() {
        File json_file = new File("./src/test/resources/createdata.json");
        
        Response response = given()
            .contentType(ContentType.JSON)
            .body(json_file)
        .when()
            .post(baseURI + "/addProject");
      
        
        Assert.assertEquals(response.getStatusCode(), 201, "Project was not created!");

       
        project_Id = response.jsonPath().getString("projectId");
        
        Assert.assertNotNull(project_Id, "Project ID is null, chaining will fail!");
        System.out.println("1. CREATED ID: " + project_Id);
    }

    @Test(priority = 2, dependsOnMethods = "createProject")
    public void getProject() {
        
        Response response = given()
            .pathParam("pID", project_Id)
        .when()
            .get(baseURI + "/project/{pID}");
        
       
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("projectId"), project_Id);
        
        System.out.println("2. GET RESPONSE: " + response.asString());
    }

    @Test(priority = 3, dependsOnMethods = "getProject")
    public void updateProject() {
        
        String updateBody = "{" +
                "\"projectId\": \"" + project_Id + "\"," +
                "\"projectName\": \"Updated_By_Gemini\"," +
                "\"teamSize\": 0," + 
                "\"status\": \"Ongoing\"" +
                "}";

        Response response = given()
            .contentType(ContentType.JSON)
            .pathParam("pID", project_Id)
            .body(updateBody)
        .when()
            .put(baseURI + "/project/{pID}");
            
        
        Assert.assertEquals(response.getStatusCode(), 200, "Update failed!");
        Assert.assertEquals(response.jsonPath().getString("status"), "Ongoing");
        
        System.out.println("3. UPDATED ID: " + project_Id);
    }

    @Test(priority = 4, dependsOnMethods = "updateProject")
    public void deleteProject() {
       
        Response response = given()
            .pathParam("pID", project_Id)
        .when()
            .delete(baseURI + "/project/{pID}");
        
       
        Assert.assertEquals(response.getStatusCode(), 204, "Delete operation failed!");
        
        System.out.println("4. DELETED ID: " + project_Id);
    }
}