package com.adactin.stepdefinitions;

import com.adactin.config.ConfigReader;
import com.adactin.drivers.DriverFactory;
import com.adactin.drivers.DriverManager;
import com.adactin.reports.AllureManager;
import com.adactin.reports.ExtentManager;
import com.adactin.utils.LogUtils;
import com.adactin.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static boolean isInitialized = false;

    @Before
    public void setUp(Scenario scenario) {
        if (!isInitialized) {
            ConfigReader.getInstance();
            isInitialized = true;
        }

        LogUtils.startTestCase(scenario.getName());
        ExtentManager.createTest(scenario.getName());
        ExtentManager.assignCategory(getTagsAsString(scenario));

        DriverFactory.createDriver();
        DriverManager.getDriver().get(ConfigReader.getInstance().getAppUrl());
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshotUtils.captureScreenshot(scenario.getName());
            ExtentManager.fail("Test Failed: " + scenario.getName());
            ExtentManager.addScreenshot(screenshotPath);
            ScreenshotUtils.attachScreenshotToAllure("Failure Screenshot");
            AllureManager.saveTextLog("Failure Reason", scenario.getStatus().toString());
        } else {
            ExtentManager.pass("Test Passed: " + scenario.getName());
        }

        LogUtils.endTestCase(scenario.getName());
        ExtentManager.removeTest();
        DriverManager.quitDriver();
    }

    private String getTagsAsString(Scenario scenario) {
        return String.join(", ", scenario.getSourceTagNames());
    }
}
