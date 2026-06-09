package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookingConfirmationPage {

    private final WebDriver driver;

    @FindBy(id = "order_no")
    private WebElement orderNumberInput;

    @FindBy(xpath = "//input[@name='order_no']")
    private WebElement orderNumberField;

    @FindBy(linkText = "Booked Itinerary")
    private WebElement bookedItineraryLink;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    @FindBy(xpath = "//td[contains(text(),'Booking Confirmation')]")
    private WebElement confirmationHeader;

    @FindBy(className = "login_title")
    private WebElement pageHeader;

    public BookingConfirmationPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public String getOrderNumber() {
        WaitUtils.waitForElementVisible(orderNumberInput);
        return orderNumberInput.getAttribute("value");
    }

    public String getOrderNumberFromField() {
        WaitUtils.waitForElementVisible(orderNumberField);
        return orderNumberField.getAttribute("value");
    }

    public boolean isOrderNumberGenerated() {
        try {
            String orderNo = getOrderNumber();
            return orderNo != null && !orderNo.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickBookedItinerary() {
        WaitUtils.waitAndClick(bookedItineraryLink);
    }

    public void clickLogout() {
        WaitUtils.waitAndClick(logoutLink);
    }

    public boolean isConfirmationDisplayed() {
        try {
            return confirmationHeader.isDisplayed() || pageHeader.isDisplayed();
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
