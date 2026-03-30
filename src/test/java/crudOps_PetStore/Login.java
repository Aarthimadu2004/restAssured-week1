package crudOps_PetStore;

import io.restassured.RestAssured;

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.when().get("https://petstore.swagger.io/v2/user/login?username=user1&password=Password1!")
		.then().statusCode(200).log().all();

	}

}
