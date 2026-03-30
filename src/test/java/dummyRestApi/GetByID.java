package dummyRestApi;

import io.restassured.RestAssured;

public class GetByID {
	public static void main(String[] args) {
		RestAssured.given()
		
		.when().get("https://dummy.restapiexample.com/api/v1/employee/2")
		
		.then().log().all();
	}

}
