package de.belkis.spyhound

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.runComposeUiTest
import androidx.test.core.app.ApplicationProvider
import de.belkis.spyhound.ioc.Category
import de.belkis.spyhound.ioc.Indicator
import de.belkis.spyhound.ioc.IocType
import de.belkis.spyhound.scan.AccessLevel
import de.belkis.spyhound.scan.CheckResult
import de.belkis.spyhound.scan.ForensicTraces
import de.belkis.spyhound.scan.Gap
import de.belkis.spyhound.scan.GapFix
import de.belkis.spyhound.scan.GapKind
import de.belkis.spyhound.scan.Lead
import de.belkis.spyhound.scan.LeadKind
import de.belkis.spyhound.scan.Report
import de.belkis.spyhound.scan.ReportHandoff
import de.belkis.spyhound.scan.ReportText
import de.belkis.spyhound.scan.Texts
import de.belkis.spyhound.scan.TextsDe
import de.belkis.spyhound.scan.TextsEn
import de.belkis.spyhound.scan.guidanceFor
import de.belkis.spyhound.scan.localized
import de.belkis.spyhound.ui.SpyhoundScaffold
import de.belkis.spyhound.ui.SpyhoundTheme
import de.belkis.spyhound.ui.screens.ResultScreen
import de.belkis.spyhound.ui.screens.guidanceStringId
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.assertTrue

/**
 * Renders the result with one card of every kind the scan can produce and opens each of them. The demo report and
 * the screenshots show three cards; a missing text for a rare kind closed the app on a real phone (0.3.16).
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@OptIn(ExperimentalTestApi::class)
class ResultScreenAllKindsTest {
    private fun report(): Report {
        val check = CheckResult("Apps").apply {
            ran = true
            examined = 1
            for (type in IocType.entries) for (category in Category.entries) {
                hit("com.example.app", "detail", Indicator("value-$type-$category", type, category, "family", "source"))
            }
            for (source in listOf(ForensicTraces.SOURCE_AMNESTY_CELLEBRITE, ForensicTraces.SOURCE_GOOGLE_VARISTON)) {
                hit("/data/local/tmp/x", "detail", Indicator("v-$source", IocType.FILE_PATH, Category.MERCENARY, "family", source))
            }
            for (kind in LeadKind.entries) lead("com.example.app", "detail $kind", "why", kind)
            for (fix in GapFix.entries.filter { it != GapFix.NONE }) gap("gap $fix.", fix)
            for (kind in GapKind.entries) gap("gap $kind.", GapFix.NONE, kind)
        }
        return Report(1_793_891_990_000L, 1_793_892_000_000L, AccessLevel.SHELL, 100, 45, 1, listOf(check), "Example")
    }

    private fun expectedKeys(report: Report): Set<String> =
        (report.findings.map { guidanceFor(it) } + report.leads.map { guidanceFor(it) } + report.gaps.map { guidanceFor(it) })
            .flatMap { listOf(it.meaningKey, it.stepsKey) }.toSet()

    private fun ComposeUiTest.renderAndOpenEverything(texts: Texts, expandLabel: String) {
        val report = report().localized(texts)
        val fixes = ArrayList<GapFix>()
        setContent { SpyhoundTheme { SpyhoundScaffold { ResultScreen(report, {}, {}, { fixes += it }, {}, {}) } } }
        val list = onNode(hasScrollToNodeAction())
        val collapsed = SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, expandLabel)
        var opened = 0
        var index = 0
        while (index < 400) {
            if (runCatching { list.performScrollToIndex(index) }.isFailure) break
            // Opening a card grows it, so the same index can show the next collapsed card; look again before moving on.
            var guard = 0
            while (onAllNodes(collapsed).fetchSemanticsNodes().isNotEmpty() && guard++ < 20) {
                onAllNodes(collapsed).onFirst().performClick()
                waitForIdle()
                opened++
            }
            index++
        }
        val cards = report.findings.size + report.leads.size + report.gaps.size
        assertTrue(opened >= cards, "opened $opened of $cards cards")
        val context = AppLanguageContext.of(texts)
        for (key in expectedKeys(report)) {
            if (key.endsWith("_steps")) continue // steps are styled text; the meaning proves the lookup for the pair
            list.performScrollToNode(hasText(context.getString(guidanceStringId(key))))
        }
    }

    @Test
    @Config(sdk = [35], qualifiers = "de-w411dp-h914dp-xxhdpi")
    fun everyKindRendersAndOpensInGerman() = runComposeUiTest { renderAndOpenEverything(TextsDe, "Aufklappen") }

    @Test
    @Config(sdk = [35], qualifiers = "en-w411dp-h914dp-xxhdpi")
    fun everyKindRendersAndOpensInEnglish() = runComposeUiTest { renderAndOpenEverything(TextsEn, "Expand") }

    @Test
    fun everyKindGoesThroughBothTextReports() {
        for (texts in listOf(TextsDe, TextsEn)) {
            assertTrue(ReportText.render(report(), "0.0.0", texts).isNotBlank())
            assertTrue(ReportHandoff.render(report(), "0.0.0").isNotBlank())
        }
    }
}

private object AppLanguageContext {
    fun of(texts: Texts): android.content.Context = ApplicationProvider.getApplicationContext()
}
