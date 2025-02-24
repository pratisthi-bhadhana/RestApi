package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ParcingAll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Response referenceResponse=
				given()
				.contentType(ContentType.JSON)
				.when()
				.get("http://localhost:3000/APIBatchFolks");
						System.out.println("Status code is ");
						System.out.println(referenceResponse.statusCode());

						JSONArray js =new JSONArray(referenceResponse.asString());
						int length = js.length();
						for(int i=0;i<length;i++) {
							
						
						JSONObject j = js.getJSONObject(0);
						Set<String> allKeys =j.keySet();
						for(String key : allKeys) {
							System.out.println(" key name " + key);
							System.out.println(" Value is " + j.get(key));
						}				
	}

	}}
