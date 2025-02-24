package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostMethodReader {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub

		File f = new File("../Restapi/testtinng.json");
FileReader  fr = new FileReader(f);
JSONTokener js = new JSONTokener(fr);
JSONObject j = new JSONObject(js);

Response res=
given()
.contentType(ContentType.JSON)
.body(j.toString())
.when()
.post("http://localhost:3000/APIBatchFolks");

System.out.println("Response code is");
System.out.println(res.statusCode());
System.out.println("Response data is");
System.out.println(res.asString());



	}

}
