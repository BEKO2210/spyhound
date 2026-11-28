package de.belkis.spyhound

import de.belkis.spyhound.ioc.Category
import de.belkis.spyhound.ioc.FeedCatalog
import de.belkis.spyhound.scan.AppAnalyzer
import de.belkis.spyhound.scan.CheckResult
import de.belkis.spyhound.scan.DeviceAnalyzer
import de.belkis.spyhound.scan.EngineTexts
import de.belkis.spyhound.scan.GapKind
import de.belkis.spyhound.scan.LeadKind
import de.belkis.spyhound.scan.MalwareCoverage
import de.belkis.spyhound.scan.MessageAnalyzer
import de.belkis.spyhound.scan.RadarMath
import de.belkis.spyhound.scan.Report
import de.belkis.spyhound.scan.AccessLevel
import de.belkis.spyhound.scan.ShellAnalyzer
import de.belkis.spyhound.ui.info.REPO_LICENSES
import de.belkis.spyhound.ui.info.sourceGroupTitleRes
import de.belkis.spyhound.ui.screens.HistoryPlaceholders
import de.belkis.spyhound.ui.screens.fillOmitted
import org.junit.Test
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull

/**
 * Hand-written tables with a quiet fallback. A new source or check would not crash; it would show a raw id, the
 * wrong licence line or no radar sector. These tests run every real value through each table.
 */
class LookupTablesTest {
    private val catalog = FeedCatalog.parse(File("src/main/assets/iocs/sources.json").readText())

    @Test
    fun everySourceRepositoryHasATitleAndALicenceLine() {
        for (repo in catalog.map { it.repo }.distinct()) {
            assertNotNull(sourceGroupTitleRes(repo), "no title for $repo")
            assertNotNull(REPO_LICENSES[repo], "no licence line for $repo")
        }
    }

    @Test
    fun everyMalwareSourceHasAReadableName() {
        for (source in catalog.filter { it.category == Category.MALWARE }) {
            assertNotEquals(source.id, MalwareCoverage.sourceName(source.id), "raw id would be shown for ${source.id}")
        }
    }

    @Test
    fun everyCheckOfTheScanHasARadarSector() {
        val withSector = listOf(
            AppAnalyzer.NAME, DeviceAnalyzer.NAME, MessageAnalyzer.NAME, ShellAnalyzer.PROCESSES, ShellAnalyzer.PACKAGES,
            ShellAnalyzer.LOGS, ShellAnalyzer.FILES, ShellAnalyzer.HASHES, EngineTexts.DEEP_CHECK, EngineTexts.ROOT_CHECK,
        )
        for (id in withSector) assertNotNull(RadarMath.sectorForCheck(id), "no radar sector for check $id")
        // The indicator-source check is about the lists, not about a part of the phone.
        assertEquals(null, RadarMath.sectorForCheck(EngineTexts.INDICATORS))
    }

    @Test
    fun emptiedHistoryEntriesStayDistinguishable() {
        val check = CheckResult("Laufende Prozesse").apply {
            gap("", kind = GapKind.READ_FAILED)
            gap("", kind = GapKind.READ_FAILED)
            gap("", kind = GapKind.BUGREPORT_PART)
            gap("kept.")
            lead("", "", "", LeadKind.OTHER)
            lead("", "", "", LeadKind.OTHER)
        }
        val report = Report(0, 1, AccessLevel.SHELL, 1, 1, 0, listOf(check), "x")
        report.fillOmitted(HistoryPlaceholders("omitted", "unreadable", "report part", "lead"))
        assertEquals(listOf("unreadable (1)", "unreadable (2)", "report part", "kept."), check.gaps.map { it.detail })
        assertEquals(listOf("lead (1)", "lead (2)"), check.leads.map { it.where })
        assertEquals(check.gaps.size, check.gaps.map { it.detail }.toSet().size)
    }
}
