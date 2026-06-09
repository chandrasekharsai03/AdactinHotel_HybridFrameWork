Feature: Select Hotel Functionality
  As a logged-in user who searched for hotels
  I want to select a hotel from the results
  So that I can proceed to book it

  Background:
    Given User is logged into the Adactin Hotel application
    And User has searched for hotels with valid details
    And User is on the Select Hotel page

  @Positive @Regression
  Scenario: TC_SELECT_POS_001 - Verify selecting a hotel and continuing
    When User selects a hotel radio button
    And User clicks on Continue button
    Then User should be navigated to Book Hotel page

  @Negative @Regression
  Scenario: TC_SELECT_NEG_001 - Verify continuing without selecting a hotel
    When User clicks on Continue button without selecting any hotel
    Then Hotel selection error "Please Select a Hotel" should be displayed

  @Positive @Regression
  Scenario: TC_SELECT_POS_002 - Verify cancel returns to search
    When User clicks on Cancel button
    Then User should be navigated back to Search Hotel page
