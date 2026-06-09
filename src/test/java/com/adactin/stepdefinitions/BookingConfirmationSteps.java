package com.adactin.stepdefinitions;

import com.adactin.pages.BookingConfirmationPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BookingConfirmationSteps {

    private final BookingConfirmationPage bookingConfirmationPage;

    public BookingConfirmationSteps() {
        bookingConfirmationPage = new BookingConfirmationPage();
    }

    @Then("Booking confirmation should be displayed with order number")
    public void bookingConfirmationDisplayed() {
        Assert.assertTrue(bookingConfirmationPage.isConfirmationDisplayed(),
                "Booking confirmation not displayed");
        Assert.assertTrue(bookingConfirmationPage.isOrderNumberGenerated(),
                "Order number was not generated");
        LogUtils.info("Booking confirmed successfully");
    }

    @When("User captures the order number")
    public String captureOrderNumber() {
        String orderNo = bookingConfirmationPage.getOrderNumber();
        Assert.assertNotNull(orderNo, "Order number is null");
        LogUtils.info("Captured Order Number: {}", orderNo);
        return orderNo;
    }

    @Then("Order number should be a valid alphanumeric string")
    public void validateOrderNumber() {
        String orderNo = bookingConfirmationPage.getOrderNumber();
        Assert.assertTrue(orderNo.matches("[A-Z0-9]+"),
                "Order number is not alphanumeric: " + orderNo);
    }
}
