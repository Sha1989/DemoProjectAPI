package com.test.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class GETAPITesti {

	public static void main(String args[]) {

		RestAssured.baseURI = "https://rahulshettyacademy.com/";

		RequestSpecification request = given().log().all().queryParam("Key", "qaclick123")
				.param("place_id", "c392c71e93fd2eab7c8056fe4ff41a39").header("content-type", "application-json");
		Response response = request.when().get("/maps/api/place/get/json");
		System.out.println("Response:- " + response.statusCode());

		RequestSpecification reques = given().log().all().queryParam("Key", "qaclick123")
				.header("content-type", "application/json").body(payload.AddPlace());
		;
		Response res = reques.when().post("/maps/api/place/add/json");

		System.out.println("POST:- " + res.then().extract().response().asString());
		

	}

}
