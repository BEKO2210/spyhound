package de.belkis.spyhound.setup

import de.belkis.spyhound.R
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings

fun isShizukuInstalled(pm: PackageManager): Boolean =
    runCatching { pm.getPackageInfo(SHIZUKU_PACKAGE, 0); true }.getOrDefault(false)

fun isDeveloperOptionsEnabled(context: Context): Boolean =
    Settings.Global.getInt(context.contentResolver, Settings.Global.DEVELOPMENT_SETTINGS_ENABLED, 0) == 1

fun openShizukuDownload(context: Context) {
    val market = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$SHIZUKU_PACKAGE"))
    val launch = market.resolveActivity(context.packageManager)
    openExternal(
        context,
        if (launch != null) market
        else Intent(Intent.ACTION_VIEW, Uri.parse("https://shizuku.rikka.app/download/")),
    )
}

fun openShizukuApp(context: Context) {
    context.packageManager.getLaunchIntentForPackage(SHIZUKU_PACKAGE)?.let { openExternal(context, it) }
}

fun openDeviceInfoSettings(context: Context) {
    startSettingsSafely(context, Intent(Settings.ACTION_DEVICE_INFO_SETTINGS))
}

fun openDeveloperSettings(context: Context) {
    startSettingsSafely(context, Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS))
}

/** Not every device ships every settings screen; fall back to this app's details page instead of crashing. */
/**
 * Opens a screen of another app (browser, dialer, share sheet). A phone without a fitting app, a work profile or a
 * stripped system throws here; the user gets a short note instead of a closed app. Returns whether it opened.
 */
fun openExternal(context: Context, intent: Intent): Boolean = try {
    // Outside an activity the system refuses to start one without this flag.
    if (context !is android.app.Activity) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
    true
} catch (_: ActivityNotFoundException) {
    noAppNote(context)
    false
} catch (_: SecurityException) {
    noAppNote(context)
    false
}

private fun noAppNote(context: Context) {
    runCatching { android.widget.Toast.makeText(context, R.string.no_app_for_this, android.widget.Toast.LENGTH_LONG).show() }
}

fun startSettingsSafely(context: Context, intent: Intent) {
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        runCatching {
            context.startActivity(
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null)),
            )
        }
    }
}
