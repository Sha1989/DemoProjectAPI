package com.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import files.ReUsableMethods;
import files.payload;

public class Baspractic {

	// validate if Add place API is working as expected

	// given - all input details,
	// when - submit the API, - http response method
	// Then - Validate the response

	public static void main(String args[]) {

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String res = given().log().all().queryParam("Key", "qaclick123").header("Content-Type", "application/json")
				.body(payload.AddPlace()).when().post("maps/api/place/add/json").asString();
		System.out.println("Res:- " + res);
		String response = given().log().all().queryParam("Key", "qaclick123").header("Content-Type", "application/json")
				.body(payload.AddPlace()).when().post("maps/api/place/add/json").then().assertThat().statusCode(200)
				.body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response()
				.asString();
		System.out.println("Response 1:- " + response);

		
		JsonPath js = new JsonPath(response); // for pasrsing json
		String placeId = js.getString("place_id");
		System.out.println("Place ID:- " + placeId);
		System.out.println(js.getString("status"));

		// update place with new address

		String response1 = given().log().all().queryParam("Key", "qaclick123")
				.header("Content-Type", "application/json")
				.body("{\r\n" + "  \"place_id\":\"" + placeId + "\",\r\n" + "  \"address\":\"newAddress\", \r\n"
						+ "  \"key\":\"qaclick123\" \r\n" + "}")
				.when().put("/maps/api/place/update/json").then().assertThat().statusCode(200).extract().response()
				.asString();
		System.out.println(response1);
		JsonPath js2 = new JsonPath(response1);
		System.out.println(js2.getString("msg"));
		System.out.println("Response resuse:- " + ReUsableMethods.rawToJson(response1).getString("msg"));
		Assert.assertEquals(js2.getString("msg"), "Address successfully updated");

		// Get Place
		String getResponse = given().log().all().queryParam("Key", "qaclick123").queryParam("place_id", placeId).when()
				.get("/maps/api/place/get/json").then().extract().response().asString();
		System.out.println("Response:- " + getResponse);
		;
      
	}

}
