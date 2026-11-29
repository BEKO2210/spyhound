package de.belkis.spyhound

import de.belkis.spyhound.ioc.IocSet
import de.belkis.spyhound.scan.AppAnalyzer
import de.belkis.spyhound.scan.AppRecord
import de.belkis.spyhound.scan.Lead
import de.belkis.spyhound.scan.LeadAbilities
import de.belkis.spyhound.scan.LeadKind
import de.belkis.spyhound.scan.Texts
import de.belkis.spyhound.scan.TextsDe
import de.belkis.spyhound.scan.TextsEn
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * The closed result card names what an app may do. The labels are read from the lead's text, so these tests take
 * the texts from the real analyzer in both languages: if a wording changes, the labels must not silently vanish.
 */
class LeadAbilitiesTest {
    private val everything = AppRecord(
        "com.example.all", "All", installer = null,
        grantedPermissions = AppAnalyzer.POWERS.keys, notificationAccess = true, accessibility = true,
        deviceAdmin = true, hiddenFromLauncher = true,
    )
    private val apps = listOf(
        everything,
        AppRecord("com.example.mic", "Mic", installer = null, grantedPermissions = setOf("android.permission.RECORD_AUDIO")),
        AppRecord("com.example.hidden", "Hidden", installer = null, hiddenFromLauncher = true),
        AppRecord(
            "com.example.cable", "Cable", installer = "com.android.vending", initiator = AppAnalyzer.SHELL_PACKAGE,
            grantedPermissions = setOf("android.permission.CAMERA"),
        ),
        AppRecord("com.example.store", "Store", installer = "com.android.vending", accessibility = true, deviceAdmin = true),
        AppRecord("com.example.dual", "Dual", installer = "com.android.vending", grantedPermissions = setOf("android.permission.READ_SMS")),
    )

    private fun leads(texts: Texts): Map<String, Lead> =
        AppAnalyzer.analyze(apps, IocSet(emptyList(), dualUseApps = setOf("com.example.dual")), "de.belkis.spyhound", texts)
            .leads.associateBy { lead -> apps.first { it.packageName in lead.where }.packageName }

    private fun abilities(texts: Texts, pkg: String) = LeadAbilities.of(leads(texts).getValue(pkg))

    @Test fun everyAppLeadOfTheAnalyzerGetsLabelsInBothLanguages() {
        for (texts in listOf(TextsDe, TextsEn)) {
            val leads = leads(texts)
            assertEquals(apps.map { it.packageName }.toSet(), leads.keys)
            assertEquals(AppAnalyzer.POWERS.size + 3 + 1, abilities(texts, "com.example.all").size)
            for ((pkg, lead) in leads) {
                val labels = LeadAbilities.of(lead)
                assertTrue(labels.isNotEmpty(), "$pkg has no labels for: ${lead.detail}")
                for (label in labels) {
                    assertFalse('(' in label || label.endsWith('.') || ':' in label, "untidy label '$label'")
                    assertTrue(label.first().isUpperCase(), "label '$label' starts small")
                }
            }
        }
    }

    @Test fun germanLabels() {
        assertEquals(listOf("Mikrofon"), abilities(TextsDe, "com.example.mic"))
        assertEquals(listOf("Kein Symbol im App-Menü"), abilities(TextsDe, "com.example.hidden"))
        assertEquals(listOf("Kamera"), abilities(TextsDe, "com.example.cable"))
        assertEquals(listOf("Bedienungshilfe", "Geräteadministrator"), abilities(TextsDe, "com.example.store"))
        assertEquals(listOf("SMS lesen"), abilities(TextsDe, "com.example.dual"))
        val all = abilities(TextsDe, "com.example.all")
        assertEquals("SMS lesen", all.first())
        assertEquals("Kein Symbol im App-Menü", all.last())
        assertTrue("Alle Benachrichtigungen lesen" in all && "Bedienungshilfe" in all && "Geräteadministrator" in all)
    }

    @Test fun englishLabels() {
        assertEquals(listOf("Microphone"), abilities(TextsEn, "com.example.mic"))
        assertEquals(listOf("No launcher icon"), abilities(TextsEn, "com.example.hidden"))
        assertEquals(listOf("Camera"), abilities(TextsEn, "com.example.cable"))
        assertEquals(listOf("Accessibility", "Device admin"), abilities(TextsEn, "com.example.store"))
        assertEquals(listOf("Read SMS"), abilities(TextsEn, "com.example.dual"))
    }

    @Test fun otherLeadsAndUnknownTextsGetNoLabels() {
        for (kind in LeadKind.entries) assertEquals(emptyList(), LeadAbilities.of(kind, "Etwas ganz anderes"), "$kind")
        for (kind in LeadKind.entries - setOf(LeadKind.SIDELOADED_APP, LeadKind.DUAL_USE_APP, LeadKind.APP_POWERS)) {
            assertEquals(emptyList(), LeadAbilities.of(kind, "Darf: Mikrofon, Kamera"), "$kind")
        }
        assertEquals(emptyList(), LeadAbilities.of(LeadKind.SIDELOADED_APP, ""))
        assertEquals(emptyList(), LeadAbilities.of(LeadKind.SIDELOADED_APP, "Nicht aus einem App-Store installiert (Installiert von: unbekannt)"))
    }
}
