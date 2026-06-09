package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {

    private final WebDriver driver;

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "re_password")
    private WebElement confirmPasswordInput;

    @FindBy(id = "full_name")
    private WebElement fullNameInput;

    @FindBy(id = "email_add")
    private WebElement emailInput;

    @FindBy(id = "tnc_box")
    private WebElement termsCheckbox;

    @FindBy(id = "Submit")
    private WebElement registerButton;

    @FindBy(id = "Reset")
    private WebElement resetButton;

    @FindBy(id = "username")
    private WebElement usernameError;

    @FindBy(id = "password")
    private WebElement passwordError;

    @FindBy(id = "re_password")
    private WebElement confirmPasswordError;

    @FindBy(id = "full_name")
    private WebElement fullNameError;

    @FindBy(id = "email_add")
    private WebElement emailError;

    @FindBy(xpath = "//label[contains(text(),'Already registered')]")
    private WebElement alreadyRegisteredMessage;

    @FindBy(xpath = "//label[@id='tnc_box-error']")
    private WebElement termsError;

    public RegistrationPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        WaitUtils.waitAndSendKeys(usernameInput, username);
    }

    public void enterPassword(String password) {
        WaitUtils.waitAndSendKeys(passwordInput, password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        WaitUtils.waitAndSendKeys(confirmPasswordInput, confirmPassword);
    }

    public void enterFullName(String fullName) {
        WaitUtils.waitAndSendKeys(fullNameInput, fullName);
    }

    public void enterEmail(String email) {
        WaitUtils.waitAndSendKeys(emailInput, email);
    }

    public void checkTerms() {
        if (!termsCheckbox.isSelected()) {
            WaitUtils.waitAndClick(termsCheckbox);
        }
    }

    public void clickRegister() {
        WaitUtils.waitAndClick(registerButton);
    }

    public void clickReset() {
        WaitUtils.waitAndClick(resetButton);
    }

    public void register(String username, String password, String confirmPassword,
                         String fullName, String email) {
        enterUsername(username);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        enterFullName(fullName);
        enterEmail(email);
        checkTerms();
        clickRegister();
    }

    public boolean isErrorDisplayed(WebElement errorElement) {
        try {
            return errorElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPasswordLengthErrorDisplayed() {
        try {
            return driver.getPageSource().contains("Password length should be between 8 and 16");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmailErrorDisplayed() {
        try {
            return driver.getPageSource().contains("Email Address is Invalid") ||
                   emailError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
