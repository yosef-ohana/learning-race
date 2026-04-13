package com.example.learningrace.config;

public class EnvUtils {

    private EnvUtils() {
    }

    public static String getOrDefault(String envName, String fallbackValue) {
        String value = System.getenv(envName);
        if (value == null || value.isBlank()) {
            return fallbackValue;
        }
        return value;
    }

    public static int getIntOrDefault(String envName, int fallbackValue) {
        String value = System.getenv(envName);
        if (value == null || value.isBlank()) {
            return fallbackValue;
        }

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return fallbackValue;
        }
    }
}