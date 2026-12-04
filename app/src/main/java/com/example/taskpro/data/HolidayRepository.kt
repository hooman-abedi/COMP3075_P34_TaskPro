package com.example.taskpro.data

import android.content.Context
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

/**
 * Loads Canadian public holidays from the free Nager.Date web API (no API key needed).
 * The last successful response for each year is cached so the calendar still shows holidays offline.
 */
class HolidayRepository(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences("taskpro_holidays", Context.MODE_PRIVATE)

    /** Never throws: falls back to the cached copy, or an empty failed result. */
    suspend fun getHolidays(year: Int): HolidayResult = withContext(Dispatchers.IO) {
        try {
            val json = download(year)
            val holidays = HolidayParser.parse(json, PROVINCE)
            prefs.edit().putString(cacheKey(year), json).apply()
            HolidayResult(holidays)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val cached = prefs.getString(cacheKey(year), null)
            val holidays = cached?.let { runCatching { HolidayParser.parse(it, PROVINCE) }.getOrNull() }
            if (holidays != null) HolidayResult(holidays, fromCache = true)
            else HolidayResult(emptyList(), failed = true)
        }
    }

    private fun download(year: Int): String {
        val connection = URL("$BASE_URL/$year/$COUNTRY").openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = TIMEOUT_MS
        connection.readTimeout = TIMEOUT_MS
        connection.setRequestProperty("Accept", "application/json")
        return try {
            val code = connection.responseCode
            if (code != HttpURLConnection.HTTP_OK) throw IOException("HTTP $code")
            connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    private fun cacheKey(year: Int) = "holidays_${COUNTRY}_$year"

    companion object {
        private const val BASE_URL = "https://date.nager.at/api/v3/PublicHolidays"
        const val COUNTRY = "CA"
        /** Ontario (George Brown College). Change to e.g. "CA-BC" for another province. */
        const val PROVINCE = "CA-ON"
        private const val TIMEOUT_MS = 8_000
    }
}
