package de.belkis.spyhound

import android.provider.Settings
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.runComposeUiTest
import de.belkis.spyhound.setup.DeepCheckSetupSnapshot
import de.belkis.spyhound.setup.NotificationAsk
import de.belkis.spyhound.ui.SpyhoundScaffold
import de.belkis.spyhound.ui.SpyhoundTheme
import de.belkis.spyhound.ui.components.DeepCheckSetupWizard
import de.belkis.spyhound.ui.components.NOTIFICATIONS_OFF_TAG
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * The pairing code of the deep check is typed into a notification. On a Galaxy A15 the permission had been refused
 * for good: Android showed no dialog, Spyhound said nothing and the setup waited for a notification that never came.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "de-w411dp-h914dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@OptIn(ExperimentalTestApi::class)
class NotificationAskTest {
    @Test fun onlyASilentRefusalLeadsToTheSettings() {
        // Refused for good: the system answers at once, the rationale flag is off before and after.
        assertTrue(NotificationAsk.refusedWithoutDialog(granted = false, rationaleBefore = false, rationaleAfter = false, answeredAfterMillis = 40))
        // Granted: nothing to do.
        assertFalse(NotificationAsk.refusedWithoutDialog(true, false, false, 40))
        // First refusal in the dialog: the flag turns on. The person just said no; respect it.
        assertFalse(NotificationAsk.refusedWithoutDialog(false, false, true, 2_000))
        // Second refusal in the dialog: the flag was on before.
        assertFalse(NotificationAsk.refusedWithoutDialog(false, true, false, 2_000))
        // Dialog dismissed without an answer: flags unchanged, but it took a person's time.
        assertFalse(NotificationAsk.refusedWithoutDialog(false, false, false, NotificationAsk.NO_DIALOG_MILLIS))
        assertFalse(NotificationAsk.refusedWithoutDialog(false, false, false, 3_000))
        // A clock that ran backwards must not open the settings.
        assertFalse(NotificationAsk.refusedWithoutDialog(false, false, false, -5))
    }

    @Test fun settingsIntentPointsAtSpyhoundsNotifications() {
        val intent = NotificationAsk.settingsIntent("de.belkis.spyhound")
        assertEquals(Settings.ACTION_APP_NOTIFICATION_SETTINGS, intent.action)
        assertEquals("de.belkis.spyhound", intent.getStringExtra(Settings.EXTRA_APP_PACKAGE))
    }

    private val notSetUp = DeepCheckSetupSnapshot(
        shizukuInstalled = false, devOptionsEnabled = true,
        shizukuStatus = de.belkis.spyhound.shell.ShizukuShell.Status.NOT_RUNNING,
        access = de.belkis.spyhound.scan.AccessLevel.APP,
    )

    @Test fun setupWarnsAndOffersTheWayOutWhenNotificationsAreOff() = runComposeUiTest {
        var asked = 0
        setContent {
            SpyhoundTheme { SpyhoundScaffold {
                DeepCheckSetupWizard(
                    snapshot = notSetUp, onDismiss = {}, onAllowSpyhound = {}, onScanNow = {},
                    onSetupWithoutPc = {}, notificationsAllowed = false, onAllowNotifications = { asked++ },
                )
            } }
        }
        onNode(hasTestTag(NOTIFICATIONS_OFF_TAG)).assertExists()
        onNode(hasText("Benachrichtigungen sind aus")).assertExists()
        onNode(hasText("Benachrichtigungen erlauben")).performScrollTo().performClick()
        assertEquals(1, asked)
    }

    @Test fun noWarningWhenNotificationsAreAllowed() = runComposeUiTest {
        setContent {
            SpyhoundTheme { SpyhoundScaffold {
                DeepCheckSetupWizard(
                    snapshot = notSetUp, onDismiss = {}, onAllowSpyhound = {}, onScanNow = {},
                    onSetupWithoutPc = {}, notificationsAllowed = true, onAllowNotifications = {},
                )
            } }
        }
        onAllNodes(hasTestTag(NOTIFICATIONS_OFF_TAG)).assertCountEquals(0)
    }
}
