package com.adactin.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/features"},
        glue = {"com.adactin.stepdefinitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/sanity-report.html",
                "json:target/cucumber-reports/sanity-report.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true,
        tags = "@Sanity"
)
public class SanityTestRunner extends AbstractTestNGCucumberTests {
}
