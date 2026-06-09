package com.adactin.config;

import com.adactin.constants.Constants;
import com.adactin.exceptions.FrameworkException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties properties;

    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }

    public static synchronized ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    private void loadProperties() {
        try (FileInputStream fis = new FileInputStream(Constants.CONFIG_FILE)) {
            properties.load(fis);
            log.info("Configuration properties loaded successfully from: {}", Constants.CONFIG_FILE);
        } catch (IOException e) {
            log.error("Failed to load configuration properties: {}", e.getMessage());
            throw new FrameworkException("Unable to load config.properties file", e);
        }
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            log.warn("Property '{}' not found in config.properties", key);
            return null;
        }
        return value.trim();
    }

    public String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return value != null ? value.trim() : defaultValue;
    }

    public String getAppUrl() {
        return getProperty(Constants.URL_CONFIG_KEY);
    }

    public String getBrowser() {
        return getProperty(Constants.BROWSER_CONFIG_KEY, "chrome");
    }

    public String getExecutionMode() {
        return getProperty(Constants.EXECUTION_MODE_KEY, "local");
    }

    public int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", String.valueOf(Constants.IMPLICIT_WAIT)));
    }

    public int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait", String.valueOf(Constants.EXPLICIT_WAIT)));
    }

    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout", String.valueOf(Constants.PAGE_LOAD_TIMEOUT)));
    }

    public boolean getTakeScreenshot() {
        return Boolean.parseBoolean(getProperty("take.screenshot", "true"));
    }
}
