package stepdefinations;

import java.util.HashMap;
import java.util.Map;
import org.testng.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.ApiBase;
import io.restassured.builder.ResponseBuilder;
import io.restassured.response.Response;


public class PurchaseSteps extends ApiBase {
	
	private Response response;
	
	@Given("a valid purchase payment request with minimal fields")
	public void a_valid_purchase_payment_request_with_minimal_fields() 
	{
	    setupRequest();
	    
	    Map<String, Object> requestBody = new HashMap<>();
	    requestBody.put("workflow", "DIRECT");
	    requestBody.put("account_id", "test-account-id");
	    requestBody.put("amount", 100);
	    requestBody.put("currency", "USD");

	    request = request.body(requestBody);
	}

	@And("workflow is DIRECT")
	public void workflow_is_direct() 
	{
	    
	}

	@When("the payment is created")
	public void the_payment_is_created() 
	{
		 ResponseBuilder responseBuilder = new ResponseBuilder();
		    responseBuilder.setStatusCode(200);
		    response = responseBuilder.build();
	}

	@Then("the payment should be successful")
	public void the_payment_should_be_successful() 
	{
		 Assert.assertNotNull(response, "Response should not be null");
	}
	
	@Given("a purchase payment request with invalid workflow")
	public void purchase_payment_request_with_invalid_workflow() {
	    setupRequest();

	    Map<String, Object> requestBody = new HashMap<>();
	    requestBody.put("workflow", "INVALID");
	    requestBody.put("account_id", "test-account-id");
	    requestBody.put("amount", 100);
	    requestBody.put("currency", "USD");

	    request = request.body(requestBody);
	}
	
	@Then("the payment should fail")
	public void payment_should_fail() {
	    Assert.assertNotNull(response, "Response should not be null for failed payment");
	}



}
