Feature: Forgot Password Functionality
  As a registered user
  I want to reset my forgotten password
  So that I can regain access to my account

  Background:
    Given User navigates to the Adactin Hotel application
    And User is on the Login Page

  @Positive @Regression
  Scenario: TC_FP_POS_001 - Verify forgot password with valid email
    When User clicks on Forgot Password link
    And User is on Forgot Password page
    And User enters email "testuser@example.com"
    And User clicks on Submit button
    Then Password reset confirmation message should be displayed

  @Negative @Regression
  Scenario: TC_FP_NEG_001 - Verify forgot password with invalid email
    When User clicks on Forgot Password link
    And User is on Forgot Password page
    And User enters email "nonexistent@example.com"
    And User clicks on Submit button
    Then Email not found error should be displayed

  @Negative @Regression
  Scenario: TC_FP_NEG_002 - Verify forgot password with empty email
    When User clicks on Forgot Password link
    And User is on Forgot Password page
    And User leaves email field empty
    And User clicks on Submit button
    Then Email field validation error should be displayed
