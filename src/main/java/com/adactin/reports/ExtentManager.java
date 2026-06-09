package com.adactin.reports;

import com.adactin.constants.Constants;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentManager {

    private static final Logger log = LogManager.getLogger(ExtentManager.class);
    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>();

    private ExtentManager() {}

    public static void initReports() {
        if (extentReports == null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String reportPath = Constants.EXTENT_REPORT_DIR + "/AdactinHotel_Report_" + timestamp + ".html";

            File reportDir = new File(Constants.EXTENT_REPORT_DIR);
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle(Constants.EXTENT_REPORT_NAME);
            sparkReporter.config().setReportName(Constants.EXTENT_REPORT_TITLE);
            sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
            sparkReporter.config().setEncoding("UTF-8");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Application", "Adactin Hotel App");
            extentReports.setSystemInfo("Environment", System.getProperty("env", "QA"));
            extentReports.setSystemInfo("Browser", System.getProperty("browser", "Chrome"));
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("User", System.getProperty("user.name"));

            log.info("Extent Reports initialized");
        }
    }

    public static ExtentTest createTest(String testName) {
        ExtentTest test = extentReports.createTest(testName);
        extentTestThreadLocal.set(test);
        return test;
    }

    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = extentReports.createTest(testName, description);
        extentTestThreadLocal.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return extentTestThreadLocal.get();
    }

    public static void assignCategory(String category) {
        if (getTest() != null) {
            getTest().assignCategory(category);
        }
    }

    public static void assignAuthor(String author) {
        if (getTest() != null) {
            getTest().assignAuthor(author);
        }
    }

    public static void assignDevice(String device) {
        if (getTest() != null) {
            getTest().assignDevice(device);
        }
    }

    public static void pass(String message) {
        if (getTest() != null) {
            getTest().pass(message);
        }
    }

    public static void fail(String message) {
        if (getTest() != null) {
            getTest().fail(message);
        }
    }

    public static void fail(String message, Throwable throwable) {
        if (getTest() != null) {
            getTest().fail(message);
            getTest().fail(throwable);
        }
    }

    public static void info(String message) {
        if (getTest() != null) {
            getTest().info(message);
        }
    }

    public static void warning(String message) {
        if (getTest() != null) {
            getTest().warning(message);
        }
    }

    public static void skip(String message) {
        if (getTest() != null) {
            getTest().skip(message);
        }
    }

    public static void addScreenshot(String screenshotPath) {
        if (getTest() != null && screenshotPath != null) {
            getTest().addScreenCaptureFromPath(screenshotPath);
        }
    }

    public static void addBase64Screenshot(String base64) {
        if (getTest() != null && base64 != null) {
            getTest().addScreenCaptureFromBase64String(base64);
        }
    }

    public static void flushReports() {
        if (extentReports != null) {
            extentReports.flush();
            log.info("Extent Reports flushed successfully");
        }
    }

    public static void removeTest() {
        extentTestThreadLocal.remove();
    }
}
