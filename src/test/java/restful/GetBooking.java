package restful;

import io.restassured.RestAssured;

public class GetBooking {
	public static void main(String[] args) {
		RestAssured.given()
		
		.when().get("https://restful-booker.herokuapp.com/booking/3")
		
		.then().statusCode(200).log().all();
	}

}
