package com.JSONPathRead;

import io.restassured.path.json.JsonPath;

public class JsonPathReadSubClass {

	public void jsonpathReadmethod() {
		// TODO Auto-generated method stub

		String jsonString = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";

		JsonPath jsonpath = new JsonPath(jsonString);

		String name = jsonpath.get("name");

		System.out.println(name);
	}

}
