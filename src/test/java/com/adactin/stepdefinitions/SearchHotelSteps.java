package com.adactin.stepdefinitions;

import com.adactin.drivers.DriverManager;
import com.adactin.pages.SearchHotelPage;
import com.adactin.pages.SelectHotelPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SearchHotelSteps {

    private final SearchHotelPage searchHotelPage;
    private final SelectHotelPage selectHotelPage;

    public SearchHotelSteps() {
        searchHotelPage = new SearchHotelPage();
        selectHotelPage = new SelectHotelPage();
    }

    @Given("User is on Search Hotel page")
    public void userIsOnSearchHotelPage() {
        Assert.assertTrue(searchHotelPage.isOnSearchPage(), "User is not on Search Hotel page");
        LogUtils.info("User is on Search Hotel page");
    }

    @Given("User has searched for hotels with valid details")
    public void userHasSearchedHotels() {
        userIsOnSearchHotelPage();
        searchHotelPage.searchHotel("Sydney", "Hotel Creek", "Standard",
                "1", "30/06/2026", "02/07/2026", "2", "0");
    }

    @When("User selects location {string}")
    public void userSelectsLocation(String location) {
        searchHotelPage.selectLocation(location);
    }

    @And("User selects hotel {string}")
    public void userSelectsHotel(String hotel) {
        searchHotelPage.selectHotel(hotel);
    }

    @And("User selects room type {string}")
    public void userSelectsRoomType(String roomType) {
        searchHotelPage.selectRoomType(roomType);
    }

    @And("User selects number of rooms {string}")
    public void userSelectsNumberOfRooms(String rooms) {
        searchHotelPage.selectNumberOfRooms(rooms);
    }

    @And("User enters check-in date {string}")
    public void userEntersCheckInDate(String date) {
        searchHotelPage.enterCheckInDate(date);
    }

    @And("User enters check-out date {string}")
    public void userEntersCheckOutDate(String date) {
        searchHotelPage.enterCheckOutDate(date);
    }

    @And("User selects adults per room {string}")
    public void userSelectsAdults(String adults) {
        searchHotelPage.selectAdultsPerRoom(adults);
    }

    @And("User selects children per room {string}")
    public void userSelectsChildren(String children) {
        searchHotelPage.selectChildrenPerRoom(children);
    }

    @And("User clicks on Search button")
    public void userClicksSearch() {
        searchHotelPage.clickSearch();
    }

    @When("User clicks on Search button without selecting any fields")
    public void userClicksSearchWithoutSelection() {
        searchHotelPage.clickSearch();
    }

    @Then("Search results should be displayed")
    public void searchResultsShouldBeDisplayed() {
        Assert.assertTrue(selectHotelPage.isOnSelectHotelPage() ||
                          DriverManager.getDriver().getPageSource().contains("Select Hotel"),
                "Search results not displayed");
    }

    @Then("User should be navigated to Select Hotel page")
    public void userNavigatedToSelectHotel() {
        Assert.assertTrue(selectHotelPage.isOnSelectHotelPage(),
                "User is not on Select Hotel page");
    }

    @Then("Location validation error should be displayed")
    public void locationValidationErrorDisplayed() {
        Assert.assertTrue(searchHotelPage.isLocationErrorDisplayed(),
                "Location validation error not displayed");
    }

    @Then("Date validation error {string} should be displayed")
    public void dateValidationErrorDisplayed(String expectedError) {
        String actualError = searchHotelPage.getDateValidationError();
        Assert.assertTrue(actualError.contains(expectedError),
                "Expected: " + expectedError + " but got: " + actualError);
    }

    @Then("Check-in date validation error should be displayed")
    public void checkInValidationErrorDisplayed() {
        Assert.assertTrue(searchHotelPage.getCheckInError().contains("Check-In") ||
                          searchHotelPage.isLocationErrorDisplayed(),
                "Check-in date validation error not displayed");
    }
}
