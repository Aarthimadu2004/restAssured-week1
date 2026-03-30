package petStoreGet;

import io.restassured.RestAssured;

public class GetPetByStat {

	public static void main(String[] args) {
		RestAssured.given()
		
		.when().get("https://petstore.swagger.io/v2/pet/findByStatus?status=sold")
		
		.then()
		   .statusCode(200).log().all();
	}

}
