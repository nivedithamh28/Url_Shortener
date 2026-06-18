package com.example.url_shortner.util;


public class Base62Converter {
    private static final String ALLOWED_CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int BASE = ALLOWED_CHARACTERS.length();

    public static String encode(long input) {
        StringBuilder encodedString = new StringBuilder();
        if (input == 0) {
            return String.valueOf(ALLOWED_CHARACTERS.charAt(0));
        }
        while (input > 0) {
            // Get remainder (value between 0 and 61) and grab the matching character
            encodedString.append(ALLOWED_CHARACTERS.charAt((int) (input % BASE)));
            input /= BASE;
        }
        // Reverse because string components are built from least to most significant bits
        return encodedString.reverse().toString();
    }
}
