package RAPI.Restapi;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.util.regex.Pattern;

import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.http.ContentType;
import io.restassured.response.Response;




public class PostMethodReadVariable {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		File f = new File("..//Restapi/variablein post reqt.json");
FileReader  fr = new FileReader(f);
JSONTokener js = new JSONTokener(fr);
JSONObject j = new JSONObject(js);
String requestBody = j.toString();
System.out.println("Please enter the ID Value");
Scanner s = new Scanner (System.in);
Integer id =s.nextInt();
requestBody=requestBody.replaceAll(Pattern.quote("{{id}}"), id.toString());
System.out.println("Please enter the firstname Value");
String firstname =s.next();
requestBody=requestBody.replaceAll(Pattern.quote("{{firstname}}"), firstname);
System.out.println(requestBody);

Response res=
given()
.contentType(ContentType.JSON)
.body(requestBody)
.when()
.post("http://localhost:3000/APIBatchFolks");

System.out.println("Response code is");
System.out.println(res.statusCode());
System.out.println("Response data is");
System.out.println(res.asString());



}}