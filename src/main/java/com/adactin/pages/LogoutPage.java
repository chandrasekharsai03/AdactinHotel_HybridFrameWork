package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {

    private final WebDriver driver;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    @FindBy(xpath = "//strong[contains(text(),'You have successfully logged out')]")
    private WebElement logoutSuccessMessage;

    @FindBy(linkText = "Click here to login again")
    private WebElement loginAgainLink;

    @FindBy(className = "login_title")
    private WebElement pageHeader;

    public LogoutPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void clickLogout() {
        try {
            logoutLink.click();
        } catch (Exception e) {
            // May have already logged out
        }
    }

    public boolean isLogoutSuccessful() {
        try {
            return logoutSuccessMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLogoutMessage() {
        try {
            return logoutSuccessMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void clickLoginAgain() {
        loginAgainLink.click();
    }

    public boolean isLoginAgainLinkDisplayed() {
        try {
            return loginAgainLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSessionExpired() {
        try {
            return driver.getPageSource().contains("Session Expired") ||
                   driver.getPageSource().contains("You have successfully logged out");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginPageRedirected() {
        try {
            return driver.getCurrentUrl().contains("index.php") ||
                   driver.getCurrentUrl().contains("Login");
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
