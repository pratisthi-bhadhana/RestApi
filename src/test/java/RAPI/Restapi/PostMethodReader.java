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
FileReader fr = new FileReader(f);
JSONTokener jt = new JSONTokener(fr);
JSONObject  j = new JSONObject(jt);

Response referenceresponse=

given()
.contentType(ContentType.JSON)
.body(j.toString())
.when()
.post("http://localhost:3000/APIBatchFolks");

System.out.println("system code is ");
System.out.println();
System.out.println("system response is");
System.out.println(referenceresponse.asString());






	}

}
