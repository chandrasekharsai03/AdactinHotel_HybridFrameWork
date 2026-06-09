package com.adactin.listeners;

import com.adactin.reports.ExtentManager;
import com.adactin.utils.LogUtils;
import com.adactin.utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        LogUtils.startTestCase(result.getName());
        ExtentManager.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LogUtils.info("Test PASSED: {}", result.getName());
        ExtentManager.pass("Test Passed");
        ExtentManager.removeTest();
        LogUtils.endTestCase(result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogUtils.error("Test FAILED: {}", result.getName());
        LogUtils.error("Failure Reason: {}", result.getThrowable().getMessage());

        ExtentManager.fail("Test Failed: " + result.getName());
        ExtentManager.fail("Error: " + result.getThrowable().getMessage());

        String screenshotPath = ScreenshotUtils.captureScreenshot(result.getName());
        if (screenshotPath != null) {
            ExtentManager.addScreenshot(screenshotPath);
        }

        ExtentManager.removeTest();
        LogUtils.endTestCase(result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogUtils.warn("Test SKIPPED: {}", result.getName());
        ExtentManager.skip("Test Skipped: " + result.getName());
        ExtentManager.removeTest();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        LogUtils.warn("Test failed within success percentage: {}", result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        LogUtils.info("=== Test Suite Started: {} ===", context.getName());
        ExtentManager.initReports();
    }

    @Override
    public void onFinish(ITestContext context) {
        LogUtils.info("=== Test Suite Finished: {} ===", context.getName());
        LogUtils.info("Passed: {}, Failed: {}, Skipped: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentManager.flushReports();
    }
}
