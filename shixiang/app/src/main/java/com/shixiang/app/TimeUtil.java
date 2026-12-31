package com.shixiang.app;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class TimeUtil {
    static final int DAY = 0;
    static final int WEEK = 1;
    static final int MONTH = 2;
    static final int YEAR = 3;

    static final class Range {
        LocalDate date;
        LocalDate endDate;
        long startMs;
        long endMs;
        String label;
        String key;
    }

    static final class Bucket {
        String label;
        long startMs;
        long endMs;
        Bucket(String label, long startMs, long endMs) {
            this.label = label;
            this.startMs = startMs;
            this.endMs = endMs;
        }
    }

    private TimeUtil() { }

    static long millis(LocalDate date) {
        return date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    static Range range(int type, LocalDate anchor) {
        Range range = new Range();
        LocalDate start;
        LocalDate end;
        if (type == DAY) {
            start = anchor;
            end = anchor.plusDays(1);
            range.label = anchor.format(DateTimeFormatter.ofPattern("M月d日 EEE", Locale.CHINA));
            range.key = "D" + anchor;
        } else if (type == WEEK) {
            start = anchor.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            end = start.plusWeeks(1);
            range.label = start.format(DateTimeFormatter.ofPattern("M月d日", Locale.CHINA))
                    + " – " + end.minusDays(1).format(DateTimeFormatter.ofPattern("M月d日", Locale.CHINA));
            range.key = "W" + start;
        } else if (type == MONTH) {
            start = anchor.withDayOfMonth(1);
            end = start.plusMonths(1);
            range.label = anchor.format(DateTimeFormatter.ofPattern("yyyy年M月", Locale.CHINA));
            range.key = "M" + start.withDayOfMonth(1);
        } else {
            start = anchor.withDayOfYear(1);
            end = start.plusYears(1);
            range.label = anchor.format(DateTimeFormatter.ofPattern("yyyy年", Locale.CHINA));
            range.key = "Y" + start.getYear();
        }
        range.date = start;
        range.endDate = end;
        range.startMs = millis(start);
        range.endMs = millis(end);
        return range;
    }

    static LocalDate shift(int type, LocalDate anchor, int amount) {
        if (type == DAY) return anchor.plusDays(amount);
        if (type == WEEK) return anchor.plusWeeks(amount);
        if (type == MONTH) return anchor.plusMonths(amount);
        return anchor.plusYears(amount);
    }

    static List<Bucket> buckets(int type, Range range) {
        ArrayList<Bucket> result = new ArrayList<>();
        if (type == DAY) {
            for (int hour = 0; hour < 24; hour++) {
                long start = range.startMs + hour * 3600000L;
                result.add(new Bucket(String.valueOf(hour), start, start + 3600000L));
            }
        } else if (type == WEEK) {
            String[] names = {"一", "二", "三", "四", "五", "六", "日"};
            for (int day = 0; day < 7; day++) {
                LocalDate date = range.date.plusDays(day);
                result.add(new Bucket(names[day], millis(date), millis(date.plusDays(1))));
            }
        } else if (type == MONTH) {
            int days = range.date.lengthOfMonth();
            for (int day = 1; day <= days; day++) {
                LocalDate date = range.date.withDayOfMonth(day);
                result.add(new Bucket(String.valueOf(day), millis(date), millis(date.plusDays(1))));
            }
        } else {
            for (int month = 1; month <= 12; month++) {
                LocalDate date = LocalDate.of(range.date.getYear(), month, 1);
                result.add(new Bucket(month + "月", millis(date), millis(date.plusMonths(1))));
            }
        }
        return result;
    }

    static String today() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy年M月d日 EEEE", Locale.CHINA));
    }

    static String periodName(int type) {
        if (type == DAY) return "今日";
        if (type == WEEK) return "本周";
        if (type == MONTH) return "本月";
        return "今年";
    }
}
