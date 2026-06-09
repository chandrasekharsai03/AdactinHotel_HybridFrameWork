package com.adactin.keywords;

import com.adactin.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Map;

public class KeywordExecutor {

    private static final Logger log = LogManager.getLogger(KeywordExecutor.class);

    private KeywordExecutor() {}

    public static void executeKeywords(String filePath, String sheetName) {
        List<Map<String, String>> keywords = ExcelUtils.getTestData(filePath, sheetName);
        log.info("Executing {} keyword(s) from sheet '{}'", keywords.size(), sheetName);

        for (Map<String, String> keywordRow : keywords) {
            executeKeyword(keywordRow);
        }
    }

    public static void executeKeywords(String filePath, String sheetName, String testCaseID) {
        List<Map<String, String>> keywords = ExcelUtils.getTestData(filePath, sheetName);
        log.info("Executing keywords for TestCase: {} from sheet '{}'", testCaseID, sheetName);

        boolean testCaseStarted = false;

        for (Map<String, String> keywordRow : keywords) {
            String rowTestCaseID = keywordRow.get("TestCaseID");

            if (testCaseID.equalsIgnoreCase(rowTestCaseID)) {
                testCaseStarted = true;
                executeKeyword(keywordRow);
            } else if (testCaseStarted) {
                break;
            }
        }
    }

    private static void executeKeyword(Map<String, String> keywordRow) {
        String keyword = keywordRow.get("Keyword");
        String locator = keywordRow.get("Locator");
        String data = keywordRow.get("Data");
        String description = keywordRow.get("Description");

        log.info("Executing Keyword: {} | Locator: {} | Data: {} | Description: {}",
                keyword, locator, data, description);

        switch (keyword.toUpperCase()) {
            case "OPENBROWSER":
            case "OPEN_BROWSER":
                ActionEngine.openBrowser(data);
                break;

            case "NAVIGATE":
                ActionEngine.navigate(data);
                break;

            case "ENTERTEXT":
            case "ENTER_TEXT":
                ActionEngine.enterText(locator, data);
                break;

            case "CLICK":
                ActionEngine.click(locator);
                break;

            case "SELECTDROPDOWN":
            case "SELECT_DROPDOWN":
            case "SELECT":
                ActionEngine.selectDropdownByVisibleText(locator, data);
                break;

            case "WAIT":
                ActionEngine.wait(data);
                break;

            case "VERIFYTEXT":
            case "VERIFY_TEXT":
                ActionEngine.verifyText(locator, data);
                break;

            case "VERIFYELEMENT":
            case "VERIFY_ELEMENT":
                ActionEngine.verifyElement(locator);
                break;

            case "CAPTURESCREENSHOT":
            case "CAPTURE_SCREENSHOT":
            case "SCREENSHOT":
                ActionEngine.captureScreenshot(data != null ? data : "screenshot");
                break;

            case "CLOSEBROWSER":
            case "CLOSE_BROWSER":
            case "QUIT":
                ActionEngine.closeBrowser();
                break;

            default:
                log.warn("Unknown keyword: {}", keyword);
                break;
        }
    }
}
