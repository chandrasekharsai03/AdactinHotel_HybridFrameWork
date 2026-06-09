Feature: Search Hotel Functionality
  As a logged-in user
  I want to search for hotels
  So that I can find and book suitable accommodation

  Background:
    Given User is logged into the Adactin Hotel application
    And User is on Search Hotel page

  @Positive @Smoke @Regression
  Scenario: TC_SEARCH_POS_001 - Verify hotel search with valid details
    When User selects location "Sydney"
    And User selects hotel "Hotel Creek"
    And User selects room type "Standard"
    And User selects number of rooms "1"
    And User enters check-in date "30/06/2026"
    And User enters check-out date "02/07/2026"
    And User selects adults per room "2"
    And User selects children per room "0"
    And User clicks on Search button
    Then Search results should be displayed
    And User should be navigated to Select Hotel page

  @Negative @Regression
  Scenario: TC_SEARCH_NEG_001 - Verify search with empty location
    When User clicks on Search button without selecting any fields
    Then Location validation error should be displayed

  @Negative @Regression
  Scenario: TC_SEARCH_NEG_002 - Verify date validation for check-in before check-out
    When User selects location "Sydney"
    And User enters check-in date "05/07/2026"
    And User enters check-out date "03/07/2026"
    And User clicks on Search button
    Then Date validation error "Check-In Date shall be before Check-Out Date" should be displayed

  @Negative @Regression
  Scenario: TC_SEARCH_NEG_003 - Verify date validation for past dates
    When User selects location "Sydney"
    And User enters check-in date "01/01/2020"
    And User enters check-out date "05/01/2020"
    And User clicks on Search button
    Then Check-in date validation error should be displayed

  @Positive @Regression
  Scenario: TC_SEARCH_POS_002 - Verify search with different locations
    When User selects location "London"
    And User selects hotel "Hotel Sunshine"
    And User selects room type "Deluxe"
    And User selects number of rooms "2"
    And User enters check-in date "30/06/2026"
    And User enters check-out date "04/07/2026"
    And User selects adults per room "2"
    And User selects children per room "1"
    And User clicks on Search button
    Then Search results should be displayed
