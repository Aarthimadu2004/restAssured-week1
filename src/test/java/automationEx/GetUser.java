package automationEx;

import io.restassured.RestAssured;

public class GetUser {
	public static void main(String[] args) {
		RestAssured.given()
		.when().get("https://automationexercise.com/api/getUserDetailByEmail")
		.then().statusCode(200).log().all();
	}

}
