package com.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import files.ReUsableMethods;
import files.payload;

public class Basicstatic {

	// validate if Add place API is working as expected

	// given - all input details,
	// when - submit the API, - http response method
	// Then - Validate the response
	
	// convert content to string (First convert data to byte, byte to string)

	public static void main(String args[]) throws Exception {

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response = RestAssured.given().log().all().queryParam("Key", "qaclick123").header("Content-Type", "application/json")
				.body(Files.readAllBytes(Paths.get("F:\\Shashank-Education\\API\\addPlace.json"))).when().post("maps/api/place/add/json").then().assertThat().statusCode(200)
				.body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response()
				.asString();
		System.out.println("Response 1:- " + response);

		
		JsonPath js = new JsonPath(response); // for pasrsing json
		String placeId = js.getString("place_id");
		System.out.println("Place:- " + placeId);
		System.out.println("Status:- " + js.getString("status"));
		System.out.println("Scope:- " + js.getString("scope"));

		
      
	}

}
