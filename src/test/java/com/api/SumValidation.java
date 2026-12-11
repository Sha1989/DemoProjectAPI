package com.api;

import files.payload;
import io.restassured.path.json.JsonPath;

public class SumValidation {

	public static void main(String args[]) {

		JsonPath js = new JsonPath(payload.CoursePrice());
         int totalPrice = 0 ;
		// print number of course
		int count = js.getInt("courses.size()");
		 for(int i=0; i<count; i++) {
	    	 String price =    js.getString("courses["+i+"].price");
	    	int pc = Integer.parseInt(price);
	    	// System.out.println(detail);
	    	 totalPrice= totalPrice + pc;
	    	 
	     }
		 System.out.println(totalPrice);
	}

}
