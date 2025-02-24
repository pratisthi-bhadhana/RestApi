package RAPI.Restapi;

import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
public class PostMethodCmplx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JSONObject inner = new JSONObject();
		inner.put("City", "Saharanpur");
		inner.put("sector", "09");
		inner.put("landmark", "Railway station");
JSONObject js = new JSONObject();
js.put("firstname", "DEV");
js.put("firstname", "engineer");
js.put("id", "DEV9");
js.putOnce("address", inner);

Response res =
given()
.contentType(ContentType.JSON)
.body(js.toString())
.when()
.post("http://localhost:3000/APIBatchFolks");

System.out.println("Respone code is");
System.out.println(res.statusCode());
System.out.println("Response data is");
System.out.println(res.asString());
	}


}
