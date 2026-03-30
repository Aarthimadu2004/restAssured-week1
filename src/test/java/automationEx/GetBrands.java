package automationEx;

import io.restassured.RestAssured;

public class GetBrands {
	public static void main(String[] args) {
		RestAssured.given()
		.when().get(" https://automationexercise.com/api/brandsList")
		.then().statusCode(200).log().all();
	}

}
