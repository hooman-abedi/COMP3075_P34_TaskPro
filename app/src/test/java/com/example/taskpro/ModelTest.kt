package com.example.taskpro

import com.example.taskpro.data.Priority
import com.example.taskpro.data.ReminderOption
import com.example.taskpro.data.SampleData
import com.example.taskpro.data.Task
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ModelTest {
    @Test
    fun priorityFromLabelIgnoresCase() {
        assertEquals(Priority.HIGH, Priority.from("high"))
        assertEquals(Priority.LOW, Priority.from("Low"))
    }

    @Test
    fun unknownPriorityFallsBackToMedium() {
        assertEquals(Priority.MEDIUM, Priority.from("urgent"))
    }

    @Test
    fun reminderOptionFromMinutes() {
        assertEquals(ReminderOption.ONE_HOUR, ReminderOption.from(60))
        assertEquals(ReminderOption.NONE, ReminderOption.from(Task.NO_REMINDER))
        assertEquals(ReminderOption.NONE, ReminderOption.from(12345))
    }

    @Test
    fun sampleDataHasUniqueCoursesWithTasks() {
        val sample = SampleData.build()
        assertEquals(3, sample.size)
        assertEquals(sample.size, sample.map { it.course.code }.toSet().size)
        assertTrue(sample.all { it.tasks.isNotEmpty() })
    }
}
