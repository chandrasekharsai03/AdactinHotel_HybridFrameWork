package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.LogUtils;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ItineraryPage {

    private final WebDriver driver;

    @FindBy(id = "order_id_text")
    private WebElement searchOrderInput;

    @FindBy(id = "search_hotel_id")
    private WebElement searchButton;

    @FindBy(xpath = "//input[contains(@id,'btn_id_')]")
    private List<WebElement> cancelButtons;

    @FindBy(id = "search_result_error")
    private WebElement searchError;

    @FindBy(xpath = "//input[@name='ids[]']")
    private List<WebElement> bookingCheckboxes;

    @FindBy(xpath = "//input[@value='Cancel Selected']")
    private WebElement cancelSelectedButton;

    @FindBy(className = "login_title")
    private WebElement pageHeader;

    public ItineraryPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void searchOrderById(String orderId) {
        WaitUtils.waitAndSendKeys(searchOrderInput, orderId);
        WaitUtils.waitAndClick(searchButton);
    }

    public boolean isBookingDisplayed(String orderId) {
        try {
            return driver.getPageSource().contains(orderId);
        } catch (Exception e) {
            return false;
        }
    }

    public void cancelBooking(String orderId) {
        try {
            String checkboxXpath = "//input[@value='" + orderId + "']/preceding-sibling::input[@name='ids[]']";
            WebElement checkbox = driver.findElement(org.openqa.selenium.By.xpath(checkboxXpath));
            WaitUtils.waitAndClick(checkbox);
            WaitUtils.waitAndClick(cancelSelectedButton);
            org.openqa.selenium.Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (Exception e) {
            // Fallback: try direct cancel by button
            for (WebElement cancelBtn : cancelButtons) {
                WaitUtils.waitAndClick(cancelBtn);
                try {
                    org.openqa.selenium.Alert alert = driver.switchTo().alert();
                    alert.accept();
                } catch (Exception ex) {
                    // No alert
                }
            }
        }
    }

    public void cancelSelectedBookings() {
        for (WebElement checkbox : bookingCheckboxes) {
            if (!checkbox.isSelected()) {
                WaitUtils.waitAndClick(checkbox);
            }
        }
        WaitUtils.waitAndClick(cancelSelectedButton);

        try {
            org.openqa.selenium.Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (Exception e) {
            // No alert present
        }
    }

    public String getSearchError() {
        WaitUtils.waitForElementVisible(searchError);
        return searchError.getText();
    }

    public boolean isSearchErrorDisplayed() {
        try {
            return searchError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCancellationConfirmed(String orderId) {
        try {
            return !driver.getPageSource().contains(orderId) ||
                   driver.getPageSource().contains("The booking has been cancelled");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnItineraryPage() {
        try {
            return pageHeader.isDisplayed() && searchOrderInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
