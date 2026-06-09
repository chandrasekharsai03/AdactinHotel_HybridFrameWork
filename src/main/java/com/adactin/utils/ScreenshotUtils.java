package com.adactin.utils;

import com.adactin.constants.Constants;
import com.adactin.drivers.DriverManager;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);

    private ScreenshotUtils() {}

    public static String captureScreenshot() {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) return null;

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String screenshotName = "screenshot_" + timestamp + ".png";
        String screenshotPath = Constants.SCREENSHOT_DIR + "/" + screenshotName;

        try {
            Path dirPath = Paths.get(Constants.SCREENSHOT_DIR);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }

            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(screenshotPath);
            FileUtils.copyFile(source, destination);

            log.info("Screenshot captured: {}", screenshotPath);
            return screenshotPath;
        } catch (IOException e) {
            log.error("Failed to capture screenshot: {}", e.getMessage());
            return null;
        }
    }

    public static String captureScreenshot(String screenshotName) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) return null;

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = screenshotName + "_" + timestamp + ".png";
        String filePath = Constants.SCREENSHOT_DIR + "/" + fileName;

        try {
            Path dirPath = Paths.get(Constants.SCREENSHOT_DIR);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }

            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(filePath);
            FileUtils.copyFile(source, destination);

            log.info("Screenshot captured: {}", filePath);
            return filePath;
        } catch (IOException e) {
            log.error("Failed to capture screenshot: {}", e.getMessage());
            return null;
        }
    }

    public static byte[] getScreenshotAsBytes() {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) return new byte[0];

        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BYTES);
    }

    public static void attachScreenshotToAllure(String name) {
        byte[] screenshot = getScreenshotAsBytes();
        if (screenshot.length > 0) {
            Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
        }
    }

    public static String getBase64Screenshot() {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) return "";

        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BASE64);
    }
}
