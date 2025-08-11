package com.example.rewardscratchcardmanagementsystem.until;

import java.util.regex.Pattern;

//Regex Validation
public class ValidationUtil {

    private static final Pattern CARD_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9]{8,20}$");
    private static final Pattern USER_ID_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{3,50}$");
    private static final Pattern IP_ADDRESS_PATTERN = Pattern.compile(
            "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$|" +
                    "^([0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$"
    );

    // Phone Card Code format
    public static boolean isValidCardCode(String cardCode) {
        return cardCode != null && CARD_CODE_PATTERN.matcher(cardCode).matches();
    }

    // User Id
    public static boolean isValidUserId(String userId) {
        return userId != null && USER_ID_PATTERN.matcher(userId).matches();
    }

    // User IP address format
    public static boolean isValidIpAddress(String ipAddress) {
        return ipAddress != null && IP_ADDRESS_PATTERN.matcher(ipAddress).matches();
    }

    // Provider format
    public static boolean isValidProvider(String provider) {
        if (provider == null || provider.trim().isEmpty()) {
            return false;
        }

        String normalized = provider.trim().toLowerCase();
        return normalized.equals("Viettel") ||
                normalized.equals("Mobifone") ||
                normalized.equals("Vietnammobile") ||
                normalized.equals("Wintel") ||
                normalized.equals("Vinaphone");
    }

    public static boolean isValidCardValue(Integer value) {
        if (value == null || value <= 0) {
            return false;
        }
        return value == 10000 || value == 20000 || value == 50000 ||
                value == 100000 || value == 200000 || value == 500000;
    }

    public static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }
}