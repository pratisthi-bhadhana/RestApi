package RAPI.Restapi;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
//packageName.ClassName.MethodName, *meansAll method
public class GetMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Response referenceResponse=
given()
.contentType(ContentType.JSON)
.when()
.get("http://localhost:3000/APIBatchFolks");
		System.out.println("Status code is ");
		System.out.println(referenceResponse.statusCode());
		System.out.println("Response data is ");
		System.out.println(referenceResponse.asString());
	}
 
}
