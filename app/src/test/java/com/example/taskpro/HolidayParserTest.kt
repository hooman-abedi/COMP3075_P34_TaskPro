package com.example.taskpro

import com.example.taskpro.data.HolidayParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class HolidayParserTest {
    // Shortened example of a Nager.Date response.
    private val json = """
        [
          {"date":"2026-12-25","localName":"Christmas Day","name":"Christmas Day","countryCode":"CA",
           "global":true,"counties":null,"types":["Public"]},
          {"date":"2026-08-03","localName":"Civic Holiday","name":"Civic Holiday","countryCode":"CA",
           "global":false,"counties":["CA-ON","CA-NT"],"types":["Public"]},
          {"date":"2026-08-03","localName":"British Columbia Day","name":"British Columbia Day","countryCode":"CA",
           "global":false,"counties":["CA-BC"],"types":["Public"]},
          {"date":"2026-01-01","localName":"New Year's Day","name":"New Year's Day","countryCode":"CA",
           "global":true,"counties":null,"types":["Public"]}
        ]
    """.trimIndent()

    @Test
    fun keepsNationalAndOntarioHolidaysOnly() {
        val holidays = HolidayParser.parse(json, "CA-ON")
        assertEquals(listOf("New Year's Day", "Civic Holiday", "Christmas Day"), holidays.map { it.name })
        assertTrue(holidays.none { it.name == "British Columbia Day" })
    }

    @Test
    fun holidaysAreSortedByDate() {
        val dates = HolidayParser.parse(json, "CA-ON").map { it.date }
        assertEquals(dates.sorted(), dates)
        assertEquals(LocalDate.of(2026, 1, 1), dates.first())
    }

    @Test
    fun otherProvinceGetsItsOwnHoliday() {
        val names = HolidayParser.parse(json, "CA-BC").map { it.name }
        assertTrue("British Columbia Day" in names)
        assertTrue("Civic Holiday" !in names)
    }
}
