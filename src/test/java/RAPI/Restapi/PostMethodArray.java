package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostMethodArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JSONObject inner = new JSONObject();
		inner.put("sec", "09");
		inner.put("Landmark", "Railway station");
		inner.put("type", "detail 1");
		
		JSONObject inner1 = new JSONObject();
		inner1.put("stop", "saharanpur");
		inner1.put("pincode", "12345");
		inner1.put("type", "detail 2");
		
		JSONArray array = new JSONArray();
		array.put(0, inner);
		array.put(1, inner1);
		
		JSONObject js = new JSONObject();
		js.put("firstname", "Prat");
		js.put("lastname", "Bhadhana");
		js.put("id", "PRAT");
		js.put("Designation", "QA");
		js.putOpt("Address", array);
		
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

	
