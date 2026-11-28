package de.belkis.spyhound

import android.app.Application
import android.content.Intent
import android.net.Uri
import androidx.test.core.app.ApplicationProvider
import de.belkis.spyhound.setup.openExternal
import de.belkis.spyhound.setup.openShizukuDownload
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowToast
import kotlin.test.assertEquals
import kotlin.test.assertFalse

/** A phone without a browser, dialer or file picker must get a note, not a closed app. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "en")
class OpenExternalTest {
    private val app: Application = ApplicationProvider.getApplicationContext()

    @Test
    fun aMissingAppGivesANoteInsteadOfACrash() {
        shadowOf(app).checkActivities(true) // nothing is installed that could handle the intent
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://example.org/")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        assertFalse(openExternal(app, intent))
        assertEquals("No app on this phone can open this.", ShadowToast.getTextOfLatestToast())
    }

    @Test
    fun theShizukuDownloadLinkSurvivesAPhoneWithoutStoreAndBrowser() {
        shadowOf(app).checkActivities(true)
        openShizukuDownload(app) // must not throw
    }
}
