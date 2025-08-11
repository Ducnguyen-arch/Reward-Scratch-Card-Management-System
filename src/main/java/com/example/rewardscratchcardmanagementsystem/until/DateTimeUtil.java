package com.example.rewardscratchcardmanagementsystem.until;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtil {

    public static final DateTimeFormatter DEFAULT_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter DEFAULT_DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static LocalDateTime getStartOfToday() {
        return LocalDate.now().atStartOfDay();
    }
    public static LocalDateTime getEndOfToday() {
        return LocalDate.now().atTime(23, 59, 59, 999999999);
    }
    public static LocalDateTime getStartOfDate(LocalDate date) {
        return date.atStartOfDay();
    }
    public static LocalDateTime getEndOfDate(LocalDate date) {
        return date.atTime(23, 59, 59, 999999999);
    }
    public static boolean isToday(LocalDateTime dateTime) {
        return dateTime.toLocalDate().equals(LocalDate.now());
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(DEFAULT_DATETIME_FORMAT) : null;
    }
    public static boolean isLastDays(LocalDateTime dateTime, int days) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        return dateTime.isAfter(cutoff);
    }
}
