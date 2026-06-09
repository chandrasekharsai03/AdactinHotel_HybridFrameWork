package com.adactin.base;

import com.adactin.config.ConfigReader;
import com.adactin.drivers.DriverFactory;
import com.adactin.drivers.DriverManager;
import com.adactin.reports.ExtentManager;
import com.adactin.utils.LogUtils;
import com.adactin.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

    protected WebDriver driver;
    protected ConfigReader configReader;

    @BeforeSuite
    public void beforeSuite() {
        LogUtils.info("=== Test Suite Execution Started ===");
        configReader = ConfigReader.getInstance();
        ExtentManager.initReports();
    }

    @BeforeMethod
    public void beforeMethod() {
        LogUtils.info("Initializing WebDriver for test execution");
        driver = DriverFactory.createDriver();
        driver.get(configReader.getAppUrl());
    }

    @AfterMethod
    public void afterMethod() {
        LogUtils.info("Tearing down WebDriver");
        ScreenshotUtils.captureScreenshot();
        DriverManager.quitDriver();
    }

    @AfterSuite
    public void afterSuite() {
        LogUtils.info("=== Test Suite Execution Completed ===");
        ExtentManager.flushReports();
    }
}
