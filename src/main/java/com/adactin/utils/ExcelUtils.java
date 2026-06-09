package com.adactin.utils;

import com.adactin.exceptions.FrameworkException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class ExcelUtils {

    private static final Logger log = LogManager.getLogger(ExcelUtils.class);

    private ExcelUtils() {}

    public static List<Map<String, String>> getTestData(String filePath, String sheetName) {
        List<Map<String, String>> testData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new FrameworkException("Sheet '" + sheetName + "' not found in " + filePath);
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new FrameworkException("Header row not found in sheet: " + sheetName);
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = headerRow.getPhysicalNumberOfCells();

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> rowData = new LinkedHashMap<>();
                for (int j = 0; j < colCount; j++) {
                    Cell headerCell = headerRow.getCell(j);
                    Cell valueCell = row.getCell(j);
                    String header = getCellValueAsString(headerCell);
                    String value = getCellValueAsString(valueCell);
                    rowData.put(header, value);
                }
                testData.add(rowData);
            }

            log.info("Loaded {} rows of test data from sheet '{}'", testData.size(), sheetName);

        } catch (IOException e) {
            log.error("Failed to read Excel file: {}", e.getMessage());
            throw new FrameworkException("Error reading Excel file: " + filePath, e);
        }

        return testData;
    }

    public static List<Map<String, String>> getTestData(String filePath, String sheetName, String testCaseName) {
        List<Map<String, String>> allData = getTestData(filePath, sheetName);
        List<Map<String, String>> filteredData = new ArrayList<>();

        for (Map<String, String> row : allData) {
            if (testCaseName.equalsIgnoreCase(row.get("TestCaseName")) ||
                testCaseName.equalsIgnoreCase(row.get("TestCase")) ||
                testCaseName.equalsIgnoreCase(row.get("TestName"))) {
                filteredData.add(row);
            }
        }

        return filteredData;
    }

    public static Object[][] getTestDataAsArray(String filePath, String sheetName) {
        List<Map<String, String>> data = getTestData(filePath, sheetName);
        Object[][] array = new Object[data.size()][1];

        for (int i = 0; i < data.size(); i++) {
            array[i][0] = data.get(i);
        }

        return array;
    }

    public static void writeData(String filePath, String sheetName, List<Map<String, String>> data) {
        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(filePath)) {

            Sheet sheet = workbook.createSheet(sheetName);
            if (data.isEmpty()) return;

            Map<String, String> firstRow = data.get(0);
            Set<String> headers = firstRow.keySet();

            Row headerRow = sheet.createRow(0);
            int colIdx = 0;
            for (String header : headers) {
                headerRow.createCell(colIdx++).setCellValue(header);
            }

            for (int i = 0; i < data.size(); i++) {
                Row row = sheet.createRow(i + 1);
                Map<String, String> rowData = data.get(i);
                colIdx = 0;
                for (String header : headers) {
                    Cell cell = row.createCell(colIdx++);
                    cell.setCellValue(rowData.getOrDefault(header, ""));
                }
            }

            workbook.write(fos);
            log.info("Data written to sheet '{}' in {}", sheetName, filePath);

        } catch (IOException e) {
            log.error("Failed to write Excel file: {}", e.getMessage());
            throw new FrameworkException("Error writing Excel file: " + filePath, e);
        }
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> {
                double numericValue = cell.getNumericCellValue();
                if (numericValue == Math.floor(numericValue) && !Double.isInfinite(numericValue)) {
                    yield String.valueOf((long) numericValue);
                }
                yield String.valueOf(numericValue);
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> {
                try {
                    yield String.valueOf(cell.getNumericCellValue());
                } catch (Exception e) {
                    try {
                        yield cell.getStringCellValue();
                    } catch (Exception ex) {
                        yield cell.getCellFormula();
                    }
                }
            }
            case BLANK -> "";
            default -> "";
        };
    }

    public static int getRowCount(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheet(sheetName);
            return sheet.getPhysicalNumberOfRows() - 1;
        } catch (IOException e) {
            log.error("Failed to get row count: {}", e.getMessage());
            throw new FrameworkException("Error reading Excel file", e);
        }
    }

    public static void createKeywordSheet(String filePath) {
        List<Map<String, String>> keywords = new ArrayList<>();

        // Sample keyword data for Login flow
        keywords.add(createKeywordRow("TC_Login_001", "OpenBrowser", "chrome", "", "", "Open Chrome browser"));
        keywords.add(createKeywordRow("TC_Login_001", "Navigate", "", "https://adactin.com/HotelAppBuild2/", "", "Navigate to URL"));
        keywords.add(createKeywordRow("TC_Login_001", "EnterText", "id=username", "validUser", "", "Enter username"));
        keywords.add(createKeywordRow("TC_Login_001", "EnterText", "id=password", "validPass", "", "Enter password"));
        keywords.add(createKeywordRow("TC_Login_001", "Click", "id=login", "", "", "Click Login button"));
        keywords.add(createKeywordRow("TC_Login_001", "VerifyText", "id=username_show", "Hello", "", "Verify login success"));
        keywords.add(createKeywordRow("TC_Login_001", "CloseBrowser", "", "", "", "Close browser"));

        writeData(filePath, "Keywords", keywords);
        log.info("Keyword Excel sheet created at: {}", filePath);
    }

    private static Map<String, String> createKeywordRow(String testCase, String keyword,
                                                         String locator, String data, String element,
                                                         String description) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("TestCaseID", testCase);
        row.put("Keyword", keyword);
        row.put("Locator", locator);
        row.put("Data", data);
        row.put("Element", element);
        row.put("Description", description);
        return row;
    }
}
