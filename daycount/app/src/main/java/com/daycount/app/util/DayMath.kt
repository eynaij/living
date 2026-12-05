package com.daycount.app.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

object DayMath {

    private val fullDateFormatter = DateTimeFormatter.ofPattern("yyyy年M月d日", Locale.CHINA)
    private val shortDateFormatter = DateTimeFormatter.ofPattern("yyyy.MM.dd", Locale.CHINA)
    private val weekdayFormatter = DateTimeFormatter.ofPattern("EEEE", Locale.CHINA)

    fun daysFromToday(epochDay: Long): Long =
        epochDay - LocalDate.now().toEpochDay()

    fun fullDate(epochDay: Long): String =
        LocalDate.ofEpochDay(epochDay).format(fullDateFormatter)

    fun shortDate(epochDay: Long): String =
        LocalDate.ofEpochDay(epochDay).format(shortDateFormatter)

    fun weekday(epochDay: Long): String =
        LocalDate.ofEpochDay(epochDay).format(weekdayFormatter)

    fun relativeText(epochDay: Long): String {
        val days = daysFromToday(epochDay)
        return when {
            days > 0 -> "还有 $days 天"
            days < 0 -> "已过去 ${-days} 天"
            else -> "就是今天"
        }
    }

    fun unitText(days: Long): String = when {
        days > 0 -> "天后"
        days < 0 -> "天前"
        else -> "今天"
    }

    /** Days elapsed since the countdown started, clamped to the countdown range. */
    fun elapsedDays(startEpochDay: Long, todayEpochDay: Long = LocalDate.now().toEpochDay()): Long =
        (todayEpochDay - startEpochDay).coerceAtLeast(0L)

    /** Total days from the start day to the target day. */
    fun totalDays(startEpochDay: Long, targetEpochDay: Long): Long =
        targetEpochDay - startEpochDay

    /**
     * Percentage of the countdown that has elapsed, rounded to a whole number
     * and clamped to 0..100. Returns null when the countdown has no valid span.
     */
    fun progressPercent(
        startEpochDay: Long,
        targetEpochDay: Long,
        todayEpochDay: Long = LocalDate.now().toEpochDay()
    ): Int? {
        val total = totalDays(startEpochDay, targetEpochDay)
        if (total <= 0L) return null
        val elapsed = (todayEpochDay - startEpochDay).coerceIn(0L, total)
        return (elapsed * 100.0 / total).roundToInt().coerceIn(0, 100)
    }
}
