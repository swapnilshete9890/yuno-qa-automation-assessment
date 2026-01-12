Feature: Purchase Payment

  @sanity @regression @integration
  @PaymentWithMinimalField
  Scenario: Create purchase payment with minimal required fields
    Given a valid purchase payment request with minimal fields
    And workflow is DIRECT
    When the payment is created
    Then the payment should be successful
    
  @regression  
  @PaymentWithInvalidWorkflow
  Scenario: Create purchase payment with invalid workflow
	  Given a purchase payment request with invalid workflow
	  When the payment is created
	  Then the payment should fail
    
