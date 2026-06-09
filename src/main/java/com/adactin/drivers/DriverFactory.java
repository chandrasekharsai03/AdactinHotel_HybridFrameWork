package com.adactin.drivers;

import com.adactin.config.ConfigReader;
import com.adactin.constants.Constants;
import com.adactin.exceptions.FrameworkException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    private DriverFactory() {}

    public static WebDriver createDriver() {
        String browser = config.getBrowser().toLowerCase();
        String executionMode = config.getExecutionMode().toLowerCase();
        log.info("Creating WebDriver - Browser: {}, Mode: {}", browser, executionMode);

        WebDriver driver;

        switch (executionMode) {
            case "local":
                driver = createLocalDriver(browser);
                break;
            case "remote":
            case "grid":
                driver = createRemoteDriver(browser);
                break;
            default:
                throw new FrameworkException("Unsupported execution mode: " + executionMode);
        }

        configureDriver(driver);
        return driver;
    }

    private static WebDriver createLocalDriver(String browser) {
        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = getChromeOptions();
                return new ChromeDriver(chromeOptions);

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = getFirefoxOptions();
                return new FirefoxDriver(firefoxOptions);

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = getEdgeOptions();
                return new EdgeDriver(edgeOptions);

            default:
                throw new FrameworkException("Unsupported browser: " + browser);
        }
    }

    private static WebDriver createRemoteDriver(String browser) {
        String gridUrl = config.getProperty("grid.url", "http://localhost:4444/wd/hub");
        try {
            switch (browser) {
                case "chrome":
                    return new RemoteWebDriver(new URL(gridUrl), getChromeOptions());
                case "firefox":
                    return new RemoteWebDriver(new URL(gridUrl), getFirefoxOptions());
                case "edge":
                    return new RemoteWebDriver(new URL(gridUrl), getEdgeOptions());
                default:
                    throw new FrameworkException("Unsupported browser: " + browser);
            }
        } catch (MalformedURLException e) {
            throw new FrameworkException("Invalid Grid URL: " + gridUrl, e);
        }
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        if (Boolean.parseBoolean(config.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", Constants.PROJECT_DIR + "/downloads");
        options.setExperimentalOption("prefs", prefs);

        return options;
    }

    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        if (Boolean.parseBoolean(config.getProperty("headless", "false"))) {
            options.addArguments("--headless");
        }

        return options;
    }

    private static EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        if (Boolean.parseBoolean(config.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }

        return options;
    }

    private static void configureDriver(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        DriverManager.setDriver(driver);
    }
}
