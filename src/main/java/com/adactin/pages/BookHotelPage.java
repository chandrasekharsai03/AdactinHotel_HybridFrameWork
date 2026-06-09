package com.adactin.pages;

import com.adactin.drivers.DriverManager;
import com.adactin.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BookHotelPage {

    private final WebDriver driver;

    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "address")
    private WebElement billingAddressInput;

    @FindBy(id = "cc_num")
    private WebElement creditCardNumberInput;

    @FindBy(id = "cc_type")
    private WebElement creditCardTypeDropdown;

    @FindBy(id = "cc_exp_month")
    private WebElement expiryMonthDropdown;

    @FindBy(id = "cc_exp_year")
    private WebElement expiryYearDropdown;

    @FindBy(id = "cc_cvv")
    private WebElement cvvInput;

    @FindBy(id = "book_now")
    private WebElement bookNowButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "first_name_span")
    private WebElement firstNameError;

    @FindBy(id = "last_name_span")
    private WebElement lastNameError;

    @FindBy(id = "address_span")
    private WebElement addressError;

    @FindBy(id = "cc_num_span")
    private WebElement creditCardError;

    @FindBy(id = "cc_type_span")
    private WebElement cardTypeError;

    @FindBy(id = "cc_expiry_span")
    private WebElement expiryError;

    @FindBy(id = "cc_cvv_span")
    private WebElement cvvError;

    @FindBy(className = "login_title")
    private WebElement pageHeader;

    public BookHotelPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        WaitUtils.waitAndSendKeys(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        WaitUtils.waitAndSendKeys(lastNameInput, lastName);
    }

    public void enterBillingAddress(String address) {
        WaitUtils.waitAndSendKeys(billingAddressInput, address);
    }

    public void enterCreditCardNumber(String cardNumber) {
        WaitUtils.waitAndSendKeys(creditCardNumberInput, cardNumber);
    }

    public void selectCreditCardType(String cardType) {
        WaitUtils.waitForElementVisible(creditCardTypeDropdown);
        new Select(creditCardTypeDropdown).selectByVisibleText(cardType);
    }

    public void selectExpiryMonth(String month) {
        WaitUtils.waitForElementVisible(expiryMonthDropdown);
        new Select(expiryMonthDropdown).selectByVisibleText(month);
    }

    public void selectExpiryYear(String year) {
        WaitUtils.waitForElementVisible(expiryYearDropdown);
        new Select(expiryYearDropdown).selectByVisibleText(year);
    }

    public void enterCVV(String cvv) {
        WaitUtils.waitAndSendKeys(cvvInput, cvv);
    }

    public void clickBookNow() {
        WaitUtils.waitAndClick(bookNowButton);
    }

    public void clickCancel() {
        WaitUtils.waitAndClick(cancelButton);
    }

    public void bookHotel(String firstName, String lastName, String address,
                          String cardNumber, String cardType, String expMonth,
                          String expYear, String cvv) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterBillingAddress(address);
        enterCreditCardNumber(cardNumber);
        selectCreditCardType(cardType);
        selectExpiryMonth(expMonth);
        selectExpiryYear(expYear);
        enterCVV(cvv);
        clickBookNow();
    }

    public boolean isFirstNameErrorDisplayed() {
        try {
            return firstNameError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLastNameErrorDisplayed() {
        try {
            return lastNameError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddressErrorDisplayed() {
        try {
            return addressError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCreditCardErrorDisplayed() {
        try {
            return creditCardError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCardTypeErrorDisplayed() {
        try {
            return cardTypeError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isExpiryErrorDisplayed() {
        try {
            return expiryError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCvvErrorDisplayed() {
        try {
            return cvvError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstNameError() {
        return firstNameError.getText();
    }

    public String getLastNameError() {
        return lastNameError.getText();
    }

    public String getAddressError() {
        return addressError.getText();
    }

    public String getCreditCardError() {
        return creditCardError.getText();
    }

    public boolean isOnBookHotelPage() {
        try {
            return pageHeader.isDisplayed() && bookNowButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
