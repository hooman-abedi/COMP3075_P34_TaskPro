package com.example.taskpro

import com.example.taskpro.util.DateUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.LocalTime

class DateUtilsTest {
    private val hour = 60L * 60 * 1000
    private val day = 24 * hour

    @Test
    fun pastIncompleteTaskIsOverdue() {
        val now = System.currentTimeMillis()
        assertTrue(DateUtils.isOverdue(now - hour, completed = false, now = now))
    }

    @Test
    fun completedTaskIsNeverOverdue() {
        val now = System.currentTimeMillis()
        assertFalse(DateUtils.isOverdue(now - day, completed = true, now = now))
    }

    @Test
    fun dueSoonMeansWithinThreeDays() {
        val now = System.currentTimeMillis()
        assertTrue(DateUtils.isDueSoon(now + day, completed = false, now = now))
        assertFalse(DateUtils.isDueSoon(now + 5 * day, completed = false, now = now))
        assertFalse(DateUtils.isDueSoon(now - hour, completed = false, now = now))
        assertFalse(DateUtils.isDueSoon(now + hour, completed = true, now = now))
    }

    @Test
    fun localDateAndTimeRoundTrip() {
        val date = LocalDate.of(2026, 12, 11)
        val time = LocalTime.of(23, 59)
        val millis = DateUtils.toMillis(date, time)
        assertEquals(date, DateUtils.toLocalDate(millis))
        assertEquals(time, DateUtils.toLocalDateTime(millis).toLocalTime())
    }

    @Test
    fun datePickerMillisRoundTrip() {
        val date = LocalDate.of(2026, 3, 8) // daylight-saving change day
        val pickerMillis = DateUtils.localDateToPickerMillis(date)
        assertEquals(date, DateUtils.pickerMillisToLocalDate(pickerMillis))
    }

    @Test
    fun relativeLabelForTomorrow() {
        val tomorrowNoon = DateUtils.toMillis(LocalDate.now().plusDays(1), LocalTime.NOON)
        assertTrue(DateUtils.relativeLabel(tomorrowNoon).startsWith("Tomorrow"))
    }

    @Test
    fun relativeLabelForOverdueTask() {
        val lastWeek = DateUtils.toMillis(LocalDate.now().minusDays(7), LocalTime.NOON)
        assertTrue(DateUtils.relativeLabel(lastWeek).startsWith("Overdue"))
    }
}
