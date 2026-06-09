Feature: Login Functionality
  As a registered user of Adactin Hotel App
  I want to login to the application
  So that I can book hotels

  Background:
    Given User navigates to the Adactin Hotel application
    And User is on the Login Page

  @Positive @Smoke @Regression
  Scenario: TC_LOGIN_POS_001 - Verify valid login with correct credentials
    When User enters valid username and password
    And User clicks on Login button
    Then User should be navigated to Search Hotel page
    And Welcome message should be displayed with username

  @Negative @Regression
  Scenario: TC_LOGIN_NEG_001 - Verify login with invalid username
    When User enters username "invalidUser123"
    And User enters password "validPass"
    And User clicks on Login button
    Then Error message "Invalid Login details" should be displayed

  @Negative @Regression
  Scenario: TC_LOGIN_NEG_002 - Verify login with invalid password
    When User enters username "validUser"
    And User enters password "wrongPassword"
    And User clicks on Login button
    Then Error message "Invalid Login details" should be displayed

  @Negative @Regression
  Scenario: TC_LOGIN_NEG_003 - Verify login with empty username
    When User leaves username field empty
    And User enters password "validPass"
    And User clicks on Login button
    Then Validation error should be displayed for username field

  @Negative @Regression
  Scenario: TC_LOGIN_NEG_004 - Verify login with empty password
    When User enters username "validUser"
    And User leaves password field empty
    And User clicks on Login button
    Then Validation error should be displayed for password field

  @Negative @Regression
  Scenario: TC_LOGIN_NEG_005 - Verify login with empty credentials
    When User leaves username field empty
    And User leaves password field empty
    And User clicks on Login button
    Then Validation error should be displayed for username field

  @Negative @Regression
  Scenario: TC_LOGIN_NEG_006 - Verify login with invalid credentials
    When User enters username "invalidUser"
    And User enters password "invalidPass"
    And User clicks on Login button
    Then Error message "Invalid Login details" should be displayed
