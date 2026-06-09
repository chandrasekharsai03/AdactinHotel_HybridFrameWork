package com.adactin.utils;

import com.adactin.config.ConfigReader;
import com.adactin.drivers.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    private WaitUtils() {}

    private static WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    public static WebDriverWait getExplicitWait() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(config.getExplicitWait()));
    }

    public static WebDriverWait getExplicitWait(long timeoutInSeconds) {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutInSeconds));
    }

    public static WebElement waitForElementVisible(WebElement element) {
        return getExplicitWait().until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForElementVisible(WebElement element, long timeoutInSeconds) {
        return getExplicitWait(timeoutInSeconds).until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForElementClickable(WebElement element) {
        return getExplicitWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    public static WebElement waitForElementClickable(WebElement element, long timeoutInSeconds) {
        return getExplicitWait(timeoutInSeconds).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static WebElement waitForElementPresence(By locator) {
        return getExplicitWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static boolean waitForTextToBePresent(WebElement element, String text) {
        return getExplicitWait().until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public static boolean waitForElementInvisible(WebElement element) {
        return getExplicitWait().until(ExpectedConditions.invisibilityOf(element));
    }

    public static boolean waitForElementInvisible(By locator) {
        return getExplicitWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static void waitForPageLoad() {
        getExplicitWait().until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    public static boolean waitForUrlContains(String urlFraction) {
        return getExplicitWait().until(ExpectedConditions.urlContains(urlFraction));
    }

    public static WebElement waitWithFluentWait(By locator, long timeoutSeconds, long pollingMillis) {
        Wait<WebDriver> wait = new FluentWait<>(getDriver())
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(driver -> driver.findElement(locator));
    }

    public static void waitFor(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Thread interrupted during wait: {}", e.getMessage());
        }
    }

    public static void waitForAjaxComplete() {
        getExplicitWait().until(driver -> {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            return (Boolean) js.executeScript("return jQuery.active == 0");
        });
    }

    public static void waitAndClick(WebElement element) {
        try {
            waitForElementClickable(element).click();
        } catch (ElementClickInterceptedException e) {
            JavaScriptUtils.clickElement(element);
            log.warn("Element click intercepted, used JS click as fallback");
        }
    }

    public static void waitAndSendKeys(WebElement element, String text) {
        WebElement el = waitForElementVisible(element);
        el.clear();
        el.sendKeys(text);
    }
}
