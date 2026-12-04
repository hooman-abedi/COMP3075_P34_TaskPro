package com.example.taskpro.data

import java.time.LocalDate

/** A public holiday returned by the Nager.Date API. */
data class Holiday(val date: LocalDate, val name: String)

/** Result of a holiday request: [fromCache] when offline, [failed] when nothing could be loaded. */
data class HolidayResult(
    val holidays: List<Holiday>,
    val fromCache: Boolean = false,
    val failed: Boolean = false
)
