package dummyRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Update {
	public static void main(String[] args) {
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body("{\n" +
		        "    \"name\": \"sang\",\n" +
		        "    \"salary\": \"4200\",\n" +
		        "    \"age\": \"25\"\n" +
		        "}")
		
		.when().put("https://dummy.restapiexample.com/api/v1/update/7252")
		
		.then().log().all();
	}

}
