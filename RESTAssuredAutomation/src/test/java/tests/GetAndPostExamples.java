package tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import java.util.Map;


//@Test
public class GetAndPostExamples {

	
public void testGet() {
	
	baseURI = "https://reqres.in/api";
	
	given().
	get("/users").
	then().
	statusCode(200).
	body("data[0].first_name",equalTo("George")).
	body("data.first_name",hasItems("George","Tracey"));
	

}

@Test
public void testPost() {
	
	Map<String, Object>map = new HashMap<String, Object >();
	
//	map.put("username","Ankit");
//	map.put("email","ankitab@gmail.com");
//	map.put("password","Ankit");
//	
//	System.out.println(map);
	
	JSONObject request = new JSONObject();
	
	request.put("username","Ankit");
	request.put("email","ankitab@gmail.com");
	request.put("password","Ankit");
	
	System.out.println(request.toJSONString());
	
	baseURI = "https://reqres.in/api";
	
	given().
	  header("Content-Type","application/json").
	  contentType(ContentType.JSON).
	  accept(ContentType.JSON).
	  body(request.toJSONString()).
	when().
	  post("/users").
	then().
	  statusCode(401)
	  .log().all();
	
	
}

}


