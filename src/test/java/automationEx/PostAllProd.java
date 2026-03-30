package automationEx;



import io.restassured.RestAssured;

public class PostAllProd {
	public static void main(String[] args) {
		
		RestAssured.given()
		
		.when().post("https://automationexercise.com/api/productsList")
		
		.then().log().all();
	
	}

}
