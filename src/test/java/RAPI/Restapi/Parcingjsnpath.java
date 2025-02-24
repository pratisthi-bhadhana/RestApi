package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import org.json.JSONArray;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Parcingjsnpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Response referenceResponse=
				given()
				.contentType(ContentType.JSON)
				.when()
				.get("http://localhost:3000/APIBatchFolks");
						String name=referenceResponse.jsonPath().get("[1].firstname");
	
	System.out.println("name---" + name);
	}

}
