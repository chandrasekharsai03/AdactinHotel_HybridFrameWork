package com.adactin.stepdefinitions;

import com.adactin.pages.ForgotPasswordPage;
import com.adactin.pages.LoginPage;
import com.adactin.utils.LogUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ForgotPasswordSteps {

    private final LoginPage loginPage;
    private final ForgotPasswordPage forgotPasswordPage;

    public ForgotPasswordSteps() {
        loginPage = new LoginPage();
        forgotPasswordPage = new ForgotPasswordPage();
    }

    @When("User clicks on Forgot Password link")
    public void userClicksForgotPassword() {
        loginPage.clickForgotPasswordLink();
    }

    @When("User is on Forgot Password page")
    public void userIsOnForgotPasswordPage() {
        Assert.assertTrue(forgotPasswordPage.getPageTitle().contains("Forgot"),
                "User is not on Forgot Password page");
        LogUtils.info("User is on Forgot Password page");
    }

    @When("User enters email {string}")
    public void userEntersEmail(String email) {
        forgotPasswordPage.enterEmail(email);
    }

    @When("User clicks on Submit button")
    public void userClicksSubmit() {
        forgotPasswordPage.clickSubmit();
    }

    @When("User leaves email field empty")
    public void userLeavesEmailEmpty() {
        forgotPasswordPage.enterEmail("");
    }

    @Then("Password reset confirmation message should be displayed")
    public void resetConfirmationDisplayed() {
        Assert.assertTrue(forgotPasswordPage.isSuccessMessageDisplayed(),
                "Reset confirmation message not displayed");
    }

    @Then("Email not found error should be displayed")
    public void emailNotFoundErrorDisplayed() {
        Assert.assertTrue(forgotPasswordPage.isErrorDisplayed(),
                "Email not found error not displayed");
    }

    @Then("Email field validation error should be displayed")
    public void emailFieldValidationDisplayed() {
        Assert.assertTrue(forgotPasswordPage.isEmailFieldErrorDisplayed(),
                "Email field validation error not displayed");
    }
}
