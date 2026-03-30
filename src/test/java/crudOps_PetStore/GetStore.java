package crudOps_PetStore;

import io.restassured.RestAssured;

public class GetStore {
	public static void main(String[] args) {
		RestAssured.given()
		.when()
		   .get("https://petstore.swagger.io/v2/store/inventory")
		.then()
		   .statusCode(200)
		       .log().all();
	}

}
