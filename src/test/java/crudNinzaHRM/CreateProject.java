package crudNinzaHRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateProject {
	public static void main(String[] args) {
		RestAssured.given()
		   .contentType(ContentType.JSON)
		   .body("{\r\n"
				    + "  \"createdBy\": \"Aarthi\",\r\n"
				    + "  \"projectName\": \"Bliks\",\r\n"
				    + "  \"status\": \"Created\",\r\n"
				    + "  \"teamSize\": 0\r\n"
				    + "}")
		   
		.when().post("http://49.249.28.218:8091/addProject")
		
		.then().statusCode(201).log().all();
	}

}
