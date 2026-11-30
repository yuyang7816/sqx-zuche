package com.sqx.app.utils;


import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

/**
 * @author chengming
 * @since 2025/9/28
 */
public class DateUtil {

    public final static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取今日起止日期
     */
    public static StartAndEndTime today() {
        LocalDateTime startTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

        StartAndEndTime startAndEndTime = new StartAndEndTime();
        startAndEndTime.setStartTime(startTime);
        startAndEndTime.setEndTime(endTime);
        return startAndEndTime;
    }

    /**
     *  获取当月起止日期
     */
    public static StartAndEndTime month() {
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime startTime = now.with(TemporalAdjusters.firstDayOfMonth())
                .toLocalDate()
                .atStartOfDay();

        LocalDateTime endTime = now.with(TemporalAdjusters.lastDayOfMonth())
                .toLocalDate()
                .atTime(23, 59, 59, 999_999_999);

        StartAndEndTime startAndEndTime = new StartAndEndTime();
        startAndEndTime.setStartTime(startTime);
        startAndEndTime.setEndTime(endTime);
        return startAndEndTime;
    }

    /**
     * 当年起止日期
     */
    public static StartAndEndTime year() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = now.with(TemporalAdjusters.firstDayOfYear())
                .toLocalDate()
                .atStartOfDay();

        LocalDateTime endTime = now.with(TemporalAdjusters.lastDayOfYear())
                .toLocalDate()
                .atTime(23, 59, 59, 999_999_999);

        StartAndEndTime startAndEndTime = new StartAndEndTime();
        startAndEndTime.setStartTime(startTime);
        startAndEndTime.setEndTime(endTime);
        return startAndEndTime;
    }

    public static long hoursBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("时间不能为空");
        }

        Duration duration = Duration.between(start, end);
        long seconds = Math.abs(duration.getSeconds()); // 取绝对值，避免负数影响

        if (seconds == 0) {
            return 0;
        }

        // 向上取整
        return (seconds + 3599) / 3600;
    }

    public static long minutesBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("时间不能为空");
        }

        Duration duration = Duration.between(start, end);
        long seconds = Math.abs(duration.getSeconds()); // 取绝对值，避免负数影响

        if (seconds == 0) {
            return 0;
        }

        // 向上取整
        return (seconds + 59) / 60;
    }

    public static String now() {
        return LocalDateTime.now().format(formatter);
    }

    public static List<LocalDate> dateRange(LocalDate startDate, LocalDate endDate) {
        List<LocalDate> dateList = new ArrayList<>();

        LocalDate currentDate = startDate;
        while (!currentDate.isAfter(endDate)) {
            dateList.add(currentDate);
            currentDate = currentDate.plusDays(1); // 递增一天
        }

        return dateList;
    }
}
