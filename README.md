# Yuno API Automation – QA Assessment

## Overview
This project is a BDD-based API automation framework created as part of the Yuno QA Automation Engineer assessment.
The framework is designed to validate payment orchestration workflows using Cucumber and Java, following industry-standard best practices.

## Tech Stack
- Java 17
- Maven
- Cucumber (BDD)
- TestNG
- Rest Assured

## Covered Scenarios
### Purchase Payment
- Create purchase payment with minimal required fields (Positive scenario)
- Create purchase payment with invalid workflow (Negative scenario)
- Test cases documented for additional scenarios such as missing mandatory fields, maximal payload, and invalid card details

## Project Structure
src
└── test
├── java
│ ├── runners
│ ├── stepdefinitions
│ └── utils
└── resources
└── features