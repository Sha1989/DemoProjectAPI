package com.api;

import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplextJsonParse {

	
	public static void main(String args[]) {
		
		JsonPath js = new JsonPath(payload.CoursePrice());
		
		// print number of course
	int count =	js.getInt("courses.size()");
	System.out.println(count);
	
	// print purchase amount
     String title =    js.getString("courses[0].title");
     
     for(int i=0; i<count; i++) {
    	 String detail =    js.getString("courses["+i+"].title");
    	 String price =	 js.getString("courses["+i+"].price");
     	System.out.println("Price:- " + price);
    	// System.out.println(detail);
		/*
		 * if(detail.equals("RPA")) { String price =
		 * js.getString("courses["+i+"].price"); System.out.println("Price:- " + price);
		 * }
		 */
     }
   //  System.out.println(title);
		
	}
}
