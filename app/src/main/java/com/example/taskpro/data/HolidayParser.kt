package com.example.taskpro.data

import org.json.JSONArray
import java.time.LocalDate

/**
 * Turns the Nager.Date JSON response into [Holiday] objects.
 * Keeps national holidays ("global": true) and holidays of the given province (e.g. "CA-ON").
 */
object HolidayParser {
    fun parse(json: String, province: String): List<Holiday> {
        val array = JSONArray(json)
        val result = mutableListOf<Holiday>()
        for (i in 0 until array.length()) {
            val item = array.getJSONObject(i)
            val isNational = item.optBoolean("global", true)
            val counties = item.optJSONArray("counties")
            var inProvince = false
            if (counties != null) {
                for (j in 0 until counties.length()) {
                    if (counties.optString(j) == province) inProvince = true
                }
            }
            if (!isNational && !inProvince) continue

            val date = LocalDate.parse(item.getString("date"))
            val name = item.optString("name").ifBlank { item.optString("localName") }
            result.add(Holiday(date, name))
        }
        return result.distinctBy { it.date to it.name }.sortedBy { it.date }
    }
}
