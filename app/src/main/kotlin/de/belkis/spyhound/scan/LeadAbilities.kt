package de.belkis.spyhound.scan

/**
 * What an app lead says the app may do, as short labels for the closed result card.
 *
 * Read from the lead's own text (German or English) instead of a new field: stored reports, the background scan and
 * the translation all rebuild leads from their texts, so the labels work for every report that already exists.
 * A text this does not recognise yields no labels; the full text stays in the opened card either way.
 */
object LeadAbilities {
    private val LIST = Regex("(?:Darf|Can): (.*?)(?:\\. (?:Hat kein Symbol im App-Menü|No launcher icon))?\\.?$")
    private val PAIR = Regex("^(?:Hat|Has) (.*)\\.$")
    private val NO_ICON_DE = Regex("Hat kein Symbol im App-Menü\\.?$")
    private val NO_ICON_EN = Regex("No launcher icon\\.?$")
    private val NOTE = Regex("\\s*\\([^)]*\\)")

    fun of(lead: Lead): List<String> = of(lead.kind, lead.detail)

    fun of(kind: LeadKind, detail: String): List<String> = when (kind) {
        LeadKind.SIDELOADED_APP, LeadKind.DUAL_USE_APP -> {
            val listed = LIST.find(detail)?.groupValues?.get(1)?.split(", ").orEmpty()
            val noIcon = when {
                NO_ICON_DE.containsMatchIn(detail) -> "kein Symbol im App-Menü"
                NO_ICON_EN.containsMatchIn(detail) -> "no launcher icon"
                else -> null
            }
            (listed + listOfNotNull(noIcon)).labels()
        }
        LeadKind.APP_POWERS -> PAIR.find(detail)?.groupValues?.get(1)?.split(" und ", " and ").orEmpty().labels()
        else -> emptyList()
    }

    /** "Bedienungshilfe (kann den Bildschirm lesen)" becomes "Bedienungshilfe": the note is in the opened card. */
    private fun List<String>.labels(): List<String> =
        map { it.replace(NOTE, "").trim().trimEnd('.') }
            .filter { it.isNotEmpty() }
            .map { it.replaceFirstChar(Char::titlecase) }
            .distinct()
}
