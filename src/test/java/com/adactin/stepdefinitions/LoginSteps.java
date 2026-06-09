package com.adactin.stepdefinitions;

import com.adactin.config.ConfigReader;
import com.adactin.drivers.DriverManager;
import com.adactin.pages.LoginPage;
import com.adactin.pages.SearchHotelPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private final LoginPage loginPage;
    private final SearchHotelPage searchHotelPage;

    public LoginSteps() {
        loginPage = new LoginPage();
        searchHotelPage = new SearchHotelPage();
    }

    @Given("User navigates to the Adactin Hotel application")
    public void userNavigatesToApplication() {
        DriverManager.getDriver().get(ConfigReader.getInstance().getAppUrl());
        LogUtils.info("Navigated to Adactin Hotel application");
    }

    @Given("User is on the Login Page")
    public void userIsOnLoginPage() {
        Assert.assertTrue(loginPage.getCurrentUrl().contains("index.php") ||
                          loginPage.getCurrentUrl().contains("HotelApp"));
        LogUtils.info("User is on Login Page");
    }

    @Given("User is logged into the Adactin Hotel application")
    public void userIsLoggedIn() {
        userNavigatesToApplication();
        userIsOnLoginPage();
        loginPage.enterUsername("Chandu0806");
        loginPage.enterPassword("Fake@123");
        loginPage.clickLogin();
        Assert.assertTrue(searchHotelPage.isOnSearchPage(), "Login was not successful");
        LogUtils.info("User is logged into the application");
    }

    @When("User enters valid username and password")
    public void userEntersValidCredentials() {
        loginPage.enterUsername("Chandu0806");
        loginPage.enterPassword("Fake@123");
    }

    @When("User enters username {string}")
    public void userEntersUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("User enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("User leaves username field empty")
    public void userLeavesUsernameEmpty() {
        loginPage.enterUsername("");
    }

    @When("User leaves password field empty")
    public void userLeavesPasswordEmpty() {
        loginPage.enterPassword("");
    }

    @When("User clicks on Login button")
    public void userClicksLogin() {
        loginPage.clickLogin();
    }

    @Then("User should be navigated to Search Hotel page")
    public void userShouldBeOnSearchHotelPage() {
        Assert.assertTrue(searchHotelPage.isOnSearchPage(), "User is not on Search Hotel page");
    }

    @Then("Welcome message should be displayed with username")
    public void welcomeMessageShouldBeDisplayed() {
        String welcomeMsg = loginPage.getWelcomeMessage();
        Assert.assertTrue(welcomeMsg.contains("Hello"),
                "Welcome message does not contain 'Hello'. Actual: " + welcomeMsg);
    }

    @Then("Error message {string} should be displayed")
    public void errorMessageShouldBeDisplayed(String expectedError) {
        String actualError = loginPage.getAuthErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError),
                "Expected error: " + expectedError + " but got: " + actualError);
    }

    @Then("Validation error should be displayed for username field")
    public void usernameValidationErrorShouldBeDisplayed() {
        String pageSource = DriverManager.getDriver().getPageSource();
        Assert.assertTrue(pageSource.contains("Enter Username") ||
                          pageSource.contains("Please enter"),
                "Username validation error not displayed");
    }

    @Then("Validation error should be displayed for password field")
    public void passwordValidationErrorShouldBeDisplayed() {
        String pageSource = DriverManager.getDriver().getPageSource();
        Assert.assertTrue(pageSource.contains("Enter Password") ||
                          pageSource.contains("Please enter"),
                "Password validation error not displayed");
    }
}
