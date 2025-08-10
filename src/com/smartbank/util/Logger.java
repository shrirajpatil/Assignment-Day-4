package com.smartbank.util;

import java.time.LocalDateTime;

public interface Logger {
    default void logInfo(String message) {
        System.out.println("[" + LocalDateTime.now() + "] INFO: " + message);
    }

    static String format(String message) {
        return "### " + message.toUpperCase() + " ###";
    }
}