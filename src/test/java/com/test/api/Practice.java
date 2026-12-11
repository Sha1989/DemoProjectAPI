package com.test.api;

import java.io.File;
import java.nio.file.Files;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Practice {
	
	public static void main(String args[]) {
		
		RestAssured.baseURI = "https://bookstore.toolsqa.com";
		
		// First Option -
		RequestSpecification spc = RestAssured.given();
		Response response = spc.get("/BookStore/v1/Books");
		
		
		System.out.println("Status Code:- " + response.statusCode());
		System.out.println("Response:- " + response.then().extract().asString());
		
		// Second option
		Response res = spc.when().get("/BookStore/v1/Books");
	    System.out.println(res.getStatusCode());
	    System.out.println(res.then().extract().asString());
	    
	    
	    JsonPath js = new JsonPath(res.then().extract().asString());
	    System.out.println("Books:- " + js.getString("books"));
	    
	    System.out.println("Headers:- " + res.getHeaders());
	    System.out.println("Content-Type:- " + res.header("Content-Type"));
	    
	    System.out.println("Response JSON:- " + res.body().asString());
	}
		
	

}
