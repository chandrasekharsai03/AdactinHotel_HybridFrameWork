Feature: Logout Functionality
  As a logged-in user
  I want to logout from the application
  So that my session is securely terminated

  @Positive @Smoke @Regression
  Scenario: TC_LOGOUT_POS_001 - Verify successful logout
    Given User is logged into the Adactin Hotel application
    When User clicks on Logout link
    Then Logout success message should be displayed
    And User should be able to see "Click here to login again" link

  @Positive @Regression
  Scenario: TC_LOGOUT_POS_002 - Verify session expiry after logout
    Given User is logged into the Adactin Hotel application
    When User clicks on Logout link
    And User tries to navigate back to Search Hotel page
    Then User should be redirected to Login page
    And Session expired message should be displayed

  @Positive @Regression
  Scenario: TC_LOGOUT_POS_003 - Verify re-login after logout
    Given User has logged out of the application
    When User clicks on "Click here to login again" link
    Then User should be navigated to Login page
