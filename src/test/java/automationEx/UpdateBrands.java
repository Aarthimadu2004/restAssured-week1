package automationEx;



import io.restassured.RestAssured;

public class UpdateBrands {
	public static void main(String[] args) {
		
	
		RestAssured.given()
		
		.when().put("https://automationexercise.com/api/brandsList")
		
		.then().log().all();
		
	}

}
