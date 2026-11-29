package de.belkis.spyhound.scan

import android.content.Context
import android.os.Build
import de.belkis.spyhound.collect.AppCollector
import de.belkis.spyhound.collect.DebugSwitches
import de.belkis.spyhound.collect.DeviceCollector
import de.belkis.spyhound.collect.SmsCollector
import de.belkis.spyhound.collect.StorageCollector
import de.belkis.spyhound.ioc.IocStatus
import de.belkis.spyhound.ioc.LoadedIocs
import de.belkis.spyhound.shell.ProbeOutcome
import de.belkis.spyhound.shell.CancellableShell
import de.belkis.spyhound.shell.Shell
import de.belkis.spyhound.shell.probeWithReconnect
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.job
import kotlinx.coroutines.withContext
import kotlin.coroutines.coroutineContext

data class Progress(
    val step: String,
    val detail: String,
    val fraction: Float,
    val radar: RadarProgress? = null,
)

/** Runs every check the current access level allows, and records every one it could not. */
class ScanEngine(
    private val context: Context,
    private val iocs: LoadedIocs,
    private val shell: Shell?,
    /** The built-in ADB connection was set up before, so a missing shell most likely means wireless debugging is off. */
    private val builtinAdbPaired: Boolean = false,
    /** False when the Android Keystore cannot protect the built-in ADB key, so that route does not exist. */
    private val builtinAdbKeyAvailable: Boolean = true,
) {
    private val level = shell?.level ?: AccessLevel.APP

    suspend fun run(onProgress: (Progress) -> Unit): Report = withContext(Dispatchers.IO) {
        // Cancel must stop a command that is running right now, not only the next one.
        val scanJob = coroutineContext.job
        val shell = this@ScanEngine.shell?.let { CancellableShell(it, scanJob) }
        val started = System.currentTimeMillis()
        val set = iocs.set
        val checks = ArrayList<CheckResult>()
        val oldestEvidence = linkedMapOf<String, Long>()
        val tracker = RadarTracker(deepLocked = shell == null)
        val ownPackage = context.packageName

        fun emit(step: String, detail: String, fraction: Float, sector: RadarSector) {
            // Every progress step is a cancellation point, also inside the blocking app and file loops.
            scanJob.ensureActive()
            tracker.setActive(sector)
            onProgress(tracker.progress(step, detail, fraction))
        }

        tracker.replaceSector(RadarSector.APPS, emptyList())
        emit(EngineTexts.APPS, EngineTexts.APPS_READING, 0f, RadarSector.APPS)
        val apps = AppCollector(context).collect { done, total, label ->
            tracker.appendClean(RadarSector.APPS)
            emit(EngineTexts.APPS, label, 0.45f * done / total.coerceAtLeast(1), RadarSector.APPS)
        }
        val appCheck = AppAnalyzer.analyze(apps, set, ownPackage)
        TimeRange.oldestAppInstall(apps, initialSdk())?.let { oldestEvidence[TimeRange.APPS] = it }
        checks += appCheck
        tracker.replaceSector(RadarSector.APPS, RadarMath.appStatuses(apps, appCheck, ownPackage))
        emit(EngineTexts.APPS, EngineTexts.appsDone(appCheck.examined), 0.45f, RadarSector.APPS)
        coroutineContext.ensureActive()

        emit(EngineTexts.DEVICE, EngineTexts.DEVICE_READING, 0.46f, RadarSector.DEVICE)
        var device = DeviceCollector(context).collect(apps)
        shell?.read("getprop", 4 shl 20, 30)?.let { full ->
            device = device.copy(props = device.props + DeviceCollector.parseGetprop(full))
        }
        // The deep-check shell sees the debug switches Android 17 hides from apps.
        if (shell != null) device = device.copy(
            adbEnabled = DebugSwitches.fromShell(shell, "adb_enabled") ?: device.adbEnabled,
            adbWifiEnabled = DebugSwitches.fromShell(shell, "adb_wifi_enabled") ?: device.adbWifiEnabled,
            developerOptions = DebugSwitches.fromShell(shell, "development_settings_enabled") ?: device.developerOptions,
        )
        val deviceCheck = DeviceAnalyzer.analyze(device, set, shellExpected = level == AccessLevel.SHELL)
        checks += deviceCheck
        tracker.replaceSector(RadarSector.DEVICE, RadarMath.statusesFromCheck(deviceCheck))
        emit(EngineTexts.DEVICE, EngineTexts.DEVICE_DONE, 0.48f, RadarSector.DEVICE)

        emit(EngineTexts.SMS, EngineTexts.SMS_READING, 0.5f, RadarSector.SMS)
        val messages = SmsCollector(context).collect()
        messages?.mapNotNull { it.date }?.filter { it > 0L }?.minOrNull()?.let { oldestEvidence[TimeRange.SMS] = it }
        val smsCheck = MessageAnalyzer.analyze(messages, set)
        checks += smsCheck
        if (messages != null) {
            tracker.replaceSector(RadarSector.SMS, RadarMath.smsStatuses(messages, smsCheck))
        } else {
            tracker.replaceSector(RadarSector.SMS, emptyList())
        }
        emit(EngineTexts.SMS, if (messages == null) EngineTexts.SMS_UNREADABLE else EngineTexts.smsDone(smsCheck.examined), 0.52f, RadarSector.SMS)
        coroutineContext.ensureActive()

        // A shell can be connected but dead (Shizuku restarted, stale service): then every
        // command comes back empty. Probe once and report one clear gap instead of fifteen.
        // A stale connection gets one automatic reconnect before it counts as a gap.
        val shellAlive = shell != null && probeWithReconnect(
            probe = { shell.read("echo spyhound-ok", 64, 15)?.contains("spyhound-ok") == true },
            reconnect = { shell.reconnect() },
        ) != ProbeOutcome.DEAD
        if (shell != null && shellAlive) {
            checks += shellChecks(shell, apps.map { it.packageName }.toSet(), tracker, ::emit, oldestEvidence)
        } else if (shell != null) {
            checks += storageCheck(tracker, ::emit, oldestEvidence)
            checks += CheckResult(EngineTexts.DEEP_CHECK).apply {
                if (shell.isBuiltinAdb) gap(BUILTIN_ADB_RESTART, GapFix.RESTART_BUILTIN_ADB)
                else gap(SHELL_DEAD, if (shell.level == AccessLevel.ROOT) GapFix.ROOT_RETRY else GapFix.SHIZUKU)
            }
        } else {
            checks += storageCheck(tracker, ::emit, oldestEvidence)
            checks += CheckResult(EngineTexts.DEEP_CHECK).apply {
                if (builtinAdbPaired) gap(BUILTIN_ADB_RESTART, GapFix.RESTART_BUILTIN_ADB)
                else if (!builtinAdbKeyAvailable) gap(BUILTIN_ADB_NO_KEYSTORE, GapFix.SHIZUKU)
                else gap(
                    EngineTexts.DEEP_NOT_CHECKED,
                    GapFix.SHIZUKU,
                )
            }
            emit(EngineTexts.DEEP_CHECK, EngineTexts.DEEP_NEEDS_ACCESS, 0.88f, RadarSector.DEEP)
        }
        val gapsForIocs = CheckResult(EngineTexts.INDICATORS)
        indicatorSourceGaps(iocs.status).forEach { gap -> gapsForIocs.gap(gap.detail, gap.fix, gap.kind) }
        if (gapsForIocs.gaps.isNotEmpty()) checks += gapsForIocs

        emit(EngineTexts.DONE, "", 1f, RadarSector.DEEP)
        Report(
            startedAt = started,
            finishedAt = System.currentTimeMillis(),
            access = level,
            indicatorCount = set.size,
            indicatorSources = iocs.status.available,
            indicatorSourcesMissing = iocs.status.unavailable,
            indicatorsAsOf = iocs.status.asOf?.toString(),
            checks = checks,
            device = "${Build.MANUFACTURER} ${Build.MODEL}, Android ${Build.VERSION.RELEASE} (Patch ${Build.VERSION.SECURITY_PATCH})",
            oldestEvidence = oldestEvidence,
        )
    }

    /** Android version the device shipped with, from the build properties; 0 when unreadable (unknown). */
    private fun initialSdk(): Int = runCatching {
        val p = ProcessBuilder("getprop", "ro.product.first_api_level").redirectErrorStream(true).start()
        p.inputStream.bufferedReader().use { it.readText() }.trim().toIntOrNull().also { p.waitFor() }
    }.getOrNull() ?: 0

    private fun storageCheck(
        tracker: RadarTracker,
        emit: (String, String, Float, RadarSector) -> Unit,
        oldestEvidence: MutableMap<String, Long>,
    ): List<CheckResult> {
        val storage = StorageCollector()
        if (!StorageCollector.hasAccess(context)) {
            tracker.replaceSector(RadarSector.FILES, emptyList())
            emit(EngineTexts.FILES, EngineTexts.FILES_NO_PERMISSION, 0.55f, RadarSector.FILES)
            return listOf(CheckResult(ShellAnalyzer.FILES).apply {
                gap(EngineTexts.FILES_NOT_CHECKED, GapFix.PERMISSION_FILES)
            })
        }
        tracker.replaceSector(RadarSector.FILES, emptyList())
        emit(EngineTexts.FILES, EngineTexts.FILES_SHARED, 0.55f, RadarSector.FILES)
        var hashed = 0
        val res = storage.collect {
            hashed++
            tracker.appendClean(RadarSector.FILES)
            emit(EngineTexts.FILES, it, 0.55f + 0.15f * hashed.coerceAtMost(500) / 500f, RadarSector.FILES)
        }
        res.listing.lineSequence().mapNotNull { path -> runCatching { java.io.File(path).lastModified() }.getOrNull() }
            .filter { it > 0L }.minOrNull()?.let { oldestEvidence[TimeRange.FILES] = it }
        val files = ShellAnalyzer.files(res.listing, iocs.set)
        val hashes = ShellAnalyzer.hashes(res.hashes, iocs.set)
        if (res.skippedLarge > 0) hashes.gap(EngineTexts.largeFilesSkipped(res.skippedLarge), kind = GapKind.LARGE_FILES)
        if (res.unreadable > 0) hashes.gap(EngineTexts.unreadableFiles(res.unreadable), GapFix.SHIZUKU)
        val listingPaths = res.listing.lineSequence().filter { it.startsWith("/") }.toList()
        tracker.replaceSector(RadarSector.FILES, RadarMath.filePathStatuses(listingPaths, files, hashes))
        emit(EngineTexts.FILES, EngineTexts.pathsDone(listingPaths.size), 0.72f, RadarSector.FILES)
        return listOf(files, hashes)
    }

    private fun shellChecks(
        shell: Shell,
        installed: Set<String>,
        tracker: RadarTracker,
        emit: (String, String, Float, RadarSector) -> Unit,
        oldestEvidence: MutableMap<String, Long>,
    ): List<CheckResult> {
        val out = ArrayList<CheckResult>()
        val root = shell.level == AccessLevel.ROOT
        tracker.replaceSector(RadarSector.DEEP, emptyList())

        // Order matches the step list: files first, then the deep check.
        emit(EngineTexts.FILES, EngineTexts.FILES_LISTING, 0.53f, RadarSector.FILES)
        tracker.replaceSector(RadarSector.FILES, emptyList())
        val listRoots = if (root) SHELL_FILE_ROOTS + ROOT_FILE_ROOTS else SHELL_FILE_ROOTS
        val listCmd = "find ${listRoots.joinToString(" ")} -type f 2>/dev/null"
        val listedPaths = ArrayList<String>()
        val files = ShellAnalyzer.files(
            ShellAnalyzer.LineSource { onLine ->
                shell.readLines(listCmd, 64 shl 20, 300) { line ->
                    val path = line.trim()
                    if (path.startsWith("/")) {
                        listedPaths.add(path)
                        tracker.appendClean(RadarSector.FILES)
                    }
                    onLine(line)
                }
            },
            iocs.set,
        )
        out += files
        tracker.replaceSector(RadarSector.FILES, RadarMath.filePathStatuses(listedPaths, files))

        emit(EngineTexts.HASHES, EngineTexts.HASHES_RUNNING, 0.6f, RadarSector.FILES)
        val hashRoots = if (root) SHELL_HASH_ROOTS + ROOT_HASH_ROOTS else SHELL_HASH_ROOTS
        val exec = if (root) " -o -perm -u+x" else ""
        val names = StorageCollector.CANDIDATES.joinToString(" -o ") { "-iname '*.$it'" }
        val hashCmd = "find ${hashRoots.joinToString(" ")} -type f -size -122880k \\( $names$exec \\) -exec sha256sum {} + 2>/dev/null"
        val hashes = ShellAnalyzer.hashes(ShellAnalyzer.LineSource { shell.readLines(hashCmd, 64 shl 20, 900, it) }, iocs.set)
        out += hashes
        tracker.appendSector(RadarSector.FILES, RadarMath.statusesFromCheck(hashes))

        emit(EngineTexts.PROCESSES, EngineTexts.PROCESSES_READING, 0.66f, RadarSector.DEEP)
        val processes = ShellAnalyzer.processes(shell.read("ps -A -o NAME", 4 shl 20, 30).orEmpty(), iocs.set)
        out += processes
        tracker.appendSector(RadarSector.DEEP, RadarMath.statusesFromCheck(processes))

        emit(EngineTexts.PACKAGES, EngineTexts.PACKAGES_READING, 0.69f, RadarSector.DEEP)
        val packages = ShellAnalyzer.packages(
            shell.read("pm list packages -u -i", 4 shl 20, 60).orEmpty(),
            installed,
            iocs.set,
        )
        out += packages
        tracker.appendSector(RadarSector.DEEP, RadarMath.statusesFromCheck(packages))

        val logCommands = LOG_COMMANDS + if (root) ROOT_LOG_COMMANDS else emptyList()
        var oldestLog: Long? = null
        val logSources = logCommands.mapIndexed { i, (label, cmd) ->
            label to ShellAnalyzer.LineSource { onLine ->
                val fraction = 0.72f + 0.17f * i / logCommands.size.coerceAtLeast(1)
                LogSource.read(shell, label, cmd, { line ->
                    if (label == "logcat") TimeRange.logcatTimestamp(line, System.currentTimeMillis())?.let { t -> oldestLog = minOf(oldestLog ?: t, t) }
                    onLine(line)
                }, onProgress = { detail -> emit(EngineTexts.LOGS, detail, fraction, RadarSector.DEEP) })
            }
        }
        val logs = ShellAnalyzer.logs(logSources, iocs.set, installed)
        // No extra gap here: the time-range warning on the result already covers short logs.
        out += logs
        oldestLog?.let { oldestEvidence[TimeRange.LOGS] = it }
        tracker.appendSector(RadarSector.DEEP, RadarMath.statusesFromCheck(logs))

        if (!root) {
            out += CheckResult(EngineTexts.ROOT_CHECK).apply {
                gap(EngineTexts.ROOT_NOT_CHECKED, GapFix.ROOT)
            }
        }
        emit(EngineTexts.DEEP_CHECK, EngineTexts.DEEP_DONE, 0.9f, RadarSector.DEEP)
        return out
    }

    companion object {
        internal fun indicatorSourceGaps(status: IocStatus): List<Gap> =
            CheckResult(EngineTexts.INDICATORS).apply {
                status.missing.takeIf { it.isNotEmpty() }?.let { sources ->
                    val detail = if (sources.size == 1) {
                        "1 Indikator-Quelle ist noch nicht geladen (${sources.single().name})."
                    } else {
                        "${sources.size} Indikator-Quellen sind noch nicht geladen (${sources.joinToString { it.name }})."
                    }
                    gap(detail, GapFix.UPDATE_INDICATORS)
                }
                status.outdated.takeIf { it.isNotEmpty() }?.let { sources ->
                    val detail = if (sources.size == 1) {
                        "1 Indikator-Quelle ist veraltet und wurde nicht benutzt (${sources.single().name})."
                    } else {
                        "${sources.size} Indikator-Quellen sind veraltet und wurden nicht benutzt (${sources.joinToString { it.name }})."
                    }
                    gap(detail, GapFix.UPDATE_INDICATORS)
                }
                status.corrupt.takeIf { it.isNotEmpty() }?.let { sources ->
                    val detail = if (sources.size == 1) {
                        "1 Indikator-Quelle ist beschädigt und wurde nicht benutzt (${sources.single().name})."
                    } else {
                        "${sources.size} Indikator-Quellen sind beschädigt und wurden nicht benutzt (${sources.joinToString { it.name }})."
                    }
                    gap(detail, GapFix.UPDATE_INDICATORS)
                }
            }.gaps

        // Says only what the app knows: its connection is gone. Whether wireless debugging is on right now is not known here.
        const val BUILTIN_ADB_RESTART = "Die Tiefenprüfung lief nicht: Die eingebaute Verbindung ist getrennt (z. B. nach einem Neustart des Telefons " +
            "oder weil das Debugging über WLAN aus war). „Debugging über WLAN“ einschalten, die tiefe Prüfung in Spyhound neu starten und noch einmal prüfen."
        const val BUILTIN_ADB_NO_KEYSTORE = "Die eingebaute Tiefenprüfung ist auf diesem Telefon nicht verfügbar: Der Android-Schlüsselspeicher kann den Verbindungsschlüssel nicht schützen, ungeschützt speichert Spyhound ihn nicht. " +
            "Laufende Prozesse, Systemprotokolle und App-Daten wurden nicht geprüft. Shizuku oder Root gehen weiterhin."
        const val SHELL_DEAD = "Die Tiefenprüfung lief nicht: Shizuku bzw. Root ist verbunden, antwortet aber nicht. " +
            "Shizuku neu starten (oder Root erneut erlauben) und noch einmal prüfen."

        val LOG_COMMANDS = listOf(
            "logcat" to "logcat -d -b all -v threadtime",
            "dumpsys package" to "dumpsys package",
            "dumpsys accessibility" to "dumpsys accessibility",
            "dumpsys notification" to "dumpsys notification --noredact",
            "dumpsys usagestats" to "dumpsys usagestats",
            "dumpsys batterystats" to "dumpsys batterystats --history",
            "dumpsys connectivity" to "dumpsys connectivity",
            "dumpsys dropbox" to "dumpsys dropbox --print",
            "dumpsys appops" to "dumpsys appops",
            "dumpsys dbinfo" to "dumpsys dbinfo",
        )
        val ROOT_LOG_COMMANDS = listOf(
            "Absturzberichte" to "cat /data/tombstones/* 2>/dev/null",
            "packages.xml" to "cat /data/system/packages.xml 2>/dev/null",
        )
        val SHELL_FILE_ROOTS = listOf("/sdcard/", "/data/local/tmp/")
        val ROOT_FILE_ROOTS = listOf("/data/data/", "/data/user_de/", "/data/system/", "/data/misc/", "/data/adb/", "/data/local/", "/system/", "/vendor/")
        val SHELL_HASH_ROOTS = listOf("/data/local/tmp/", "/sdcard/")
        val ROOT_HASH_ROOTS = listOf("/data/data/", "/data/app/", "/data/adb/", "/data/local/")
    }
}

/**
 * Every text the scan flow writes itself: step names, step details, check ids and its own gaps. They live in one
 * place so the English coverage test reads the real strings instead of a hand-made copy.
 */
internal object EngineTexts {
    const val APPS = "Apps"
    const val APPS_READING = "Installierte Apps werden gelesen …"
    const val DEVICE = "Gerät"
    const val DEVICE_READING = "Einstellungen und Systemeigenschaften …"
    const val DEVICE_DONE = "Gerät ausgewertet"
    const val SMS = "SMS"
    const val SMS_READING = "Links in Nachrichten …"
    const val SMS_UNREADABLE = "SMS nicht lesbar"
    const val DEEP_CHECK = "Tiefenprüfung"
    const val DEEP_NEEDS_ACCESS = "Nur mit Shizuku oder Root"
    const val DEEP_DONE = "Tiefenprüfung ausgewertet"
    const val DEEP_NOT_CHECKED = "Laufende Prozesse, Systemprotokolle (logcat, dumpsys), gelöschte Apps und Dateien außerhalb des " +
        "gemeinsamen Speichers wurden nicht geprüft. Dafür braucht es Shizuku (ohne Root) oder Root."
    const val ROOT_CHECK = "Root-Prüfung"
    const val ROOT_NOT_CHECKED = "App-Datenordner (/data/data), Absturzberichte (/data/tombstones) und Systemdateien wurden nicht geprüft. Dafür braucht es Root."
    const val INDICATORS = "Indikatoren"
    const val DONE = "Fertig"
    const val FILES = "Dateien"
    const val FILES_NO_PERMISSION = "Keine Berechtigung"
    const val FILES_SHARED = "Gemeinsamer Speicher …"
    const val FILES_LISTING = "Dateiliste …"
    const val FILES_NOT_CHECKED = "Dateien im Speicher (Downloads, Messenger-Anhänge) wurden nicht geprüft: Die Berechtigung „Zugriff auf alle Dateien“ fehlt."
    const val HASHES = "Fingerabdrücke"
    const val HASHES_RUNNING = "Programmdateien werden gehasht …"
    const val PROCESSES = "Prozesse"
    const val PROCESSES_READING = "Laufende Prozesse …"
    const val PACKAGES = "Pakete"
    const val PACKAGES_READING = "Alle Pakete, auch gelöschte …"
    const val LOGS = "Systemprotokolle"

    fun appsDone(count: Int) = "$count Apps ausgewertet"
    fun smsDone(count: Int) = "$count Nachrichten"
    fun pathsDone(count: Int) = "$count Pfade ausgewertet"
    fun largeFilesSkipped(count: Int) = "$count Datei(en) über 120 MB wurden nicht mit den Fingerabdrücken verglichen."
    fun unreadableFiles(count: Int) = "$count Datei(en) oder Ordner waren nicht lesbar (z. B. Android/data)."
}
