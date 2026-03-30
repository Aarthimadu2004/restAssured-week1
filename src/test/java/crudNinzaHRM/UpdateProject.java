package crudNinzaHRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		  .contentType(ContentType.JSON)
		  .body("{\r\n"
				    + "  \"createdBy\": \"Aarthi\",\r\n"
				    + "  \"projectName\": \"Blinks\",\r\n"
				    + "  \"status\": \"Completed\",\r\n"
				    + "  \"teamSize\": 0\r\n"
				    + "}")
		.when().put("http://49.249.28.218:8091/project/NH_PROJ_2916")
		
		.then().statusCode(200).log().all();

	}

}
