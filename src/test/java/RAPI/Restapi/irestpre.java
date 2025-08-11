package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import javax.annotation.meta.When;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class irestpre {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
Response referenceresponse=

given()
.contentType(ContentType.JSON)
.when()
.get("http://localhost:3000/APIBatchFolks");

System.out.println("System code is");
System.out.println(referenceresponse.statusCode());

JSONArray ja = new JSONArray(referenceresponse.asString());

JSONObject j = ja.getJSONObject(0);
System.out.println(j.get("id"));
	}

}
