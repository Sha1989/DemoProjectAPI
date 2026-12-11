package com.test.api;

import static io.restassured.RestAssured.given;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class TEST_GET {
	
	public static void main(String args[]) {
		
		RestAssured.baseURI = "https://rahulshettyacademy.com/";
		RequestSpecification request =  given().queryParam("Key", "qaclick123").queryParam("place_id", "c392c71e93fd2eab7c8056fe4ff41a39")
				.header("content-type", "application-json");
		Response response = request.when().get("/maps/api/place/get/json");
	String res =	response.then().extract().asString();
	System.out.println("Respnse:- " + response.statusCode());
	
	RequestSpecification reqs = given().queryParam("Key", "qaclick123").header("content-type", "application/json").body(payload.AddPlace());
	Response re = reqs.when().post("/maps/api/place/add/json");
	String rest = re.then().extract().asPrettyString();
	System.out.println("Post:- " + rest);
		
	}

}
