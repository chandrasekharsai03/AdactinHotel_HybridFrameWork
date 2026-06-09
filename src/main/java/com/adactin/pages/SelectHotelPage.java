package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotelPage {

    private final WebDriver driver;

    @FindBy(id = "radiobutton_0")
    private WebElement hotelRadioButton;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "radiobutton_span")
    private WebElement radioButtonError;

    @FindBy(className = "login_title")
    private WebElement pageHeader;

    @FindBy(xpath = "//td[@class='login_title']//following::td[contains(text(),'Booked')]")
    private WebElement bookedText;

    public SelectHotelPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void selectHotel() {
        WaitUtils.waitAndClick(hotelRadioButton);
    }

    public void clickContinue() {
        WaitUtils.waitAndClick(continueButton);
    }

    public void clickCancel() {
        WaitUtils.waitAndClick(cancelButton);
    }

    public void selectAndContinue() {
        selectHotel();
        clickContinue();
    }

    public boolean isHotelSelected() {
        try {
            return hotelRadioButton.isSelected();
        } catch (Exception e) {
            return false;
        }
    }

    public String getRadioButtonError() {
        WaitUtils.waitForElementVisible(radioButtonError);
        return radioButtonError.getText();
    }

    public boolean isRadioButtonErrorDisplayed() {
        try {
            return radioButtonError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnSelectHotelPage() {
        try {
            return pageHeader.isDisplayed() && continueButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
