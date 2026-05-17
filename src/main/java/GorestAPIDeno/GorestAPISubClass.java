package GorestAPIDeno;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;

public class GorestAPISubClass {
	
	
	public void getusersdetails() {
		// TODO Auto-generated method stub

	    given()
				.when()
				.get("https://gorest.co.in/public/v2/users/628259")
				.then()
				.log().all();
	   
	}
	
	public void deleteuser() {
		// TODO Auto-generated method stub

		 given()
		 .header("Authorization","Bearer 9bc9deef8b03f6abe4e2f68ae7930d158520356e22d812983f5be772d5c0d456")
	   	  .when()
	   	  .delete("https://gorest.co.in/public/v2/users/628259")
	   	  .then().log().all();
		
	}
	
	public void createuser() {
		// TODO Auto-generated method stub
  		 given()
  		.header("Authorization","Bearer 9bc9deef8b03f6abe4e2f68ae7930d158520356e22d812983f5be772d5c0d456")
   	  .contentType(ContentType.JSON)
   	  .body("{\r\n"
   	  		+ "    \"name\": \"morpheus\",\r\n"
   	  		+ "    \"job\": \"leader\"\r\n"
   	  		+ "}")
   	  .when()
   	  .post("https://reqres.in/api/users")
   	  .then().log().all();
	}
	
	
	}
	


