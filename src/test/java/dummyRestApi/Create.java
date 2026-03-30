package dummyRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Create {
	public static void main(String[] args) {
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body("{\n" +
		        "    \"name\": \"samsg\",\n" +
		        "    \"salary\": \"4200\",\n" +
		        "    \"age\": \"23\"\n" +
		        "}")
		
		.when().post("https://dummy.restapiexample.com/api/v1/create")
		
		.then().statusCode(200).log().all();
	}

}

