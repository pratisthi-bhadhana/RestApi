package RAPI.Restapi;

import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class PostMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		JSONObject js = new JSONObject();
		js.put("firstname", "Prat");
		js.put("lastname", "Bhadhana");
		js.put("id", "PRAT");
		js.put("Designation", "QA");
		
		Response res=
		given()
		.contentType(ContentType.JSON)
		.body(js.toString())
		.when()
		.post("http://localhost:3000/APIBatchFolks");
		
		System.out.println("Response code is");
		System.out.println(res.statusCode());
		System.out.println("Response data is");
		System.out.println(res.asString());
		
		
	}

}
