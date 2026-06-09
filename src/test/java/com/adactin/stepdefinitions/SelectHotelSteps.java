package com.adactin.stepdefinitions;

import com.adactin.drivers.DriverManager;
import com.adactin.pages.BookHotelPage;
import com.adactin.pages.SearchHotelPage;
import com.adactin.pages.SelectHotelPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SelectHotelSteps {

    private final SelectHotelPage selectHotelPage;
    private final BookHotelPage bookHotelPage;
    private final SearchHotelPage searchHotelPage;

    public SelectHotelSteps() {
        selectHotelPage = new SelectHotelPage();
        bookHotelPage = new BookHotelPage();
        searchHotelPage = new SearchHotelPage();
    }

    @Given("User is on the Select Hotel page")
    public void userIsOnSelectHotelPage() {
        Assert.assertTrue(selectHotelPage.isOnSelectHotelPage(),
                "User is not on Select Hotel page");
        LogUtils.info("User is on Select Hotel page");
    }

    @When("User selects a hotel radio button")
    public void userSelectsHotelRadio() {
        selectHotelPage.selectHotel();
    }

    @And("User clicks on Continue button")
    public void userClicksContinue() {
        selectHotelPage.clickContinue();
    }

    @When("User clicks on Continue button without selecting any hotel")
    public void userClicksContinueWithoutSelection() {
        selectHotelPage.clickContinue();
    }

    @Then("User should be navigated to Book Hotel page")
    public void userShouldBeOnBookHotelPage() {
        Assert.assertTrue(bookHotelPage.isOnBookHotelPage(),
                "User is not on Book Hotel page");
        LogUtils.info("User is on Book Hotel page");
    }

    @Then("Hotel selection error {string} should be displayed")
    public void hotelSelectionErrorShouldBeDisplayed(String expectedError) {
        Assert.assertTrue(selectHotelPage.isRadioButtonErrorDisplayed(),
                "Radio button error not displayed");
        String actualError = selectHotelPage.getRadioButtonError();
        Assert.assertTrue(actualError.contains(expectedError),
                "Expected: " + expectedError + " but got: " + actualError);
    }

    @And("User clicks on Cancel button")
    public void userClicksCancel() {
        selectHotelPage.clickCancel();
    }

    @Then("User should be navigated back to Search Hotel page")
    public void userShouldBeOnSearchHotelPage() {
        Assert.assertTrue(searchHotelPage.isOnSearchPage() ||
                          DriverManager.getDriver().getCurrentUrl().contains("SearchHotel"),
                "User is not back on Search Hotel page");
    }
}
