package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import java.lang.reflect.Array;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ParcingMultiple {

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
						int L = js.length();
						for(int i=0;i<L;i++) {
							JSONObject j = js.getJSONObject(i);
							System.out.println(j.get("id"));
						}
	}
	

}
