package com.cybermonitor.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AppLogger {
    private static final Logger logger = LogManager.getLogger(AppLogger.class);

    public static void log(String message) {
        System.out.println(message);
        logger.info(message);
    }
}

