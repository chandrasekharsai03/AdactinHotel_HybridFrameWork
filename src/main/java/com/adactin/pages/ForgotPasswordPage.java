package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordPage {

    private final WebDriver driver;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "Submit")
    private WebElement submitButton;

    @FindBy(id = "Reset")
    private WebElement resetButton;

    @FindBy(xpath = "//label[contains(text(),'Reset link sent')]")
    private WebElement successMessage;

    @FindBy(xpath = "//label[contains(text(),'Email not found')]")
    private WebElement emailNotFoundError;

    @FindBy(id = "email")
    private WebElement emailFieldError;

    public ForgotPasswordPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        WaitUtils.waitAndSendKeys(emailInput, email);
    }

    public void clickSubmit() {
        WaitUtils.waitAndClick(submitButton);
    }

    public void clickReset() {
        WaitUtils.waitAndClick(resetButton);
    }

    public void requestPasswordReset(String email) {
        enterEmail(email);
        clickSubmit();
    }

    public String getSuccessMessage() {
        WaitUtils.waitForElementVisible(successMessage);
        return successMessage.getText();
    }

    public String getErrorMessage() {
        WaitUtils.waitForElementVisible(emailNotFoundError);
        return emailNotFoundError.getText();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return emailNotFoundError.isDisplayed() || emailFieldError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmailFieldErrorDisplayed() {
        try {
            return emailInput.getAttribute("validationMessage") != null ||
                   driver.getPageSource().contains("This field is required");
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
