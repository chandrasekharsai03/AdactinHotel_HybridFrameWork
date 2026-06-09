package com.adactin.stepdefinitions;

import com.adactin.drivers.DriverManager;
import com.adactin.pages.BookingConfirmationPage;
import com.adactin.pages.ItineraryPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ItinerarySteps {

    private final BookingConfirmationPage bookingConfirmationPage;
    private final ItineraryPage itineraryPage;
    private String capturedOrderId;

    public ItinerarySteps() {
        bookingConfirmationPage = new BookingConfirmationPage();
        itineraryPage = new ItineraryPage();
    }

    @Given("User has a confirmed booking")
    public void userHasConfirmedBooking() {
        capturedOrderId = bookingConfirmationPage.getOrderNumber();
        Assert.assertNotNull(capturedOrderId, "No confirmed booking found");
        LogUtils.info("User has confirmed booking with Order ID: {}", capturedOrderId);
    }

    @When("User navigates to Booked Itinerary page")
    public void userNavigatesToItinerary() {
        bookingConfirmationPage.clickBookedItinerary();
        Assert.assertTrue(itineraryPage.isOnItineraryPage(),
                "User is not on Itinerary page");
        LogUtils.info("User navigated to Booked Itinerary page");
    }

    @And("User searches for booking by order ID")
    public void userSearchesByOrderId() {
        if (capturedOrderId == null) {
            capturedOrderId = bookingConfirmationPage.getOrderNumber();
        }
        itineraryPage.searchOrderById(capturedOrderId);
    }

    @Then("The booking details should be displayed")
    public void bookingDetailsDisplayed() {
        Assert.assertTrue(itineraryPage.isBookingDisplayed(capturedOrderId),
                "Booking details not displayed for Order ID: " + capturedOrderId);
        LogUtils.info("Booking details displayed for Order ID: {}", capturedOrderId);
    }

    @And("User cancels the booking")
    public void userCancelsBooking() {
        itineraryPage.cancelBooking(capturedOrderId);
        LogUtils.info("Cancelled booking: {}", capturedOrderId);
    }

    @Then("Booking cancellation should be confirmed")
    public void bookingCancellationConfirmed() {
        Assert.assertTrue(itineraryPage.isCancellationConfirmed(capturedOrderId),
                "Booking cancellation not confirmed");
        LogUtils.info("Booking cancellation confirmed");
    }

    @When("User searches for booking with invalid order ID")
    public void userSearchesWithInvalidOrderId() {
        itineraryPage.searchOrderById("INVALID_ORDER_12345");
    }

    @Then("{string} error should be displayed")
    public void errorShouldBeDisplayed(String expectedError) {
        if (itineraryPage.isSearchErrorDisplayed()) {
            String actualError = itineraryPage.getSearchError();
            Assert.assertTrue(actualError.contains(expectedError),
                    "Expected: " + expectedError + " but got: " + actualError);
        } else {
            Assert.assertTrue(DriverManager.getDriver().getPageSource().contains(expectedError),
                    "Expected error message not found in page");
        }
    }

    @Then("All existing bookings should be displayed")
    public void allExistingBookingsDisplayed() {
        Assert.assertTrue(itineraryPage.isOnItineraryPage(),
                "Itinerary page not displayed with bookings");
        LogUtils.info("All existing bookings are displayed");
    }
}
