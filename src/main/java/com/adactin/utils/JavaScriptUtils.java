package com.adactin.utils;

import com.adactin.drivers.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils {

    private static final Logger log = LogManager.getLogger(JavaScriptUtils.class);

    private JavaScriptUtils() {}

    private static JavascriptExecutor getJsExecutor() {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) {
            throw new IllegalStateException("WebDriver instance is null");
        }
        return (JavascriptExecutor) driver;
    }

    public static void executeScript(String script, Object... args) {
        getJsExecutor().executeScript(script, args);
    }

    public static void clickElement(WebElement element) {
        try {
            executeScript("arguments[0].click();", element);
            log.debug("Clicked element using JavaScript");
        } catch (Exception e) {
            log.error("Failed to click element using JavaScript: {}", e.getMessage());
            throw e;
        }
    }

    public static void sendKeys(WebElement element, String value) {
        try {
            executeScript("arguments[0].value='" + value + "';", element);
            log.debug("Set value using JavaScript");
        } catch (Exception e) {
            log.error("Failed to set value using JavaScript: {}", e.getMessage());
            throw e;
        }
    }

    public static void scrollIntoView(WebElement element) {
        try {
            executeScript("arguments[0].scrollIntoView(true);", element);
            log.debug("Scrolled to element");
        } catch (Exception e) {
            log.error("Failed to scroll to element: {}", e.getMessage());
        }
    }

    public static void scrollToBottom() {
        try {
            executeScript("window.scrollTo(0, document.body.scrollHeight)");
            log.debug("Scrolled to bottom of page");
        } catch (Exception e) {
            log.error("Failed to scroll to bottom: {}", e.getMessage());
        }
    }

    public static void scrollToTop() {
        try {
            executeScript("window.scrollTo(0, 0)");
            log.debug("Scrolled to top of page");
        } catch (Exception e) {
            log.error("Failed to scroll to top: {}", e.getMessage());
        }
    }

    public static void highlightElement(WebElement element) {
        try {
            executeScript("arguments[0].style.border='3px solid red'", element);
            log.debug("Highlighted element");
        } catch (Exception e) {
            log.error("Failed to highlight element: {}", e.getMessage());
        }
    }

    public static void unhighlightElement(WebElement element) {
        try {
            executeScript("arguments[0].style.border=''", element);
        } catch (Exception e) {
            log.error("Failed to unhighlight element: {}", e.getMessage());
        }
    }

    public static String getPageTitle() {
        return (String) executeScriptWithReturn("return document.title;");
    }

    public static String getPageUrl() {
        return (String) executeScriptWithReturn("return document.URL;");
    }

    public static Object executeScriptWithReturn(String script, Object... args) {
        try {
            return getJsExecutor().executeScript(script, args);
        } catch (Exception e) {
            log.error("Failed to execute script with return: {}", e.getMessage());
            return null;
        }
    }

    public static void refreshPage() {
        executeScript("location.reload(true)");
        log.debug("Page refreshed using JavaScript");
    }

    public static boolean waitForPageLoadJs() {
        return "complete".equals(getJsExecutor().executeScript("return document.readyState"));
    }
}
