package com.xujiajun.core.util;

import com.xujiajun.core.constant.GlobalConstant;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

public final class TimeUtils {

    private static final ConcurrentHashMap<String, DateTimeFormatter> CACHE = new ConcurrentHashMap<>() {
        {
            put(GlobalConstant.DATE_PATTERN, DateTimeFormatter.ofPattern(GlobalConstant.DATE_PATTERN));
            put(GlobalConstant.TIME_PATTERN, DateTimeFormatter.ofPattern(GlobalConstant.TIME_PATTERN));
        }
    };

    private TimeUtils() {
        throw new RuntimeException("util class can not be init!");
    }

    private static DateTimeFormatter getFormatter(String pattern) {
        DateTimeFormatter formatter = CACHE.computeIfAbsent(pattern, DateTimeFormatter::ofPattern);
        return formatter;
    }

    public static String format(LocalDateTime time) {
        return format(time, GlobalConstant.TIME_PATTERN);
    }

    public static String format(LocalDateTime time, String pattern) {
        return getFormatter(pattern).format(time);
    }

    public static String format(LocalDate time) {
        return format(time, GlobalConstant.DATE_PATTERN);
    }

    public static String format(LocalDate time, String pattern) {
        return getFormatter(pattern).format(time);
    }

    public static String format(ZonedDateTime time) {
        return format(time, GlobalConstant.TIME_PATTERN);
    }

    public static String format(ZonedDateTime time, String pattern) {
        return getFormatter(pattern).format(time);
    }

    public static String format(Instant time) {
        return format(time, GlobalConstant.TIME_PATTERN);
    }

    public static String format(Instant time, String pattern) {
        ZonedDateTime zone = time.atZone(ZoneId.systemDefault());
        return getFormatter(pattern).format(zone);
    }

    public static String format(Long timestamp) {
        return format(timestamp, GlobalConstant.TIME_PATTERN);
    }

    public static String format(Long timestamp, String pattern) {
        ZonedDateTime zonedDateTime = Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault());
        return format(zonedDateTime, pattern);
    }

    public static String format(Duration duration) {
        long millis = duration.toMillis();
        return format(millis);
    }

    public static String format(Duration duration, String pattern) {
        long millis = duration.toMillis();
        return format(millis, pattern);
    }

    public static String format(Date time) {
        ZonedDateTime zonedDateTime = time.toInstant().atZone(ZoneId.systemDefault());
        return format(zonedDateTime);
    }

    public static String format(Date time, String pattern) {
        ZonedDateTime zonedDateTime = time.toInstant().atZone(ZoneId.systemDefault());
        return format(zonedDateTime, pattern);
    }

    public static LocalDateTime toLocalDateTime(Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    public static LocalDateTime parseLocalDateTime(String timeStr, String pattern) {
        DateTimeFormatter formatter = getFormatter(pattern);
        LocalDateTime localDateTime = LocalDateTime.parse(timeStr, formatter);
        return localDateTime;
    }

    public static LocalDate parseLocalDate(String timeStr, String pattern) {
        DateTimeFormatter formatter = getFormatter(pattern);
        LocalDate localDate = LocalDate.parse(timeStr, formatter);
        return localDate;
    }

    public static LocalDateTime parseLocalDateTime(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
    }

    public static Instant parseInstant(String timeStr, String pattern) {
        return parseLocalDateTime(timeStr, pattern).atZone(ZoneId.systemDefault()).toInstant();
    }

}