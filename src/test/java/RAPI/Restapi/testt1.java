package RAPI.Restapi;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
public class testt1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Response refResponse=
				given()
				.when()
				.get("https://www.facebook.com/");
		System.out.println(refResponse.getStatusCode());
		
				
	}

}
