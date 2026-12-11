package com.test.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthenticationAPIPrac {
	
	public static void main(String args[]) {
		
		
		RestAssured.baseURI = "";
		 
		RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi";
		
		RequestSpecification tkn = RestAssured.given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
				.formParam("grant_type", "client_credentials")
				.formParam("scope", "trust");
		Response tknr = tkn.when().post("/oauth2/resourceOwner/token");
		System.out.println("Token Status Code:- " + tknr.statusCode());
		System.out.println("Token Response:- " + tknr.asPrettyString());
		
		JsonPath js = new JsonPath(tknr.then().extract().asString());
		System.out.println("Token:- " + js.getString("access_token"));
		
		RequestSpecification req = RestAssured.given().queryParam("access_token", js.getString("access_token"));
		Response res = req.when().get("/getCourseDetails");
		System.out.println(res.asPrettyString());
		System.out.println(res.statusCode());
		
	}

}
