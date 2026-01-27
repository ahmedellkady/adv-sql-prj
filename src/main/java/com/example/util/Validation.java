package com.example.util;

public class Validation {
    private Validation() {
    }
    
    public static boolean isNotBlank(String s) {
        return s != null && s.trim().length() > 0 && !s.isEmpty();
    }

    public static Integer tryParseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return null;
        }
    }

    public static String tryParseString(String s) {
        try {
            return s.trim();
        } catch (Exception e) {
            return null;
        }
    }
}
