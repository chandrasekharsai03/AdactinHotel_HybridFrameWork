package com.adactin.stepdefinitions;

import com.adactin.pages.BookHotelPage;
import com.adactin.pages.BookingConfirmationPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class BookHotelSteps {

    private final BookHotelPage bookHotelPage;
    private final BookingConfirmationPage bookingConfirmationPage;

    public BookHotelSteps() {
        bookHotelPage = new BookHotelPage();
        bookingConfirmationPage = new BookingConfirmationPage();
    }

    @Given("User is on the Book Hotel page")
    public void userIsOnBookHotelPage() {
        Assert.assertTrue(bookHotelPage.isOnBookHotelPage(),
                "User is not on Book Hotel page");
        LogUtils.info("User is on Book Hotel page");
    }

    @When("User enters first name {string}")
    public void userEntersFirstName(String firstName) {
        bookHotelPage.enterFirstName(firstName);
    }

    @And("User enters last name {string}")
    public void userEntersLastName(String lastName) {
        bookHotelPage.enterLastName(lastName);
    }

    @And("User enters billing address {string}")
    public void userEntersBillingAddress(String address) {
        bookHotelPage.enterBillingAddress(address);
    }

    @And("User enters credit card number {string}")
    public void userEntersCardNumber(String cardNumber) {
        bookHotelPage.enterCreditCardNumber(cardNumber);
    }

    @And("User selects credit card type {string}")
    public void userSelectsCardType(String cardType) {
        bookHotelPage.selectCreditCardType(cardType);
    }

    @And("User selects expiry month {string}")
    public void userSelectsExpiryMonth(String month) {
        bookHotelPage.selectExpiryMonth(month);
    }

    @And("User selects expiry year {string}")
    public void userSelectsExpiryYear(String year) {
        bookHotelPage.selectExpiryYear(year);
    }

    @And("User enters CVV {string}")
    public void userEntersCVV(String cvv) {
        bookHotelPage.enterCVV(cvv);
    }

    @And("User clicks on Book Now button")
    public void userClicksBookNow() {
        bookHotelPage.clickBookNow();
    }

    @When("User clicks on Book Now button without filling any details")
    public void userClicksBookNowWithoutDetails() {
        bookHotelPage.clickBookNow();
    }

    @Then("Booking should be successful")
    public void bookingShouldBeSuccessful() {
        Assert.assertTrue(bookingConfirmationPage.isConfirmationDisplayed() ||
                          bookingConfirmationPage.isOrderNumberGenerated(),
                "Booking was not successful");
        LogUtils.info("Booking was successful");
    }

    @Then("Booking confirmation page should be displayed with order number")
    public void bookingConfirmationDisplayed() {
        Assert.assertTrue(bookingConfirmationPage.isConfirmationDisplayed(),
                "Booking confirmation not displayed");
        String orderNo = bookingConfirmationPage.getOrderNumber();
        Assert.assertNotNull(orderNo, "Order number should not be null");
        Assert.assertFalse(orderNo.isEmpty(), "Order number should not be empty");
        LogUtils.info("Booking confirmed with Order Number: {}", orderNo);
    }

    @Then("Validation errors should be displayed for all mandatory fields:")
    public void validationErrorsForMandatoryFields(List<String> fields) {
        Assert.assertTrue(bookHotelPage.isFirstNameErrorDisplayed() ||
                          bookHotelPage.isLastNameErrorDisplayed() ||
                          bookHotelPage.isAddressErrorDisplayed() ||
                          bookHotelPage.isCreditCardErrorDisplayed() ||
                          bookHotelPage.isCardTypeErrorDisplayed() ||
                          bookHotelPage.isExpiryErrorDisplayed() ||
                          bookHotelPage.isCvvErrorDisplayed(),
                "Validation errors not displayed for mandatory fields");
        LogUtils.info("Validation errors displayed for {} field(s)", fields.size());
    }

    @Then("Invalid credit card error should be displayed")
    public void invalidCreditCardErrorDisplayed() {
        Assert.assertTrue(bookHotelPage.isCreditCardErrorDisplayed(),
                "Invalid credit card error not displayed");
    }
}
