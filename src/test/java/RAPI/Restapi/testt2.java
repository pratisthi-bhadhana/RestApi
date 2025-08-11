package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class testt2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JSONObject js = new JSONObject();
		js.put("emailaddress", "Prat");
		js.put("password", "Bhadhana");
		
		Response res=
		given()
		.contentType(ContentType.JSON)
		.body(js.toString())
		.when()
		.post("https://www.facebook.com/login/");
		
		System.out.println("Response code is");
		System.out.println(res.statusCode());
		System.out.println("Response data is");
		System.out.println(res.asString());
		
	}

}
