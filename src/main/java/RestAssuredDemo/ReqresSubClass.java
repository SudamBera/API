package RestAssuredDemo;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;

public class ReqresSubClass {
	
	
	 public void Singleuser() {
		
		 
		     given()
			.when()
			.get("https://reqres.in/api/users/2")
			.then()
			.log().all();
}

	      public void listuser() {

			     given()
				.when()
				.get("https://reqres.in/api/users?page=2")
				.then()
				.log().all();

		}
	      
	      public void createuser() {
			
//        url:https://reqres.in/api/users
//        	body:{
//        	    "name": "morpheus",
//        	    "job": "leader"
        	    	
  //      	}
//	    	  type of method: post
//	    	  
//	    	  content type:application json
	    	  
	    	  given()
	    	  .contentType(ContentType.JSON)
	    	  .body("{\r\n"
	    	  		+ "    \"name\": \"morpheus\",\r\n"
	    	  		+ "    \"job\": \"leader\"\r\n"
	    	  		+ "}")
	    	  .when()
	    	  .post("https://reqres.in/api/users")
	    	  .then().log().all();
	    	  
	    	  // here instead of all if we go with body  or status code
	    	  // like   .then().log().body(); or  .then().log().status code();
		}
	 public void updateuser() {
		 given()
   	  .contentType(ContentType.JSON)
   	  .body("{\r\n"
   	  		+ "    \"name\": \"morpheus\",\r\n"
   	  		+ "    \"job\": \"leader\"\r\n"
   	  		+ "}")
   	  .when()
   	  .put("https://reqres.in/api/users/2")
   	  .then().log().all();
		

	}
	 
	 public void deleteuser() {
		 given()
 	   	  .when()
	   	  .delete("https://reqres.in/api/users/2")
	   	  .then().log().all();
				

	}
	 
	 
}
