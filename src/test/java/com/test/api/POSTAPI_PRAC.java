package com.test.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class POSTAPI_PRAC {
	
	public static void main(String args[]) {
		
		// POST API
		String playload = "{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"title\": \"string\",\r\n"
				+ "  \"dueDate\": \"2026-12-11T05:59:41.950Z\",\r\n"
				+ "  \"completed\": true\r\n"
				+ "}";
		RestAssured.baseURI = "https://fakerestapi.azurewebsites.net";
		RequestSpecification spec = RestAssured.given().header("content-type", "application/json").body(playload);
		Response res = spec.when().post("/api/v1/Activities");
		System.out.print(res.statusCode());
		System.out.println("Response:- " + res.asPrettyString());
		JsonPath js = new JsonPath(res.toString());
		
	// Get API
		RequestSpecification gets = RestAssured.given();
		Response getr = gets.when().get("/api/v1/Activities/1");
		System.out.println("Status Code:- " + getr.statusCode());
		System.out.println("Get Response:- " + getr.asPrettyString());
		
		// PUT API
		String playloadput = "{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"title\": \"string\",\r\n"
				+ "  \"dueDate\": \"2026-12-11T06:55:02.794Z\",\r\n"
				+ "  \"completed\": true\r\n"
				+ "}";
		RequestSpecification puts = RestAssured.given().header("content-type", "application/json").body(playloadput);
		Response putr = puts.when().put("/api/v1/Activities/1");
		System.out.println("PUT Status Code:- " + putr.statusCode());
		System.out.println("PUT Response:- " + putr.asPrettyString());
		
		// Delete API
		RequestSpecification reqd = RestAssured.given();
		Response resd = reqd.when().delete("/api/v1/Activities/1");
		System.out.println("Delete Status Code:- " + resd.statusCode());
		
		
		
		
		
	}

}
