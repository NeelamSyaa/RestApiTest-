package com.test.cases;



import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;




public class LoginTestPost {

	@Test
	public static void loginapi() {
		
	      RestAssured.baseURI ="https://api-alpsboemp-dev.syaa.xyz";
	      
	      
	String payload = "  {\"\": \"ashok_leyland_psb_admin\",\r\n"
			+ "     \"password\": \"n4fCWub8\"\r\n"
			+ "     }";
	
Response responce = RestAssured.given().header("content-type","application/json").body(payload).when().post("/api/auth/login");
     
      
      responce.then().statusCode(200).assertThat().contentType("application/json").log().all();
	}
}
