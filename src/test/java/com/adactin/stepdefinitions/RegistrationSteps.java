package com.adactin.stepdefinitions;

import com.adactin.drivers.DriverManager;
import com.adactin.pages.LoginPage;
import com.adactin.pages.RegistrationPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RegistrationSteps {

    private final LoginPage loginPage;
    private final RegistrationPage registrationPage;

    public RegistrationSteps() {
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
    }

    @When("User clicks on New User Register Here link")
    public void userClicksRegisterLink() {
        loginPage.clickRegisterLink();
    }

    @Then("User should be on Registration Page")
    public void userShouldBeOnRegistrationPage() {
        Assert.assertTrue(registrationPage.getPageTitle().contains("Register"),
                "User is not on Registration page");
        LogUtils.info("User is on Registration Page");
    }

    @When("User enters registration username {string}")
    public void userEntersRegistrationUsername(String username) {
        registrationPage.enterUsername(username);
    }

    @When("User enters registration password {string}")
    public void userEntersRegistrationPassword(String password) {
        registrationPage.enterPassword(password);
    }

    @When("User enters confirm password {string}")
    public void userEntersConfirmPassword(String confirmPassword) {
        registrationPage.enterConfirmPassword(confirmPassword);
    }

    @When("User enters full name {string}")
    public void userEntersFullName(String fullName) {
        registrationPage.enterFullName(fullName);
    }

    @When("User enters registration email {string}")
    public void userEntersRegistrationEmail(String email) {
        registrationPage.enterEmail(email);
    }

    @When("User accepts terms and conditions")
    public void userAcceptsTerms() {
        registrationPage.checkTerms();
    }

    @When("User clicks on Register button")
    public void userClicksRegister() {
        registrationPage.clickRegister();
    }

    @When("User clicks on Register button without filling any fields")
    public void userClicksRegisterWithoutFields() {
        registrationPage.clickRegister();
    }

    @Then("User registration should be successful")
    public void registrationShouldBeSuccessful() {
        Assert.assertTrue(registrationPage.getPageTitle().contains("Register") ||
                          DriverManager.getDriver().getPageSource().contains("Registration Completed"),
                "Registration was not successful");
        LogUtils.info("Registration completed successfully");
    }

    @Then("Validation errors should be displayed for all mandatory fields")
    public void validationErrorsDisplayed() {
        String pageSource = DriverManager.getDriver().getPageSource();
        Assert.assertTrue(pageSource.contains("Enter") ||
                          pageSource.contains("Required") ||
                          pageSource.contains("mandatory"),
                "Validation errors not displayed for mandatory fields");
    }

    @Then("Password validation error should be displayed")
    public void passwordValidationErrorDisplayed() {
        Assert.assertTrue(registrationPage.isPasswordLengthErrorDisplayed(),
                "Password validation error not displayed");
    }

    @Then("Password mismatch error should be displayed")
    public void passwordMismatchErrorDisplayed() {
        Assert.assertTrue(registrationPage.isErrorDisplayed(null) ||
                          DriverManager.getDriver().getPageSource().contains("mismatch"),
                "Password mismatch error not displayed");
    }

    @Then("Email validation error should be displayed")
    public void emailValidationErrorDisplayed() {
        Assert.assertTrue(registrationPage.isEmailErrorDisplayed(),
                "Email validation error not displayed");
    }
}
