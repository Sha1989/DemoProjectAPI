package com.shashank.practice;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static org.hamcrest.Matchers.*;
public class Post_Practice {
	
	
	public static void main(String args[]) {
		
		RestAssured.baseURI = "https://rahulshettyacademy.com/";
		
   // Print response		
	String res1  =	RestAssured.given().queryParam("Key", "qaclick123").header("Content-Type", "application/json").body(payload.AddPlace())
		.when().post("maps/api/place/add/json").asString();
	System.out.println(res1);
	
	// Print status code
	int statusCode = RestAssured.given().queryParam("Key", "qaclick123").header("Content-Type", "application/json").body(payload.AddPlace())
	.when().post("maps/api/place/add/json").getStatusCode();
	System.out.println(statusCode);
	
	// validate status code
	
	RestAssured.given().queryParam("Key", "qaclick123").header("Content-Type", "application/json").body(payload.AddPlace())
	.when().post("maps/api/place/add/json").then().assertThat().statusCode(200);
	
	// validate Header and Paramter condition
	RestAssured.given().queryParam("Key", "qaclick123").header("Content-Type", "application/json").body(payload.AddPlace())
	.when().post("maps/api/place/add/json").then().body("scope", equalTo("APP"));
	
	
	
	RestAssured.given().queryParam("Key", "qaclick123").header("Content-Type", "application/json").body(payload.AddPlace())
	.when().post("maps/api/place/add/json").then().assertThat().statusCode(200);
	
	JsonPath js = new JsonPath(res1);
	String status = js.getString("status");
	System.out.println("Status:- " + status);
		
	}

}
