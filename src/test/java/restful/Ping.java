package restful;

import io.restassured.RestAssured;

public class Ping {
	public static void main(String[] args) {
		RestAssured.given()
		
		.when().get("https://restful-booker.herokuapp.com/ping")
		
		.then().statusCode(201).log().all();
	}

}
