package com.example.rewardscratchcardmanagementsystem.until;

/**
public class RandomUtil {
    private static final SecureRandom secureRandom = new SecureRandom();

/*    /**
     * Generate random boolean với probability specified
     * @param probability xác suất trả về true (0.0 - 1.0)
     * @return true/false based on probability
     *//*
    public static boolean randomBoolean(double probability) {
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("Probability must be between 0.0 and 1.0");
        }
        return ThreadLocalRandom.current().nextDouble() < probability;
    }*/

    /**
     * Generate secure random string cho sensitive operations
     */
/*    public static String generateSecureRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = secureRandom.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        return sb.toString();
    }*/

    /**
     * Pick random element from list
     */
/*    public static <T> T pickRandom(List<T> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }

        int index = ThreadLocalRandom.current().nextInt(list.size());
        return list.get(index);
    }*/

    /**
     * Generate random integer in range [min, max]
     */
//    public static int randomInt(int min, int max) {
//        if (min >= max) {
//            throw new IllegalArgumentException("Min must be less than max");
//        }
//        return ThreadLocalRandom.current().nextInt(min, max + 1);
//    }
//}


