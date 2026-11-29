package de.belkis.spyhound

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.runComposeUiTest
import de.belkis.spyhound.ioc.IocSet
import de.belkis.spyhound.scan.AccessLevel
import de.belkis.spyhound.scan.AppAnalyzer
import de.belkis.spyhound.scan.AppRecord
import de.belkis.spyhound.scan.Report
import de.belkis.spyhound.scan.Texts
import de.belkis.spyhound.scan.TextsDe
import de.belkis.spyhound.scan.TextsEn
import de.belkis.spyhound.ui.SpyhoundScaffold
import de.belkis.spyhound.ui.SpyhoundTheme
import de.belkis.spyhound.ui.screens.ABILITY_MARKS_TAG
import de.belkis.spyhound.ui.screens.ResultScreen
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Which app may do what must be readable without opening a card: with a dozen app leads nobody opens them all.
 * The cards stay closed in this test on purpose.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@OptIn(ExperimentalTestApi::class)
class ResultAbilityMarksTest {
    private fun report(texts: Texts): Report {
        val apps = listOf(
            AppRecord(
                "com.example.listen", "Listener", installer = null,
                grantedPermissions = setOf("android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION"),
                accessibility = true,
            ),
            AppRecord("com.example.store", "Keeper", installer = "com.android.vending", deviceAdmin = true),
        )
        val check = AppAnalyzer.analyze(apps, IocSet(emptyList()), "de.belkis.spyhound", texts)
        return Report(1_793_891_990_000L, 1_793_892_000_000L, AccessLevel.APP, 100, 45, 0, listOf(check), "Example")
    }

    private fun ComposeUiTest.closedCardsNameAbilities(texts: Texts, labels: List<String>, spoken: String, expand: String) {
        setContent { SpyhoundTheme { SpyhoundScaffold { ResultScreen(report(texts), {}, {}, {}, {}, {}) } } }
        val list = onNode(hasScrollToNodeAction())
        for (label in labels) list.performScrollToNode(hasText(label))
        // Read out too, and the card is still closed.
        list.performScrollToNode(
            SemanticsMatcher("names abilities") { node ->
                node.config.getOrNull(SemanticsProperties.ContentDescription).orEmpty().any { spoken in it } &&
                    node.config.getOrNull(SemanticsProperties.StateDescription) == expand
            },
        )
        onAllNodes(hasTestTag(ABILITY_MARKS_TAG), useUnmergedTree = true).assertCountEquals(2)
    }

    @Test
    @Config(sdk = [35], qualifiers = "de-w411dp-h914dp-xxhdpi")
    fun german() = runComposeUiTest {
        closedCardsNameAbilities(
            TextsDe, listOf("Mikrofon", "Genauer Standort", "Bedienungshilfe", "Geräteadministrator"),
            "Darf: Mikrofon, Genauer Standort, Bedienungshilfe", "Aufklappen",
        )
    }

    @Test
    @Config(sdk = [35], qualifiers = "en-w411dp-h914dp-xxhdpi")
    fun english() = runComposeUiTest {
        closedCardsNameAbilities(
            TextsEn, listOf("Microphone", "Precise location", "Accessibility", "Device admin"),
            "Can: Microphone, Precise location, Accessibility", "Expand",
        )
    }

    /** A narrow phone with large text: the marks wrap instead of pushing the arrow out or being cut off. */
    @Test
    @Config(sdk = [35], qualifiers = "de-w320dp-h640dp-xhdpi")
    fun allAbilitiesFitOnASmallPhoneWithLargeText() = runComposeUiTest {
        val app = AppRecord(
            "com.example.all", "All", installer = null, grantedPermissions = AppAnalyzer.POWERS.keys,
            notificationAccess = true, accessibility = true, deviceAdmin = true, hiddenFromLauncher = true,
        )
        val check = AppAnalyzer.analyze(listOf(app), IocSet(emptyList()), "de.belkis.spyhound", TextsDe)
        val report = Report(1_793_891_990_000L, 1_793_892_000_000L, AccessLevel.APP, 100, 45, 0, listOf(check), "Example")
        setContent {
            androidx.compose.runtime.CompositionLocalProvider(
                androidx.compose.ui.platform.LocalDensity provides androidx.compose.ui.unit.Density(2f, fontScale = 2f),
            ) { SpyhoundTheme { SpyhoundScaffold { ResultScreen(report, {}, {}, {}, {}, {}) } } }
        }
        val list = onNode(hasScrollToNodeAction())
        for (label in listOf("SMS lesen", "Über anderen Apps zeichnen", "Kein Symbol im App-Menü")) {
            list.performScrollToNode(hasText(label))
            val width = onNode(hasText(label), useUnmergedTree = true).fetchSemanticsNode().let { it.boundsInRoot }
            kotlin.test.assertTrue(width.left >= 0f && width.right <= 320f * 2f, "$label leaves the screen: $width")
        }
    }
}
