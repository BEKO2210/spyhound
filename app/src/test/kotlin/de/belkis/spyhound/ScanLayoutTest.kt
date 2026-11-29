package de.belkis.spyhound

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.runComposeUiTest
import de.belkis.spyhound.scan.Progress
import de.belkis.spyhound.scan.RadarLegendCounts
import de.belkis.spyhound.scan.RadarProgress
import de.belkis.spyhound.scan.RadarSector
import de.belkis.spyhound.scan.SectorRadarData
import de.belkis.spyhound.ui.SpyhoundScaffold
import de.belkis.spyhound.ui.SpyhoundTheme
import de.belkis.spyhound.ui.screens.ScanScreen
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.math.abs
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * All five scan steps must be readable on every phone. On a Galaxy A15 the fixed-size radar squeezed the rows and
 * pushed the last step under the cancel button; the screenshots are taken on a taller screen and did not show it.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@OptIn(ExperimentalTestApi::class)
class ScanLayoutTest {
    private val steps = listOf("Apps, erledigt", "Gerät, wird geprüft", "SMS, wartet", "Dateien, wartet", "Tiefenprüfung, wartet")

    private fun described(text: String) = SemanticsMatcher("described '$text'") { node ->
        node.config.getOrNull(SemanticsProperties.ContentDescription).orEmpty().any { it == text }
    }

    private fun ComposeUiTest.stepsFit(rowDp: Float) {
        mainClock.autoAdvance = false
        setContent {
            SpyhoundTheme {
                SpyhoundScaffold {
                    ScanScreen(
                        progress = Progress(
                            step = "Gerät", detail = "com.example.app", fraction = 0.45f,
                            radar = RadarProgress(
                                activeSector = RadarSector.DEVICE,
                                sectors = RadarSector.entries.map { SectorRadarData(it, examined = 0, blips = emptyList()) },
                                legend = RadarLegendCounts(clean = 20, lead = 1, finding = 0),
                            ),
                        ),
                        onCancel = {},
                    )
                }
            }
        }
        mainClock.advanceTimeBy(2_000)
        val density = onNode(hasText("Abbrechen")).fetchSemanticsNode().layoutInfo.density.density
        val cancelTop = onNode(hasText("Abbrechen")).fetchSemanticsNode().boundsInRoot.top
        var previousBottom = onNode(described("Radar dieser Prüfung")).fetchSemanticsNode().boundsInRoot.bottom
        for (step in steps) {
            val bounds = onNode(described(step)).fetchSemanticsNode().boundsInRoot
            assertTrue(abs(bounds.height - rowDp * density) <= 1.5f, "$step is ${bounds.height / density} dp high, not $rowDp")
            assertTrue(bounds.top >= previousBottom - 0.5f, "$step overlaps what is above it")
            assertTrue(bounds.bottom <= cancelTop + 0.5f, "$step reaches under the cancel button")
            previousBottom = bounds.bottom
        }
        val radar = onNode(described("Radar dieser Prüfung")).fetchSemanticsNode().boundsInRoot
        assertEquals(radar.width, radar.height, 1.5f)
        assertTrue(radar.width / density >= 96f, "radar shrank to ${radar.width / density} dp")
    }

    /** Galaxy A15 minus its system bars. */
    @Test
    @Config(sdk = [35], qualifiers = "de-w384dp-h760dp-xxhdpi")
    fun galaxyA15() = runComposeUiTest { stepsFit(48f) }

    @Test
    @Config(sdk = [35], qualifiers = "de-w411dp-h914dp-xxhdpi")
    fun tallPhoneKeepsTheFullRadar() = runComposeUiTest {
        stepsFit(48f)
        val radar = onNode(described("Radar dieser Prüfung")).fetchSemanticsNode()
        assertEquals(260f, radar.boundsInRoot.width / radar.layoutInfo.density.density, 1f)
    }

    @Test
    @Config(sdk = [35], qualifiers = "de-w360dp-h640dp-xhdpi")
    fun smallPhoneUsesTighterRows() = runComposeUiTest { stepsFit(36f) }
}
