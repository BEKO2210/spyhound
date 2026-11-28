package de.belkis.spyhound.ioc

import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * The lists are pinned inside the app, so they only get newer with a newer app. The date of that state ships as
 * a small asset; the app shows it and says calmly when it has grown old. No network is involved.
 */
object IndicatorAge {
    const val ASSET = "as_of.txt"
    const val STALE_AFTER_DAYS = 90L

    fun parse(text: String?): LocalDate? = runCatching { LocalDate.parse(text!!.trim()) }.getOrNull()

    fun isStale(asOf: LocalDate, today: LocalDate): Boolean = ChronoUnit.DAYS.between(asOf, today) > STALE_AFTER_DAYS
}
