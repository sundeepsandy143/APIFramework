package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.user;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Userendpoints {

	
	public static Response createuser(user payload){
		
	Response response = given()
		
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(Routes.post_url);
		
		return response;
		
	}
	
	public static Response readuser(String userName){
		
		Response response = given()
			.pathParam("username", userName)
						
			.when()
			.get(Routes.get_url);
			
			return response;
		}
	
	public static Response updateuser(String userName, user payload){
		
		Response response = given()
			
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(payload)
			
			.when()
			.put(Routes.update_url)	;		
			return response;
			
		}

public static Response deleteuser(String userName){
		
		Response response = given()
			.pathParam("username", userName)
						
			.when()
			.delete(Routes.delete_url);
			
			return response;
		}

	
	
	
}
