package tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;


public class TestonLocalAPI {

	//@Test
	public void get() {
		
		baseURI = "http://localhost:5000";
		
		given().get("/users").then().statusCode(200).log().all();
		
		
	}
	
	//@Test
	public void post() {
		
		JSONObject request = new JSONObject();
		
		request.put("firstName", "Thomas");
		request.put("lastName", "Edward");
		request.put("subjectId", "1");
		
		baseURI = "http://localhost:5000";
		
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.post("/users")
		.then()
		.statusCode(201);
		
	}
	
	//@Test
	public void put() {
		
		JSONObject request = new JSONObject();
		
		request.put("firstName", "Reva");
		request.put("lastName", "Pal");
		request.put("subjectId", "4");
		
		baseURI = "http://localhost:5000";
		
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.put("/users/3")
		.then()
		.statusCode(200);
		
	}

	//@Test
	public void patch() {
		
		JSONObject request = new JSONObject();
		

		request.put("lastName", "Doe");
		
		
		baseURI = "http://localhost:5000";
		
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.patch("/users/3")
		.then()
		.statusCode(200);
		
	}

	@Test
	public void delete() {
		

		baseURI = "http://localhost:5000";
		
		when()
		.delete("/users/3")
		.then()
		.statusCode(200);
		
	}

	
}

