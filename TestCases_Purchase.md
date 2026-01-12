## Purchase Payment – Test Cases

| TC_ID | Test Scenario | Test Type | Priority | Description |
|-------|---------------|-----------|----------|-------------|
| TC_PUR_001 | Create purchase payment with minimal required fields | Sanity, Regression, Integration | High | Verify payment is created successfully using minimal mandatory fields with workflow=DIRECT |
| TC_PUR_002 | Create purchase payment with invalid workflow | Regression | High | Verify payment creation fails when workflow is not DIRECT |
| TC_PUR_003 | Create purchase payment with missing mandatory field | Regression | High | Verify appropriate error is returned when a mandatory field like account_id is missing |
| TC_PUR_004 | Create purchase payment with maximal fields | Regression, Integration | Medium | Verify payment creation succeeds when optional fields such as customer_payer and additional_data are provided |
| TC_PUR_005 | Create purchase payment with invalid card number | Regression | High | Verify payment fails when an invalid or blocked card number is used |


## Functional Requirements

- The system should allow creation of a purchase payment with minimal mandatory fields.
- The workflow field must accept only the value DIRECT.
- The system should return an error when mandatory fields such as account_id are missing.
- The system should reject invalid workflow values.
- The system should handle both minimal and maximal request payloads correctly.
- The system should return appropriate error responses for invalid card details.

## Non-Functional Requirements

- The payment API should respond within an acceptable time limit.
- The system should ensure secure handling of sensitive data such as card details and API keys.
- The API should support idempotent requests to prevent duplicate payments.
- The system should be reliable and consistently available during payment processing.
- Error responses should be clear, consistent, and meaningful for debugging and integration.


