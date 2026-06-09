package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private final WebDriver driver;

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login")
    private WebElement loginButton;

    @FindBy(linkText = "New User Register Here")
    private WebElement registerLink;

    @FindBy(linkText = "Forgot Password?")
    private WebElement forgotPasswordLink;

    @FindBy(id = "username_show")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//div[@class='auth_error']")
    private WebElement authError;

    @FindBy(id = "username")
    private WebElement usernameError;

    @FindBy(id = "password")
    private WebElement passwordError;

    public LoginPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        WaitUtils.waitAndSendKeys(usernameInput, username);
    }

    public void enterPassword(String password) {
        WaitUtils.waitAndSendKeys(passwordInput, password);
    }

    public void clickLogin() {
        WaitUtils.waitAndClick(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public void clickRegisterLink() {
        WaitUtils.waitAndClick(registerLink);
    }

    public void clickForgotPasswordLink() {
        WaitUtils.waitAndClick(forgotPasswordLink);
    }

    public String getWelcomeMessage() {
        WaitUtils.waitForElementVisible(welcomeMessage);
        return welcomeMessage.getAttribute("value");
    }

    public String getAuthErrorMessage() {
        WaitUtils.waitForElementVisible(authError);
        return authError.getText();
    }

    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    public boolean isWelcomeMessageDisplayed() {
        try {
            return welcomeMessage.isDisplayed();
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
