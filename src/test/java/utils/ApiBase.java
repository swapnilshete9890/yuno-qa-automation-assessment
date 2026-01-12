package utils;

import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;

public class ApiBase {

    protected RequestSpecification request;

    public void setupRequest() 
    {
    	RestAssured.baseURI = "https://api.example.com"; // placeholder
    	request = RestAssured.given()
    	        .header("Content-Type", "application/json")
    	        .header("public-api-key", "test-public-key")
    	        .header("private-secret-key", "test-private-key")
    	        .header("x-idempotency-key", "mock-idempotency-key");
    }
}
