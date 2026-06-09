package com.adactin.utils;

import com.adactin.constants.Constants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.util.*;

public class TestDataGenerator {

    private static final Logger log = LogManager.getLogger(TestDataGenerator.class);

    private TestDataGenerator() {}

    public static void main(String[] args) {
        log.info("Generating test data Excel files...");
        generateLoginData();
        generateHotelBookingData();
        generateKeywordData();
        log.info("Test data generation completed!");
    }

    public static void generateLoginData() {
        File dir = new File(Constants.TEST_DATA_DIR);
        if (!dir.exists()) dir.mkdirs();

        List<Map<String, String>> loginData = new ArrayList<>();

        loginData.add(createRow("TC_Login_001", "validUser", "validPass", "Pass", "Valid credentials"));
        loginData.add(createRow("TC_Login_002", "invalidUser", "validPass", "Fail", "Invalid username"));
        loginData.add(createRow("TC_Login_003", "validUser", "wrongPass", "Fail", "Invalid password"));
        loginData.add(createRow("TC_Login_004", "", "validPass", "Fail", "Empty username"));
        loginData.add(createRow("TC_Login_005", "validUser", "", "Fail", "Empty password"));
        loginData.add(createRow("TC_Login_006", "", "", "Fail", "Empty credentials"));
        loginData.add(createRow("TC_Login_007", "invalidUser", "invalidPass", "Fail", "Invalid credentials"));

        ExcelUtils.writeData(Constants.LOGIN_DATA_FILE, "LoginData", loginData);
        log.info("LoginData.xlsx generated with {} records", loginData.size());
    }

    public static void generateHotelBookingData() {
        File dir = new File(Constants.TEST_DATA_DIR);
        if (!dir.exists()) dir.mkdirs();

        List<Map<String, String>> bookingData = new ArrayList<>();

        bookingData.add(createBookingRow("TC_Book_001", "Sydney", "Hotel Creek", "Standard", "1",
                "30/06/2026", "02/07/2026", "2", "0"));
        bookingData.add(createBookingRow("TC_Book_002", "London", "Hotel Sunshine", "Deluxe", "2",
                "30/06/2026", "04/07/2026", "2", "1"));
        bookingData.add(createBookingRow("TC_Book_003", "Melbourne", "Hotel Grand", "Suite", "1",
                "15/07/2026", "18/07/2026", "3", "2"));

        ExcelUtils.writeData(Constants.HOTEL_BOOKING_DATA_FILE, "HotelBookingData", bookingData);
        log.info("HotelBookingData.xlsx generated with {} records", bookingData.size());
    }

    public static void generateKeywordData() {
        File dir = new File(Constants.RESOURCES_DIR + "/testdata");
        if (!dir.exists()) dir.mkdirs();

        ExcelUtils.createKeywordSheet(Constants.KEYWORDS_FILE);
    }

    private static Map<String, String> createRow(String testCase, String username,
                                                   String password, String expectedResult,
                                                   String description) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("TestCaseID", testCase);
        row.put("Username", username);
        row.put("Password", password);
        row.put("ExpectedResult", expectedResult);
        row.put("Description", description);
        return row;
    }

    private static Map<String, String> createBookingRow(String testCase, String location,
                                                         String hotel, String roomType,
                                                         String rooms, String checkIn,
                                                         String checkOut, String adults,
                                                         String children) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("TestCaseID", testCase);
        row.put("Location", location);
        row.put("Hotel", hotel);
        row.put("RoomType", roomType);
        row.put("Rooms", rooms);
        row.put("CheckIn", checkIn);
        row.put("CheckOut", checkOut);
        row.put("Adults", adults);
        row.put("Children", children);
        return row;
    }
}
