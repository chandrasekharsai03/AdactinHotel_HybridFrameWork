package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SearchHotelPage {

    private final WebDriver driver;

    @FindBy(id = "location")
    private WebElement locationDropdown;

    @FindBy(id = "hotels")
    private WebElement hotelDropdown;

    @FindBy(id = "room_type")
    private WebElement roomTypeDropdown;

    @FindBy(id = "room_nos")
    private WebElement roomNosDropdown;

    @FindBy(id = "datepick_in")
    private WebElement checkInDate;

    @FindBy(id = "datepick_out")
    private WebElement checkOutDate;

    @FindBy(id = "adult_room")
    private WebElement adultPerRoomDropdown;

    @FindBy(id = "child_room")
    private WebElement childPerRoomDropdown;

    @FindBy(id = "Submit")
    private WebElement searchButton;

    @FindBy(id = "Reset")
    private WebElement resetButton;

    @FindBy(id = "location_span")
    private WebElement locationError;

    @FindBy(id = "checkin_span")
    private WebElement checkInError;

    @FindBy(id = "checkout_span")
    private WebElement checkOutError;

    @FindBy(xpath = "//span[contains(text(),'Check-In Date shall be before')]")
    private WebElement dateValidationError;

    @FindBy(className = "login_title")
    private WebElement pageHeader;

    public SearchHotelPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void selectLocation(String location) {
        WaitUtils.waitForElementVisible(locationDropdown);
        new Select(locationDropdown).selectByVisibleText(location);
    }

    public void selectHotel(String hotel) {
        WaitUtils.waitForElementVisible(hotelDropdown);
        new Select(hotelDropdown).selectByVisibleText(hotel);
    }

    public void selectRoomType(String roomType) {
        WaitUtils.waitForElementVisible(roomTypeDropdown);
        new Select(roomTypeDropdown).selectByVisibleText(roomType);
    }

    public void selectNumberOfRooms(String rooms) {
        WaitUtils.waitForElementVisible(roomNosDropdown);
        new Select(roomNosDropdown).selectByVisibleText(rooms);
    }

    public void enterCheckInDate(String date) {
        WaitUtils.waitAndSendKeys(checkInDate, date);
    }

    public void enterCheckOutDate(String date) {
        WaitUtils.waitAndSendKeys(checkOutDate, date);
    }

    public void selectAdultsPerRoom(String adults) {
        WaitUtils.waitForElementVisible(adultPerRoomDropdown);
        new Select(adultPerRoomDropdown).selectByVisibleText(adults);
    }

    public void selectChildrenPerRoom(String children) {
        WaitUtils.waitForElementVisible(childPerRoomDropdown);
        new Select(childPerRoomDropdown).selectByVisibleText(children);
    }

    public void clickSearch() {
        WaitUtils.waitAndClick(searchButton);
    }

    public void clickReset() {
        WaitUtils.waitAndClick(resetButton);
    }

    public void searchHotel(String location, String hotel, String roomType, String rooms,
                            String checkIn, String checkOut, String adults, String children) {
        selectLocation(location);
        selectHotel(hotel);
        selectRoomType(roomType);
        selectNumberOfRooms(rooms);
        enterCheckInDate(checkIn);
        enterCheckOutDate(checkOut);
        selectAdultsPerRoom(adults);
        selectChildrenPerRoom(children);
        clickSearch();
    }

    public String getLocationError() {
        WaitUtils.waitForElementVisible(locationError);
        return locationError.getText();
    }

    public String getCheckInError() {
        WaitUtils.waitForElementVisible(checkInError);
        return checkInError.getText();
    }

    public String getCheckOutError() {
        WaitUtils.waitForElementVisible(checkOutError);
        return checkOutError.getText();
    }

    public String getDateValidationError() {
        WaitUtils.waitForElementVisible(dateValidationError);
        return dateValidationError.getText();
    }

    public boolean isLocationErrorDisplayed() {
        try {
            return locationError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnSearchPage() {
        try {
            return pageHeader.isDisplayed() && searchButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
