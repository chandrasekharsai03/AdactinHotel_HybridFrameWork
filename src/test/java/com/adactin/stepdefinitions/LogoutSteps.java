package com.adactin.stepdefinitions;

import com.adactin.config.ConfigReader;
import com.adactin.drivers.DriverManager;
import com.adactin.pages.LoginPage;
import com.adactin.pages.LogoutPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LogoutSteps {

    private final LogoutPage logoutPage;
    private final LoginPage loginPage;

    public LogoutSteps() {
        logoutPage = new LogoutPage();
        loginPage = new LoginPage();
    }

    @Given("User has logged out of the application")
    public void userHasLoggedOut() {
        logoutPage.clickLogout();
        Assert.assertTrue(logoutPage.isLogoutSuccessful() ||
                          logoutPage.isLoginAgainLinkDisplayed(),
                "User was not logged out successfully");
        LogUtils.info("User has logged out");
    }

    @When("User clicks on Logout link")
    public void userClicksLogout() {
        logoutPage.clickLogout();
    }

    @Then("Logout success message should be displayed")
    public void logoutSuccessMessageDisplayed() {
        Assert.assertTrue(logoutPage.isLogoutSuccessful(),
                "Logout success message not displayed");
        LogUtils.info("Logout success message displayed");
    }

    @And("User should be able to see {string} link")
    public void loginAgainLinkDisplayed(String linkText) {
        Assert.assertTrue(logoutPage.isLoginAgainLinkDisplayed(),
                "Login again link not displayed");
    }

    @And("User tries to navigate back to Search Hotel page")
    public void userTriesToNavigateBack() {
        try {
            DriverManager.getDriver().navigate().back();
        } catch (Exception e) {
            LogUtils.warn("Could not navigate back: {}", e.getMessage());
        }
    }

    @Then("User should be redirected to Login page")
    public void userRedirectedToLogin() {
        Assert.assertTrue(logoutPage.isLoginPageRedirected(),
                "User was not redirected to Login page");
        LogUtils.info("User redirected to Login page");
    }

    @And("Session expired message should be displayed")
    public void sessionExpiredMessageDisplayed() {
        Assert.assertTrue(logoutPage.isSessionExpired(),
                "Session expired message not displayed");
    }

    @When("User clicks on {string} link")
    public void userClicksLoginAgainLink(String linkText) {
        logoutPage.clickLoginAgain();
    }

    @Then("User should be navigated to Login page")
    public void userNavigatedToLoginPage() {
        Assert.assertTrue(loginPage.getCurrentUrl().contains("index.php") ||
                          loginPage.getCurrentUrl().contains("HotelApp"),
                "User is not on Login page");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button not displayed on Login page");
    }
}
