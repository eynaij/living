package com.shixu.ui;

import com.shixu.data.Period;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

/** 日 / 周 / 月 / 年 周期的计算。 */
public final class Periods {

    public static final int DAY = 0;
    public static final int WEEK = 1;
    public static final int MONTH = 2;
    public static final int YEAR = 3;

    private Periods() {
    }

    public static long atStartOfDay(LocalDate date) {
        return date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static Period of(int tab, LocalDate date) {
        Period period = new Period();
        LocalDate start;
        LocalDate end;
        Locale locale = Locale.CHINA;
        if (tab == DAY) {
            start = date;
            end = date.plusDays(1L);
            period.label = date.format(DateTimeFormatter.ofPattern("M月d日 EEE", locale));
            period.key = "D" + date;
        } else if (tab == WEEK) {
            start = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            end = start.plusWeeks(1L);
            period.label = start.format(DateTimeFormatter.ofPattern("M月d日", locale))
                    + " – "
                    + end.minusDays(1L).format(DateTimeFormatter.ofPattern("M月d日", locale));
            period.key = "W" + start;
        } else if (tab == MONTH) {
            start = date.withDayOfMonth(1);
            end = start.plusMonths(1L);
            period.label = date.format(DateTimeFormatter.ofPattern("yyyy年M月", locale));
            period.key = "M" + start;
        } else {
            start = date.withDayOfYear(1);
            end = start.plusYears(1L);
            period.label = date.format(DateTimeFormatter.ofPattern("yyyy年", locale));
            period.key = "Y" + start.getYear();
        }
        period.start = start;
        period.end = end;
        period.from = atStartOfDay(start);
        period.to = atStartOfDay(end);
        return period;
    }

    public static LocalDate shift(int tab, LocalDate date, int delta) {
        switch (tab) {
            case DAY:
                return date.plusDays(delta);
            case WEEK:
                return date.plusWeeks(delta);
            case MONTH:
                return date.plusMonths(delta);
            default:
                return date.plusYears(delta);
        }
    }
}
