package dummyRestApi;

import io.restassured.RestAssured;

public class Delete {
	public static void main(String[] args) {
		RestAssured.given()
		
		.when().delete("https://dummy.restapiexample.com/api/v1/delete/7252")
		
		.then().log().all();
	}

}
