package com.adactin.constants;

public class Constants {

    private Constants() {}

    public static final String PROJECT_DIR = System.getProperty("user.dir");
    public static final String RESOURCES_DIR = PROJECT_DIR + "/src/test/resources";
    public static final String CONFIG_FILE = RESOURCES_DIR + "/config/config.properties";
    public static final String TEST_DATA_DIR = PROJECT_DIR + "/testdata";
    public static final String SCREENSHOT_DIR = PROJECT_DIR + "/screenshots";
    public static final String EXTENT_REPORT_DIR = PROJECT_DIR + "/extent-reports";
    public static final String ALLURE_RESULTS_DIR = PROJECT_DIR + "/allure-results";

    public static final String LOGIN_DATA_FILE = TEST_DATA_DIR + "/LoginData.xlsx";
    public static final String HOTEL_BOOKING_DATA_FILE = TEST_DATA_DIR + "/HotelBookingData.xlsx";
    public static final String KEYWORDS_FILE = RESOURCES_DIR + "/testdata/keywords.xlsx";

    public static final String URL_CONFIG_KEY = "app.url";
    public static final String BROWSER_CONFIG_KEY = "browser";
    public static final String EXECUTION_MODE_KEY = "execution.mode";

    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 30;
    public static final int PAGE_LOAD_TIMEOUT = 60;

    public static final String EXTENT_REPORT_NAME = "Adactin Hotel Automation Report";
    public static final String EXTENT_REPORT_TITLE = "Adactin Hotel - Hybrid Framework Report";
}
