package petStoreGet;

import io.restassured.RestAssured;

public class GetAll {

	public static void main(String[] args) {
		//PRECONDITION
		RestAssured.given()
		
		//HTTP METHOD
		.when()
		  .get("https://petstore.swagger.io/v2/pet/1")
		  
		//RESPONSE
		  
		.then()
		  .statusCode(200)
		     .log().all();

	}
}
