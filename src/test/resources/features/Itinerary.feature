Feature: Booked Itinerary Functionality
  As a logged-in user with confirmed bookings
  I want to view and manage my bookings
  So that I can review or cancel them

  Background:
    Given User is logged into the Adactin Hotel application
    And User has a confirmed booking

  @Positive @Regression
  Scenario: TC_ITIN_POS_001 - Verify search booking by order ID
    When User navigates to Booked Itinerary page
    And User searches for booking by order ID
    Then The booking details should be displayed

  @Positive @Regression
  Scenario: TC_ITIN_POS_002 - Verify cancel booking
    When User navigates to Booked Itinerary page
    And User searches for booking by order ID
    And User cancels the booking
    Then Booking cancellation should be confirmed

  @Negative @Regression
  Scenario: TC_ITIN_NEG_001 - Verify search with invalid order ID
    When User navigates to Booked Itinerary page
    And User searches for booking with invalid order ID
    Then "No records found" error should be displayed

  @Positive @Regression
  Scenario: TC_ITIN_POS_003 - Verify view all bookings
    When User navigates to Booked Itinerary page
    Then All existing bookings should be displayed
