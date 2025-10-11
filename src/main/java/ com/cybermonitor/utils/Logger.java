
package com.cybermonitor.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger as Log4jLogger;

public class Logger {
    private static final Log4jLogger logger = LogManager.getLogger(Logger.class);

    public static void log(String message) {
        System.out.println(message);
        logger.info(message);
    }
}
