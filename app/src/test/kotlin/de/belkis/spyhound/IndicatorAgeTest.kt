package de.belkis.spyhound

import de.belkis.spyhound.ioc.AppRelease
import de.belkis.spyhound.ioc.IndicatorAge
import de.belkis.spyhound.scan.AccessLevel
import de.belkis.spyhound.scan.Report
import de.belkis.spyhound.scan.ReportText
import de.belkis.spyhound.scan.TextsEn
import de.belkis.spyhound.ui.screens.formatListDate
import org.junit.Test
import java.io.File
import java.time.LocalDate
import java.util.Locale
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class IndicatorAgeTest {
    private val shipped = IndicatorAge.parse(File("src/main/assets/iocs/${IndicatorAge.ASSET}").readText())

    @Test
    fun theShippedDateIsReadable() {
        assertNotNull(shipped)
    }

    @Test
    fun theShippedDateIsNotOlderThanTheNewestPinnedList() {
        // Forgetting to move the date after a list update would make the app call fresh lists old, or old ones fresh.
        val header = File("../data/malwarebazaar/android.tsv").useLines { lines -> lines.first { it.startsWith("# fetched_at:") } }
        val fetched = LocalDate.parse(header.substringAfter("fetched_at:").trim().take(10))
        assertFalse(shipped!!.isBefore(fetched), "as_of.txt says $shipped, the MalwareBazaar list was fetched $fetched")
    }

    @Test
    fun staleOnlyAfterNinetyDays() {
        val asOf = LocalDate.of(2026, 11, 28)
        assertFalse(IndicatorAge.isStale(asOf, asOf))
        assertFalse(IndicatorAge.isStale(asOf, asOf.plusDays(90)))
        assertTrue(IndicatorAge.isStale(asOf, asOf.plusDays(91)))
        assertFalse(IndicatorAge.isStale(asOf, asOf.minusDays(400))) // a wrong phone clock must not raise the hint
    }

    @Test
    fun unreadableDatesAreUnknownNotAnError() {
        assertNull(IndicatorAge.parse(null))
        assertNull(IndicatorAge.parse("soon"))
        assertNull(formatListDate("28.11.2026", Locale.GERMAN))
    }

    @Test
    fun theDateIsShownInTheLanguageOfTheApp() {
        assertEquals("28.11.2026", formatListDate("2026-11-28", Locale.GERMAN))
        assertEquals("Nov 28, 2026", formatListDate("2026-11-28", Locale.ENGLISH))
    }

    @Test
    fun theReportSaysHowOldItsListsWere() {
        val report = Report(0, 1000, AccessLevel.APP, 10, 2, 0, emptyList(), "Example", indicatorsAsOf = "2026-11-28")
        assertTrue(ReportText.render(report, "0.0.0").contains("Stand der Listen: 2026-11-28"))
        assertTrue(ReportText.render(report, "0.0.0", TextsEn).contains("Lists as of: 2026-11-28"))
        assertFalse(ReportText.render(report.copy(indicatorsAsOf = null), "0.0.0").contains("Stand der Listen"))
    }

    @Test
    fun aKnownUpdateSurvivesAFailedCheckAndEndsWhenInstalled() {
        assertEquals("0.3.19", AppRelease.remembered(fetched = "0.3.19", stored = null, installed = "0.3.18"))
        assertEquals("0.3.19", AppRelease.remembered(fetched = null, stored = "0.3.19", installed = "0.3.18")) // no network
        assertNull(AppRelease.remembered(fetched = null, stored = "0.3.19", installed = "0.3.19")) // updated meanwhile
        assertNull(AppRelease.remembered(fetched = "0.3.18", stored = "0.3.19", installed = "0.3.18")) // release withdrawn
        assertNull(AppRelease.remembered(fetched = null, stored = null, installed = "0.3.18"))
    }
}
