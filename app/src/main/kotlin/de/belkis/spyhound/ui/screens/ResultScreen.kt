package de.belkis.spyhound.ui.screens

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import de.belkis.spyhound.setup.startSettingsSafely
import de.belkis.spyhound.R
import de.belkis.spyhound.scan.AccessLevel
import de.belkis.spyhound.scan.Finding
import de.belkis.spyhound.scan.Gap
import de.belkis.spyhound.scan.MessageAnalyzer
import de.belkis.spyhound.scan.ShellAnalyzer
import de.belkis.spyhound.scan.GapFix
import de.belkis.spyhound.scan.Guidance
import de.belkis.spyhound.scan.GuidanceAction
import de.belkis.spyhound.scan.Lead
import de.belkis.spyhound.scan.LeadAbilities
import de.belkis.spyhound.scan.Report
import de.belkis.spyhound.scan.TimeRange
import de.belkis.spyhound.scan.Verdict
import de.belkis.spyhound.scan.guidanceFor
import de.belkis.spyhound.ui.SpyColors
import de.belkis.spyhound.ui.SpyTypographyExtras
import de.belkis.spyhound.ui.components.CardFeedbackLine
import de.belkis.spyhound.ui.components.emphasizeLabels
import de.belkis.spyhound.ui.components.ScrollEdge
import de.belkis.spyhound.ui.components.SectionHeader
import de.belkis.spyhound.ui.components.SpyButton
import de.belkis.spyhound.ui.components.SpySurface
import de.belkis.spyhound.ui.components.StatusItem
import de.belkis.spyhound.ui.components.StatusStrip
import de.belkis.spyhound.ui.components.StatusKind
import de.belkis.spyhound.ui.components.StatusState
import de.belkis.spyhound.ui.design.SpyHaptics
import de.belkis.spyhound.ui.design.SpyMotion
import de.belkis.spyhound.ui.design.SpySpacing
import de.belkis.spyhound.ui.design.SpyTypeScale
import de.belkis.spyhound.ui.design.countUp
import de.belkis.spyhound.ui.formatCount
import de.belkis.spyhound.ui.UpdateOutcome
import de.belkis.spyhound.ui.joinAccessibilitySentenceParts
import de.belkis.spyhound.ui.design.rememberReducedMotion
import de.belkis.spyhound.ui.design.staggeredAppear

@Composable
fun ResultScreen(
    report: Report,
    onShare: () -> Unit,
    onRescan: () -> Unit,
    onGapFix: (GapFix) -> Unit,
    onBugreport: () -> Unit,
    onHelp: () -> Unit,
    heroSymbolModifier: Modifier = Modifier,
    header: (@Composable () -> Unit)? = null,
    /** When set, "Share report" first asks: the full report, or the short summary for another app. */
    onShareSummary: (() -> Unit)? = null,
    /** Name of the list being loaded while "load sources" runs, and the outcome afterwards. */
    sourcesUpdating: String? = null,
    sourcesOutcome: UpdateOutcome? = null,
) = CompositionLocalProvider(LocalSourcesUpdate provides SourcesUpdate(sourcesUpdating, sourcesOutcome)) {
    var shareChoice by remember { mutableStateOf(false) }
    if (shareChoice && onShareSummary != null) ShareChoiceDialog(
        onFull = { shareChoice = false; onShare() },
        onSummary = { shareChoice = false; onShareSummary() },
        onDismiss = { shareChoice = false },
    )
    val readOnly = LocalHistoricalResult.current
    val tablet = LocalConfiguration.current.screenWidthDp >= 600
    val listState = rememberLazyListState()
    val scrolled by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 0 } }
    val examined = report.checks.sumOf { it.examined }
    val context = LocalContext.current
    val view = LocalView.current
    val haptics = remember(context) { SpyHaptics(context) }
    LaunchedEffect(report.startedAt, report.finishedAt) {
        if (!readOnly && report.findings.isNotEmpty()) haptics.alert(view)
    }
    Column(Modifier.fillMaxSize()) {
        header?.invoke()
        if (tablet) {
            Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(SpySpacing.Section)) {
                ResultSummary(report, examined, Modifier.weight(1f), onGapFix, heroSymbolModifier)
                Column(Modifier.weight(1f)) {
                    ScrollEdge(scrolled)
                    ResultList(report, listState, onGapFix, onHelp, Modifier.weight(1f))
                }
            }
        } else {
            val reduced = rememberReducedMotion()
            ResultList(report, listState, onGapFix, onHelp, Modifier.weight(1f)) {
                ResultSummary(
                    report = report,
                    examined = examined,
                    modifier = Modifier.fillMaxWidth().padding(bottom = SpySpacing.Section - 8.dp),
                    onGapFix = onGapFix,
                    heroSymbolModifier = heroSymbolModifier,
                    heroModifier = Modifier.graphicsLayer {
                        val progress = if (reduced) 0f else if (listState.firstVisibleItemIndex > 0) 1f
                        else (listState.firstVisibleItemScrollOffset / 148.dp.toPx()).coerceIn(0f, 1f)
                        alpha = 1f - 0.35f * progress
                        scaleX = 1f - 0.06f * progress
                        scaleY = scaleX
                    },
                )
            }
        }
        Row(
            Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SpyButton(stringResource(R.string.t_052), { if (onShareSummary != null) shareChoice = true else onShare() }, Modifier.weight(1f))
            SpyButton(stringResource(R.string.t_051), onRescan, Modifier.weight(1f), accent = true)
        }
    }
}

/** The full report names apps and senders; the summary holds only counts, indicator names and gaps. */
@Composable
private fun ShareChoiceDialog(onFull: () -> Unit, onSummary: () -> Unit, onDismiss: () -> Unit) {
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.share_choice_title)) },
        text = {
            // Each explanation sits directly above its own button, so the choice reads as two options.
            Column(
                Modifier.verticalScroll(androidx.compose.foundation.rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(stringResource(R.string.share_choice_full_body))
                SpyButton(stringResource(R.string.share_choice_full), onFull, accent = true)
                Text(stringResource(R.string.share_choice_summary_body), Modifier.padding(top = 14.dp))
                SpyButton(stringResource(R.string.share_choice_summary), onSummary)
            }
        },
        confirmButton = { de.belkis.spyhound.ui.components.TextActionLink(stringResource(R.string.scan_cancel), onDismiss) },
        containerColor = SpyColors.SurfaceRaised,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(de.belkis.spyhound.ui.design.SpyRadii.Card),
        tonalElevation = 0.dp,
        titleContentColor = SpyColors.Ivory,
        textContentColor = SpyColors.Ivory,
    )
}

internal val LocalHistoricalResult = androidx.compose.runtime.staticCompositionLocalOf { false }

/** What "load sources" is doing, so the card that offers it can answer the tap where the user tapped. */
internal data class SourcesUpdate(val updating: String? = null, val outcome: UpdateOutcome? = null)
internal val LocalSourcesUpdate = androidx.compose.runtime.compositionLocalOf { SourcesUpdate() }

@Composable
private fun ResultSummary(
    report: Report,
    examined: Int,
    modifier: Modifier,
    onGapFix: (GapFix) -> Unit,
    heroSymbolModifier: Modifier = Modifier,
    heroModifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(SpySpacing.Section)) {
        ResultHero(report = report, symbolModifier = heroSymbolModifier, modifier = heroModifier)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            CountCell(report.findings.size, pluralStringResource(R.plurals.count_findings, report.findings.size), SpyColors.Danger)
            CountCell(report.leads.size, pluralStringResource(R.plurals.count_leads, report.leads.size), SpyColors.Amber)
            CountCell(report.gaps.size, pluralStringResource(R.plurals.count_gaps, report.gaps.size), SpyColors.IvoryMuted)
            CountCell(examined, stringResource(R.string.result_checked), SpyColors.Ivory)
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(stringResource(R.string.result_checked_with).uppercase(), style = SpyTypographyExtras.sectionLabel)
        val depth = when (report.access) {
            AccessLevel.APP -> stringResource(R.string.depth_basic)
            AccessLevel.SHELL -> stringResource(R.string.depth_deep)
            AccessLevel.ROOT -> stringResource(R.string.depth_root)
        }
        val sms = report.checks.any { it.id == MessageAnalyzer.NAME && it.ran }
        val files = report.checks.any { it.id == ShellAnalyzer.FILES && it.ran }
        val sources = report.indicatorSources
        val total = sources + report.indicatorSourcesMissing
        // The counters above already show how many checks ran; the strip says what they could use.
        StatusStrip(listOf(
            StatusItem(
                kind = StatusKind.DEPTH,
                label = depth,
                explanation = stringResource(R.string.status_depth_explain, depth),
                state = if (report.access == AccessLevel.APP) StatusState.PARTIAL else StatusState.ACTIVE,
                depthLevel = when (report.access) { AccessLevel.APP -> 1; AccessLevel.SHELL -> 2; AccessLevel.ROOT -> 3 },
            ),
            StatusItem(
                kind = StatusKind.SMS,
                label = stringResource(R.string.status_sms),
                explanation = stringResource(if (sms) R.string.status_sms_on else R.string.status_sms_off),
                state = if (sms) StatusState.ACTIVE else StatusState.OFF,
                actionLabel = if (sms || LocalHistoricalResult.current) null else stringResource(R.string.t_055),
                action = if (sms || LocalHistoricalResult.current) null else ({ onGapFix(GapFix.PERMISSION_SMS) }),
            ),
            StatusItem(
                kind = StatusKind.FILES,
                label = stringResource(R.string.status_files),
                explanation = stringResource(if (files) R.string.status_files_on else R.string.status_files_off),
                state = if (files) StatusState.ACTIVE else StatusState.OFF,
                actionLabel = if (files || LocalHistoricalResult.current) null else stringResource(R.string.t_056),
                action = if (files || LocalHistoricalResult.current) null else ({ onGapFix(GapFix.PERMISSION_FILES) }),
            ),
            StatusItem(
                kind = StatusKind.SOURCES,
                label = stringResource(R.string.status_sources_ratio, sources, total),
                explanation = stringResource(R.string.status_sources_explain, sources, total),
                state = if (report.indicatorSourcesMissing == 0) StatusState.ACTIVE else StatusState.PARTIAL,
                actionLabel = if (report.indicatorSourcesMissing == 0 || LocalHistoricalResult.current) null else stringResource(R.string.t_057),
                action = if (report.indicatorSourcesMissing == 0 || LocalHistoricalResult.current) null else ({ onGapFix(GapFix.UPDATE_INDICATORS) }),
            ),
        ))
        // The app language, not the system default: German UI must get German lines.
        val locale = androidx.compose.ui.platform.LocalConfiguration.current.locales[0]
        val range = remember(report.oldestEvidence, report.finishedAt, locale) {
            TimeRange.evaluate(report.oldestEvidence, report.finishedAt, locale)
        }
        val listsAsOf = remember(report.indicatorsAsOf, locale) { formatListDate(report.indicatorsAsOf, locale) }
        if (range.hasEvidence || listsAsOf != null) {
            SpySurface(Modifier.fillMaxWidth().padding(top = 8.dp), raised = true) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(stringResource(R.string.result_time_range).uppercase(), style = SpyTypographyExtras.sectionLabel)
                    range.sources.forEach { Text(it.text, style = MaterialTheme.typography.bodySmall, color = SpyColors.IvoryMuted) }
                    listsAsOf?.let {
                        Text(stringResource(R.string.lists_as_of, it), style = MaterialTheme.typography.bodySmall, color = SpyColors.IvoryMuted)
                    }
                    if (range.warning) Text(stringResource(R.string.result_time_range_warning), style = MaterialTheme.typography.bodySmall, color = SpyColors.Amber)
                }
            }
        }
        }
    }
}

@Composable
private fun ResultHero(report: Report, symbolModifier: Modifier = Modifier, modifier: Modifier = Modifier) {
    val reduced = rememberReducedMotion()
    val danger = report.findings.isNotEmpty()
    val tint = if (danger) SpyColors.Danger else if (report.leads.isNotEmpty()) SpyColors.Amber else SpyColors.Clear
    val findingCount = report.findings.size
    val leadCount = report.leads.size
    val verdict = when {
        findingCount > 0 -> pluralStringResource(R.plurals.result_verdict_findings, findingCount, findingCount)
        leadCount > 0 -> pluralStringResource(R.plurals.result_verdict_leads, leadCount, leadCount)
        else -> stringResource(R.string.result_verdict_clean)
    }
    val depth = when (report.access) {
        AccessLevel.APP -> stringResource(R.string.depth_basic)
        AccessLevel.SHELL -> stringResource(R.string.depth_deep)
        AccessLevel.ROOT -> stringResource(R.string.depth_root)
    }
    val contextLine = stringResource(
        R.string.result_context_line,
        stringResource(R.string.result_context_areas),
        depth,
    )
    var entered by remember(report.startedAt, report.finishedAt) { mutableStateOf(false) }
    LaunchedEffect(report.startedAt, report.finishedAt) { entered = true }
    val wave by animateFloatAsState(if (entered || reduced) 1f else 0f, tween(if (reduced) 0 else SpyMotion.Hero, easing = SpyMotion.Enter), label = "result wave")
    val glow = if (danger && !reduced) {
        val pulse = rememberInfiniteTransition(label = "finding glow")
        val alpha by pulse.animateFloat(
            initialValue = 0.12f, targetValue = 0.3f,
            animationSpec = infiniteRepeatable(tween(SpyMotion.Hero * 4, easing = SpyMotion.Enter), RepeatMode.Reverse),
            label = "finding glow alpha",
        )
        alpha
    } else 0.18f
    Box(
        modifier.fillMaxWidth().height(148.dp).drawBehind {
            val center = Offset(size.width / 2f, 52.dp.toPx())
            if (danger) {
                drawCircle(SpyColors.Danger.copy(alpha = if (reduced) 0.18f else glow), radius = 24.dp.toPx(), center = center)
            } else if (report.verdict == Verdict.NOTHING_FOUND && !reduced && wave < 1f) {
                drawCircle(SpyColors.Clear.copy(alpha = (1f - wave) * 0.55f), radius = (28.dp + 90.dp * wave).toPx(), center = center, style = Stroke(1.dp.toPx()))
            }
        },
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                painterResource(if (danger) R.drawable.ic_result_finding else R.drawable.ic_result_clear),
                contentDescription = null,
                tint = tint,
                modifier = symbolModifier.size(48.dp),
            )
            Spacer(Modifier.height(8.dp))
            Text(
                verdict,
                style = MaterialTheme.typography.headlineMedium,
                color = tint,
                textAlign = TextAlign.Center,
                modifier = Modifier.semantics { contentDescription = verdict },
            )
            Text(
                contextLine,
                style = MaterialTheme.typography.bodyMedium,
                color = SpyColors.IvoryMuted,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun CountCell(value: Int, label: String, color: Color) {
    var target by remember(value) { mutableIntStateOf(0) }
    LaunchedEffect(value) { target = value }
    val number = countUp(target)
    val locale = LocalConfiguration.current.locales[0]
    // Pad only to the final value's length, with figure spaces (as wide as a digit): the number counts up in place
    // and still sits centred over its label at the end.
    val width = formatCount(value, locale).length
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.widthIn(min = 56.dp)) {
        Text(
            formatCount(number, locale).padStart(width, '\u2007'),
            style = SpyTypographyExtras.tabularHeadline.copy(color = color, fontSize = SpyTypeScale.Heading),
            maxLines = 1,
            modifier = Modifier.semantics { contentDescription = "$value $label" },
        )
        Text(label, style = MaterialTheme.typography.labelMedium, color = SpyColors.IvoryMuted, maxLines = 1)
    }
}

private sealed interface ResultEntry {
    data class Header(val label: Int, val hint: Int) : ResultEntry
    data class Card(
        val area: String,
        val headline: String,
        val packageName: String?,
        val detail: String?,
        val guidance: Guidance,
        val source: String? = null,
        val actionTarget: String? = null,
        /** The gap's own remedy, so "set up deep check" opens what this gap needs. */
        val gapFix: GapFix? = null,
        /** What the app may do, shown on the closed card so nobody has to open every card to compare apps. */
        val abilities: List<String> = emptyList(),
    ) : ResultEntry
}

@Composable
private fun ResultList(
    report: Report,
    state: androidx.compose.foundation.lazy.LazyListState,
    onGapFix: (GapFix) -> Unit,
    onHelp: () -> Unit,
    modifier: Modifier,
    summary: (@Composable () -> Unit)? = null,
) {
    val entries = buildList<ResultEntry> {
        if (report.findings.isNotEmpty()) {
            add(ResultEntry.Header(R.string.result_findings, R.string.result_findings_hint))
            report.findings.forEach { add(it.entry()) }
        }
        if (report.leads.isNotEmpty()) {
            add(ResultEntry.Header(R.string.result_leads, R.string.result_leads_hint))
            report.leads.forEach { add(it.entry()) }
        }
        if (report.gaps.isNotEmpty()) {
            add(ResultEntry.Header(R.string.result_gaps, R.string.result_gaps_hint))
            report.gaps.forEach { add(it.entry()) }
        }
    }
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .drawWithContent {
                drawContent()
                val fade = 24.dp.toPx()
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(SpyColors.Ink.copy(alpha = 0f), SpyColors.Ink),
                        startY = size.height - fade,
                        endY = size.height,
                    ),
                    topLeft = Offset(0f, size.height - fade),
                    size = Size(size.width, fade),
                )
            },
        state = state,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (summary != null) item(key = "summary") { summary() }
        itemsIndexed(entries, key = { index, _ -> index }) { index, entry ->
            when (entry) {
                is ResultEntry.Header -> SectionHeader(stringResource(entry.label), stringResource(entry.hint))
                is ResultEntry.Card -> GuidanceCard(
                    entry,
                    onGapFix,
                    onHelp,
                    Modifier.animateItem().then(staggeredAppear(index)),
                )
            }
        }
        report.checks.forEachIndexed { index, check ->
            check.malwareCoverage?.let { coverage ->
                item(key = "coverage_$index") { MalwareCoverageCard(coverage) }
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

private fun splitResultHeadline(where: String): Pair<String, String?> {
    val appLine = Regex("^App (.+) \\(([a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z][a-zA-Z0-9_]*)+)\\)$").find(where)
    if (appLine != null) {
        return appLine.groupValues[1] to appLine.groupValues[2]
    }
    val trailingPkg = Regex("^(.+) \\(([a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z][a-zA-Z0-9_]*)+)\\)$").find(where)
    if (trailingPkg != null) {
        return trailingPkg.groupValues[1] to trailingPkg.groupValues[2]
    }
    val pkg = Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z][a-zA-Z0-9_]*)+").find(where)?.value
    return where to pkg?.takeIf { it != where }
}

private fun Finding.entry(): ResultEntry.Card {
    val (headline, pkg) = splitResultHeadline(where)
    return ResultEntry.Card(check, headline, pkg, detail, guidanceFor(this), indicator.sourceId, where)
}

private fun Lead.entry(): ResultEntry.Card {
    val (headline, pkg) = splitResultHeadline(where)
    return ResultEntry.Card(check, headline, pkg, detail, guidanceFor(this), actionTarget = where, abilities = LeadAbilities.of(this))
}

private fun Gap.entry() = ResultEntry.Card(check, detail, null, null, guidanceFor(this), gapFix = fix)

@Composable
private fun GuidanceCard(entry: ResultEntry.Card, onGapFix: (GapFix) -> Unit, onHelp: () -> Unit, modifier: Modifier) {
    // Saveable, so a card the user opened is still open after it scrolled out of view and back.
    var open by rememberSaveable(entry) { mutableStateOf(false) }
    val reduced = rememberReducedMotion()
    val context = LocalContext.current
    val meaning = stringResource(guidanceStringId(entry.guidance.meaningKey))
    val steps = stringResource(guidanceStringId(entry.guidance.stepsKey))
    val stateLabel = stringResource(if (open) R.string.result_collapse else R.string.result_expand)
    val abilitiesLabel = entry.abilities.takeIf { it.isNotEmpty() }
        ?.let { stringResource(R.string.result_abilities, it.joinToString(", ")) }
    val chevronRotation by animateFloatAsState(
        if (open) 180f else 0f,
        tween(if (reduced) 0 else SpyMotion.Element, easing = SpyMotion.Enter),
        label = "card chevron",
    )
    SpySurface(modifier.fillMaxWidth(), raised = open) {
        Column {
            Row(
                Modifier.fillMaxWidth().defaultMinSize(minHeight = 64.dp)
                    .clickable(role = Role.Button) { open = !open }
                    .semantics {
                        contentDescription = joinAccessibilitySentenceParts(
                            listOfNotNull(entry.area, entry.headline, abilitiesLabel, stateLabel),
                        )
                        stateDescription = stateLabel
                    }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(entry.area.uppercase(), style = SpyTypographyExtras.sectionLabel)
                    Text(
                        entry.headline,
                        style = MaterialTheme.typography.titleMedium,
                        color = SpyColors.Ivory,
                    )
                    entry.packageName?.let { pkg ->
                        Text(
                            pkg,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SpyColors.IvoryMuted,
                        )
                    }
                    if (entry.abilities.isNotEmpty()) AbilityMarks(entry.abilities)
                }
                Spacer(Modifier.width(8.dp))
                Icon(
                    painterResource(R.drawable.ic_chevron_down),
                    contentDescription = null,
                    tint = SpyColors.Amber,
                    modifier = Modifier
                        .size(24.dp)
                        .graphicsLayer { rotationZ = chevronRotation },
                )
            }
            AnimatedVisibility(visible = open) {
                Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    entry.detail?.let { Text(it, style = MaterialTheme.typography.bodyMedium, color = SpyColors.IvoryMuted) }
                    entry.source?.takeIf { it.isNotBlank() }?.let {
                        Text(stringResource(R.string.source_named, it), style = MaterialTheme.typography.labelMedium, color = SpyColors.IvoryMuted)
                    }
                    Text(stringResource(R.string.result_meaning), style = SpyTypographyExtras.sectionLabel)
                    Text(meaning, style = MaterialTheme.typography.bodyMedium, color = SpyColors.Ivory)
                    Text(stringResource(R.string.result_steps), style = SpyTypographyExtras.sectionLabel)
                    Text(emphasizeLabels(steps), style = MaterialTheme.typography.bodyMedium, color = SpyColors.Ivory)
                    (if (LocalHistoricalResult.current) null else entry.guidance.action)?.let { action ->
                        val loading = if (action == GuidanceAction.UPDATE_INDICATORS) LocalSourcesUpdate.current else null
                        SpyButton(
                            loading?.updating ?: stringResource(
                                if (action == GuidanceAction.GET_HELP && entry.guidance.meaningKey.contains("stalkerware")) R.string.result_call_help
                                else if (action == GuidanceAction.GET_HELP) R.string.result_email_help
                                else action.label()
                            ),
                            onClick = { performGuidanceAction(action, entry, context, onGapFix, onHelp) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = loading?.updating == null,
                        )
                        if (loading != null) {
                            // Fixed slot: the answer to the tap appears without moving the cards below.
                            val feedback = rememberUpdateFeedback(loading.outcome)
                            val intoView = remember { BringIntoViewRequester() }
                            LaunchedEffect(feedback) { if (feedback != null) intoView.bringIntoView() }
                            Box(Modifier.fillMaxWidth().heightIn(min = 40.dp).bringIntoViewRequester(intoView)) {
                                CardFeedbackLine(message = feedback?.display, isError = feedback?.isError == true)
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Small marks under the app name. They wrap, so a long list grows the card instead of being cut off. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AbilityMarks(abilities: List<String>) {
    FlowRow(
        Modifier.padding(top = 8.dp).testTag(ABILITY_MARKS_TAG),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        abilities.forEach { ability ->
            Text(
                ability,
                style = MaterialTheme.typography.labelMedium,
                color = SpyColors.Ivory,
                modifier = Modifier
                    .drawBehind {
                        drawRoundRect(SpyColors.Amber.copy(alpha = 0.14f), cornerRadius = CornerRadius(8.dp.toPx()))
                    }
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
    }
}

internal const val ABILITY_MARKS_TAG = "ability-marks"

private fun GuidanceAction.label(): Int = when (this) {
    GuidanceAction.APP_INFO -> R.string.result_app_info
    GuidanceAction.SETTINGS_SECURITY -> R.string.result_security
    GuidanceAction.SETTINGS_DEVELOPER -> R.string.result_developer
    GuidanceAction.SETTINGS_ACCESSIBILITY -> R.string.result_accessibility
    GuidanceAction.SETTINGS_UNKNOWN_SOURCES -> R.string.result_unknown_sources
    GuidanceAction.PERMISSION_SMS -> R.string.t_055
    GuidanceAction.PERMISSION_FILES -> R.string.t_056
    GuidanceAction.SETUP_DEEP_CHECK -> R.string.t_042
    GuidanceAction.UPDATE_INDICATORS -> R.string.t_057
    GuidanceAction.REQUEST_ROOT -> R.string.t_006
    GuidanceAction.GET_HELP -> R.string.t_050
}

private fun performGuidanceAction(
    action: GuidanceAction,
    entry: ResultEntry.Card,
    context: android.content.Context,
    onGapFix: (GapFix) -> Unit,
    onHelp: () -> Unit,
) {
    when (action) {
        GuidanceAction.APP_INFO -> {
            val packageName = Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z][a-zA-Z0-9_]*)+").find(entry.actionTarget.orEmpty())?.value
            if (packageName != null) startSettingsSafely(context, Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:$packageName")))
        }
        GuidanceAction.SETTINGS_SECURITY -> startSettingsSafely(context, Intent(Settings.ACTION_SECURITY_SETTINGS))
        GuidanceAction.SETTINGS_DEVELOPER -> startSettingsSafely(context, Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS))
        GuidanceAction.SETTINGS_ACCESSIBILITY -> startSettingsSafely(context, Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        GuidanceAction.SETTINGS_UNKNOWN_SOURCES -> startSettingsSafely(context, Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES))
        GuidanceAction.PERMISSION_SMS -> onGapFix(GapFix.PERMISSION_SMS)
        GuidanceAction.PERMISSION_FILES -> onGapFix(GapFix.PERMISSION_FILES)
        GuidanceAction.SETUP_DEEP_CHECK -> onGapFix(entry.gapFix?.takeIf { it != GapFix.NONE } ?: GapFix.SHIZUKU)
        GuidanceAction.UPDATE_INDICATORS -> onGapFix(GapFix.UPDATE_INDICATORS)
        GuidanceAction.REQUEST_ROOT -> onGapFix(GapFix.ROOT_RETRY)
        GuidanceAction.GET_HELP -> {
            val target = if (entry.guidance.meaningKey.contains("stalkerware")) {
                Intent(Intent.ACTION_DIAL, Uri.parse("tel:116016"))
            } else {
                Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:help@accessnow.org"))
            }
            // resolveActivity can be null although an app exists (package visibility), so try first and fall back.
            val opened = runCatching { context.startActivity(target) }.isSuccess
            if (!opened) onHelp()
        }
    }
}

/** "28.11.2026" / "Nov 28, 2026" from the ISO date of the pinned lists; null when there is none or it is unreadable. */
internal fun formatListDate(iso: String?, locale: java.util.Locale): String? =
    de.belkis.spyhound.ioc.IndicatorAge.parse(iso)?.format(
        java.time.format.DateTimeFormatter.ofLocalizedDate(java.time.format.FormatStyle.MEDIUM).withLocale(locale),
    )
