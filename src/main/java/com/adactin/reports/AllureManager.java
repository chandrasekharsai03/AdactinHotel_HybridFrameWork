package com.adactin.reports;

import com.adactin.utils.ScreenshotUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.model.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

public class AllureManager {

    private static final Logger log = LogManager.getLogger(AllureManager.class);

    private AllureManager() {}

    @Attachment(value = "{name}", type = "text/plain")
    public static String saveTextLog(String name, String message) {
        return message;
    }

    @Attachment(value = "Page screenshot", type = "image/png")
    public static byte[] saveScreenshot(WebDriver driver) {
        return ScreenshotUtils.getScreenshotAsBytes();
    }

    public static void attachScreenshot(String name) {
        try {
            byte[] screenshot = ScreenshotUtils.getScreenshotAsBytes();
            if (screenshot.length > 0) {
                Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
            }
        } catch (Exception e) {
            log.error("Failed to attach screenshot to Allure: {}", e.getMessage());
        }
    }

    public static void addAttachment(String name, String content) {
        Allure.addAttachment(name, content);
    }

    public static void logStep(String step) {
        Allure.step(step);
    }

    public static void logStep(String step, Status status) {
        Allure.step(step, status);
    }

    public static void addEnvironmentInfo() {
        Allure.label("framework", "Hybrid Automation Framework");
        Allure.label("language", "Java 17");
        Allure.label("tool", "Selenium WebDriver");
        Allure.label("build", "Maven");
        Allure.label("CI/CD", "Jenkins / GitHub Actions");
    }

    public static void addTestDetails(String browser, String url, String environment) {
        Allure.parameter("Browser", browser);
        Allure.parameter("URL", url);
        Allure.parameter("Environment", environment);
    }
}
