package com.adactin.keywords;

import com.adactin.drivers.DriverFactory;
import com.adactin.drivers.DriverManager;
import com.adactin.enums.LocatorType;
import com.adactin.utils.ScreenshotUtils;
import com.adactin.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class ActionEngine {

    private static final Logger log = LogManager.getLogger(ActionEngine.class);

    private ActionEngine() {}

    public static WebElement getElement(String locator) {
        String[] parts = parseLocator(locator);
        LocatorType type = LocatorType.valueOf(parts[0].toUpperCase());
        String value = parts[1];

        return switch (type) {
            case ID -> DriverManager.getDriver().findElement(By.id(value));
            case NAME -> DriverManager.getDriver().findElement(By.name(value));
            case XPATH -> DriverManager.getDriver().findElement(By.xpath(value));
            case CSS_SELECTOR -> DriverManager.getDriver().findElement(By.cssSelector(value));
            case CLASS_NAME -> DriverManager.getDriver().findElement(By.className(value));
            case TAG_NAME -> DriverManager.getDriver().findElement(By.tagName(value));
            case LINK_TEXT -> DriverManager.getDriver().findElement(By.linkText(value));
            case PARTIAL_LINK_TEXT -> DriverManager.getDriver().findElement(By.partialLinkText(value));
        };
    }

    public static void openBrowser(String browser) {
        DriverFactory.createDriver();
        log.info("Browser opened: {}", browser);
    }

    public static void navigate(String url) {
        DriverManager.getDriver().get(url);
        WaitUtils.waitForPageLoad();
        log.info("Navigated to URL: {}", url);
    }

    public static void enterText(String locator, String text) {
        try {
            WebElement element = getElement(locator);
            WaitUtils.waitForElementVisible(element);
            element.clear();
            element.sendKeys(text);
            log.info("Entered text '{}' into element: {}", text, locator);
        } catch (Exception e) {
            log.error("Failed to enter text: {}", e.getMessage());
            throw e;
        }
    }

    public static void click(String locator) {
        try {
            WebElement element = getElement(locator);
            WaitUtils.waitAndClick(element);
            log.info("Clicked on element: {}", locator);
        } catch (Exception e) {
            log.error("Failed to click element: {}", e.getMessage());
            throw e;
        }
    }

    public static void selectDropdownByVisibleText(String locator, String text) {
        try {
            WebElement element = getElement(locator);
            Select select = new Select(element);
            select.selectByVisibleText(text);
            log.info("Selected '{}' from dropdown: {}", text, locator);
        } catch (Exception e) {
            log.error("Failed to select dropdown value: {}", e.getMessage());
            throw e;
        }
    }

    public static void selectDropdownByValue(String locator, String value) {
        try {
            WebElement element = getElement(locator);
            Select select = new Select(element);
            select.selectByValue(value);
            log.info("Selected value '{}' from dropdown: {}", value, locator);
        } catch (Exception e) {
            log.error("Failed to select dropdown value: {}", e.getMessage());
            throw e;
        }
    }

    public static void selectDropdownByIndex(String locator, int index) {
        try {
            WebElement element = getElement(locator);
            Select select = new Select(element);
            select.selectByIndex(index);
            log.info("Selected index '{}' from dropdown: {}", index, locator);
        } catch (Exception e) {
            log.error("Failed to select dropdown by index: {}", e.getMessage());
            throw e;
        }
    }

    public static void wait(String duration) {
        try {
            long millis = Long.parseLong(duration);
            Thread.sleep(millis);
            log.info("Waited for {} ms", millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Wait interrupted: {}", e.getMessage());
        }
    }

    public static boolean verifyText(String locator, String expectedText) {
        try {
            WebElement element = getElement(locator);
            WaitUtils.waitForElementVisible(element);
            String actualText = element.getText();
            boolean matches = actualText.contains(expectedText);
            log.info("Text verification - Expected: '{}', Actual: '{}', Result: {}", expectedText, actualText, matches);
            return matches;
        } catch (Exception e) {
            log.error("Text verification failed: {}", e.getMessage());
            return false;
        }
    }

    public static boolean verifyElement(String locator) {
        try {
            WebElement element = getElement(locator);
            boolean displayed = element.isDisplayed();
            log.info("Element verification - Locator: '{}', Displayed: {}", locator, displayed);
            return displayed;
        } catch (Exception e) {
            log.warn("Element not found: {}", locator);
            return false;
        }
    }

    public static void captureScreenshot(String fileName) {
        ScreenshotUtils.captureScreenshot(fileName);
        log.info("Screenshot captured: {}", fileName);
    }

    public static void closeBrowser() {
        DriverManager.quitDriver();
        log.info("Browser closed");
    }

    public static boolean isAlertPresent() {
        try {
            DriverManager.getDriver().switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public static void acceptAlert() {
        try {
            DriverManager.getDriver().switchTo().alert().accept();
            log.info("Alert accepted");
        } catch (NoAlertPresentException e) {
            log.warn("No alert present to accept");
        }
    }

    public static void dismissAlert() {
        try {
            DriverManager.getDriver().switchTo().alert().dismiss();
            log.info("Alert dismissed");
        } catch (NoAlertPresentException e) {
            log.warn("No alert present to dismiss");
        }
    }

    public static String getAlertText() {
        try {
            return DriverManager.getDriver().switchTo().alert().getText();
        } catch (NoAlertPresentException e) {
            log.warn("No alert present");
            return null;
        }
    }

    private static String[] parseLocator(String locator) {
        if (locator == null || locator.isEmpty()) {
            throw new IllegalArgumentException("Locator cannot be null or empty");
        }

        int colonIndex = locator.indexOf("=");
        if (colonIndex == -1) {
            throw new IllegalArgumentException("Invalid locator format. Use type=value (e.g., id=username)");
        }

        String type = locator.substring(0, colonIndex).toUpperCase();
        String value = locator.substring(colonIndex + 1);

        // Map shorthand types to enum names
        switch (type) {
            case "CSS":
                type = "CSS_SELECTOR";
                break;
            case "CLASS":
                type = "CLASS_NAME";
                break;
            case "TAG":
                type = "TAG_NAME";
                break;
            case "LINK":
                type = "LINK_TEXT";
                break;
            case "PLINK":
            case "PARTIALLINK":
                type = "PARTIAL_LINK_TEXT";
                break;
        }

        return new String[]{type, value};
    }
}
