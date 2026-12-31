package com.daycount.app.data

import org.json.JSONObject
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/**
 * A single countdown target. [epochDay] is a LocalDate epoch day, which keeps
 * day arithmetic exact and independent of time zones and DST.
 *
 * [startEpochDay] is the day the countdown began. It is used to calculate how
 * much of the whole countdown has elapsed, e.g. 120 of 300 days -> 40%.
 */
data class CountdownEvent(
    val id: Long,
    val title: String,
    val epochDay: Long,
    val colorIndex: Int,
    val startEpochDay: Long = 0L
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("title", title)
        .put("day", epochDay)
        .put("color", colorIndex)
        .put("start", startEpochDay)

    companion object {
        fun fromJson(json: JSONObject): CountdownEvent {
            val id = json.optLong("id")
            val storedStart = json.optLong("start", 0L)
            return CountdownEvent(
                id = id,
                title = json.optString("title"),
                epochDay = json.optLong("day"),
                colorIndex = json.optInt("color"),
                // Events saved before this field existed used the creation
                // timestamp as their id, so it still tells us the start day.
                startEpochDay = if (storedStart > 0L) storedStart else startDayFromId(id)
            )
        }

        private fun startDayFromId(id: Long): Long = runCatching {
            Instant.ofEpochMilli(id)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
                .toEpochDay()
        }.getOrDefault(LocalDate.now().toEpochDay())
    }
}
