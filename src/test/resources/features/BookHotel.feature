Feature: Book Hotel Functionality
  As a logged-in user
  I want to book a hotel by providing personal and payment details
  So that I can confirm my reservation

  Background:
    Given User is logged into the Adactin Hotel application
    And User has searched for hotels
    And User has selected a hotel
    And User is on the Book Hotel page

  @Positive @Regression @Smoke
  Scenario: TC_BOOK_POS_001 - Verify successful hotel booking with valid details
    When User enters first name "John"
    And User enters last name "Doe"
    And User enters billing address "123 Main Street, New York, NY 10001"
    And User enters credit card number "1234567890123456"
    And User selects credit card type "Visa"
    And User selects expiry month "December"
    And User selects expiry year "2026"
    And User enters CVV "123"
    And User clicks on Book Now button
    Then Booking should be successful
    And Booking confirmation page should be displayed with order number

  @Negative @Regression
  Scenario: TC_BOOK_NEG_001 - Verify booking with empty mandatory fields
    When User clicks on Book Now button without filling any details
    Then Validation errors should be displayed for all mandatory fields:
      | First Name     |
      | Last Name      |
      | Billing Address|
      | Credit Card No |
      | Card Type      |
      | Expiry Date    |
      | CVV Number     |

  @Negative @Regression
  Scenario: TC_BOOK_NEG_002 - Verify booking with invalid credit card number
    When User enters first name "John"
    And User enters last name "Doe"
    And User enters billing address "123 Main Street"
    And User enters credit card number "1234"
    And User selects credit card type "Visa"
    And User selects expiry month "December"
    And User selects expiry year "2026"
    And User enters CVV "123"
    And User clicks on Book Now button
    Then Invalid credit card error should be displayed
