package com.adactin.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogUtils {

    private static final Logger logger = LogManager.getLogger(LogUtils.class);

    private LogUtils() {}

    public static void info(String message) {
        logger.info(message);
    }

    public static void info(String message, Object... params) {
        logger.info(message, params);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void debug(String message, Object... params) {
        logger.debug(message, params);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void warn(String message, Object... params) {
        logger.warn(message, params);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void error(String message, Object... params) {
        logger.error(message, params);
    }

    public static void error(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    public static void fatal(String message) {
        logger.fatal(message);
    }

    public static void fatal(String message, Object... params) {
        logger.fatal(message, params);
    }

    public static void startTestCase(String testCaseName) {
        info("======================================");
        info("  Test Case: {}", testCaseName);
        info("======================================");
    }

    public static void endTestCase(String testCaseName) {
        info("======================================");
        info("  End of Test Case: {}", testCaseName);
        info("======================================");
    }
}
