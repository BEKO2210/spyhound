package de.belkis.spyhound.setup

import android.content.Context
import android.content.Intent
import android.provider.Settings

/**
 * Asking for the notification permission when Android no longer shows its dialog.
 *
 * After two refusals the system answers "denied" at once and shows nothing. The pairing code of the deep check is
 * typed into a notification, so that silence was a dead end: the setup waited for a notification that never came.
 */
object NotificationAsk {
    /** A person cannot answer a dialog this fast; an answer that quick means no dialog was shown. */
    const val NO_DIALOG_MILLIS = 500L

    /**
     * True when the refusal came from the system, not from the person just now: then only the settings can help.
     * A refusal typed into the dialog is respected (the rationale flag changes, or the answer took its time).
     */
    fun refusedWithoutDialog(granted: Boolean, rationaleBefore: Boolean, rationaleAfter: Boolean, answeredAfterMillis: Long): Boolean =
        !granted && !rationaleBefore && !rationaleAfter && answeredAfterMillis in 0 until NO_DIALOG_MILLIS

    fun settingsIntent(packageName: String): Intent =
        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE, packageName)

    fun openSettings(context: Context): Boolean = openExternal(context, settingsIntent(context.packageName))
}
