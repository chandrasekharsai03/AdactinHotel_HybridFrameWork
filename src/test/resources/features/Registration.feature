Feature: User Registration
  As a new user
  I want to register on Adactin Hotel App
  So that I can access the booking features

  Background:
    Given User navigates to the Adactin Hotel application
    And User is on the Login Page
    When User clicks on New User Register Here link
    Then User should be on Registration Page

  @Positive @Regression
  Scenario: TC_REG_POS_001 - Verify new user registration with valid details
    When User enters registration username "testuser_auto_12345"
    And User enters registration password "Test@1234"
    And User enters confirm password "Test@1234"
    And User enters full name "Test Automation User"
    And User enters registration email "testauto12345@example.com"
    And User accepts terms and conditions
    And User clicks on Register button
    Then User registration should be successful

  @Negative @Regression
  Scenario: TC_REG_NEG_001 - Verify registration with empty mandatory fields
    When User clicks on Register button without filling any fields
    Then Validation errors should be displayed for all mandatory fields

  @Negative @Regression
  Scenario: TC_REG_NEG_002 - Verify password validation rules
    When User enters registration username "testuser_auto_12346"
    And User enters registration password "123"
    And User enters confirm password "123"
    And User enters full name "Test User"
    And User enters registration email "testauto12346@example.com"
    And User clicks on Register button
    Then Password validation error should be displayed

  @Negative @Regression
  Scenario: TC_REG_NEG_003 - Verify password mismatch
    When User enters registration password "Test@1234"
    And User enters confirm password "DifferentPass123"
    Then Password mismatch error should be displayed

  @Negative @Regression
  Scenario: TC_REG_NEG_004 - Verify email validation
    When User enters registration username "testuser_auto_12347"
    And User enters registration password "Test@1234"
    And User enters confirm password "Test@1234"
    And User enters full name "Test User"
    And User enters registration email "invalid-email"
    And User clicks on Register button
    Then Email validation error should be displayed
