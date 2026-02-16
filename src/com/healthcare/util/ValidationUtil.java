package com.healthcare.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    private static final String PHONE_REGEX =
            "^[6-9]\\d{9}$";  // Indian phone format

    public static boolean isValidEmail(String email) {
        return Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean isValidPhone(String phone) {
        return Pattern.matches(PHONE_REGEX, phone);
    }

    public static boolean isValidAge(int age) {
        return age > 0 && age <= 120;
    }

    public static void validatePatientData(String name, int age,
                                           String email, String phone) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (!isValidAge(age)) {
            throw new IllegalArgumentException("Invalid age");
        }

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }

        if (!isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
}
