package tests;

import static io.restassured.RestAssured.*;
import java.util.HashMap;
import java.util.Map;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class PutPatchDeleteExamples {

	@Test
	public void testPut() {
		
		
		JSONObject request = new JSONObject();
		
		request.put("id",10);
		request.put("idBook",2);
		request.put("firstname", "Amit");	
		request.put("lastname","Lodha");
		
		System.out.println(request.toJSONString());
		
		baseURI = "https://fakerestapi.azurewebsites.net/api";
		
		given().
		  header("Content-Type","application/json").
		  contentType(ContentType.JSON).
		  accept(ContentType.JSON).
		  body(request.toJSONString()).
		when().
		  put("/v1/Authors/1").
		then().
		  statusCode(200)
		  .log().all();
		
		
	}

	
	@Test
	public void testPatch() {
		
		
		JSONObject request = new JSONObject();
		
		request.put("title","patched product");
		
		
		System.out.println(request.toJSONString());
		
		baseURI = "https://dummyjson.com";
		
		given().
		  header("Content-Type","application/json").
		  contentType(ContentType.JSON).
		  accept(ContentType.JSON).
		  body(request.toJSONString()).
		when().
		  patch("/products/1").
		then().
		  statusCode(200)
		  .log().all();
		
		
	}

	@Test
	public void testDelete() {
		
		baseURI = "https://fakerestapi.azurewebsites.net/api";
		
		when().
		  delete("/v1/Activities/1").
		then().
		  statusCode(200)
		  .log().all();
		
		
	}

}
