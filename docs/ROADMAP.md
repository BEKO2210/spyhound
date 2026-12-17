# Spyhound – Roadmap

## Vision
Spyhound wird **die** Sicherheits-App für Android: ehrlich, offline, für Laien verständlich, für Profis tief. Start mit
Spyware-/Stalkerware-Spuren; danach weitere Schutzfunktionen (Antivirus u. a., siehe „Stufe 4“). (Belkis, 2026-11-01)

## Weg zu 1.0 (festgelegt 2026-11-03)
1.0 heißt: Ein Laie kann Spyhound ohne Hilfe installieren, prüfen und das Ergebnis richtig verstehen, auf den
verbreiteten Geräten, ohne Falschalarm, und jeder kann nachprüfen, dass die APK aus dem Quellcode stammt.
- [x] Kern: Basis/Tief/Root-Prüfung, eingebaute Kopplung ohne PC, ehrliche Funde/Hinweise/Lücken, DNS-Wächter, „Wer
      darf was“, Fehlerbericht-Import, Hintergrundprüfung, DE/EN (Belege: Releases 0.1–0.3.7).
- [x] Vertrauen: reproduzierbare Builds ab 0.3.5, gepinnte Quellen, Positivliste Pixel/Samsung/Xiaomi, Sicherheits-
      Review mit 14 Befunden behoben (0.3.7), Laientest (~10 Durchläufe, Belkis).
- [ ] Gerätebreite: Tief-Scan ohne Absturz und ohne Falschalarm auf je einem Gerät von Google, Samsung (Handy mit
      SIM, inkl. SMS-Pfad), Xiaomi/Redmi und einem Android-10/11-Altgerät. Stand: Pixel 11, Pixel 9, Tab S9 Ultra.
- [~] Bedienhilfen: Bedienbaum auf dem Pixel ausgelesen (Start, Wer darf was, Über, Ergebnis): jedes antippbare
      Element hat einen Text, Ziele ≥ 48 dp (Meldungen nur an Rändern unter Kopfzeile/Statusleiste). Fund behoben:
      Startbildschirm blieb unter offenen Seiten im Bedienbaum („Jetzt prüfen“ erreichbar) → clearAndSetSemantics.
      Offen: echter TalkBack-Durchgang (TalkBack darf ich nicht einschalten; Belkis ~5 Min). Abnahme: jeder Knopf
      vorgelesen, keine Sackgasse.
- [~] Verteilung: F-Droid-Antrag fdroiddata!55616 am 2026-11-06 geschlossen (linsui: App muss „maintained for more than 3 months“ sein; Repo seit 2026-11-01). **Neu einreichen ab 2027-02-01** mit derselben Metadatei (`docs/fdroid/de.belkis.spyhound.yml`, 0.3.14 grün in Pipeline 3033637425), Abnahme: neuer MR offen, Pipeline grün. Bis dahin Verteilung über GitHub-Releases. Historie: Antrag 2026-11-03, Version 0.3.8,
      reproduzierbar mit unserer Signatur (lokal: sauberer Klon von v0.3.8 ohne Schlüssel gebaut, `apksigcopier compare`
      gegen die veröffentlichte APK bestanden). fastlane/ DE/EN, README-Installation. Offen: Pipeline/Review-Fragen
      beantworten. IzzyOnDroid nimmt Anträge nur auf Codeberg an (Konto legt nur Belkis an). Google Play nicht
      (SMS/Alle-Apps-Rechte, Konto mit Gebühr).
- [ ] Feldtest: 3 Personen außer Belkis installieren aus dem Release und melden das Ergebnis (Fehlerbericht-Anleitung
      liegt bereit). Abnahme: 3 Rückmeldungen, alle Befunde in der Roadmap.
- [ ] Release-Kandidat 1.0.0-rc: eine Woche ohne neuen Absturz/Falschalarm, dann 1.0.0.
Schätzung: Arbeit im Repo ~3–5 Tage (TalkBack, F-Droid-Metadaten, README, Fixes aus dem Feldtest). Den Takt geben
Geräte und Menschen vor: SMS-Gerät, Altgerät, 3 Tester, dazu die Woche rc → realistisch 2–3 Wochen bis 1.0.0.

## Nach 1.0 – es wächst weiter (Belkis, 2026-11-03: „nach 1.0 soll es organisch weitergehen“)
1.0 ist ein Meilenstein, kein Ende. Danach gilt derselbe Kreislauf: Funde und Wünsche kommen am selben Tag mit
Abnahme hinein, der Kompass wird jede Sitzung neu geordnet, jedes Release muss nachweisbar etwas bringen.
Saat für danach (wird zum Punkt mit Abnahme, sobald es dran ist):
- Jedes Release frische Spuren: `check-pins.py` + neue Quellen; Positivliste mit neuen Builds (`knowngood-from-ota.py`).
- Virenschutz ausbauen (Stufe 4), sobald lizenzklare Quellen da sind (abuse.ch, YARA).
- Weitere Sprachen nach Bedarf der Nutzer (Rückmeldungen aus dem Feldtest).
- Rückmeldungen aus Issues und Fehlerberichten werden Roadmap-Punkte, nicht Liste im Kopf.

## Kompass (aktuelle Schwerpunkte, neu geordnet 2026-11-29 mit Release 0.3.19)
1. **Weg zu 1.0** – Gerätebreite läuft (S21 Ultra, Tab A8 neu; TABWEE W90 offen), TalkBack-Durchgang, Feldtest mit 3 Personen; F-Droid erst ab 2027-02-01 wieder einreichen (3-Monats-Regel).
2. **Nach 0.3.19** – Gerätebelege der Runde vom 28.11. sind da (A15, 2026-11-29). Offen bleiben nur Belege, für die ein Gerät fehlt: mDNS-Mitschnitt auf Android 17, echter 429 in der CI, TABWEE W90. Rückmeldungen zur neuen Scan-Anzeige und zu den Rechte-Marken abwarten.
3. **Virenschutz-Quellen** – MalwareBazaar 10.252 Hashes (Abruf 2026-12-17 über die API: +100, 0 entfernt; der Voll-Export braucht den Schlüssel in der Adresse und lief darum nicht); nächstes Wochen-Update ab 2026-12-24. Positivliste wächst mit jedem Gerät.
4. **Rückmeldungen** – Issue #3: Damadori hält Format v1 für ausreichend (2026-11-20); Antwort/Schließen nach Belkis' OK.

## Audit 0.3.13 (2026-11-05) – offene Punkte mit Abnahmekriterium
Erledigt in 0.3.14: R1 (1439445, IocSourceSelectionTest), R2 (88faf04 + c9a783f, API-29-Emulator: Dialog statt Absturz, Dateien werden gelesen), R3 (e824e2c, AdbKeyFormatTest), Lint aus R4, UI-Text aus R5. Status nach RULES: „bestätigt“ = Datei:Zeile plus reproduzierbarer Befehl/Test; Wirkung ohne Gerätemessung = **Verdacht**.
- [x] **R1 – IOC-Asset-Fallback (DA-08/CA-F5)**: Eine lokale Datei überschattet das mitgelieferte Asset; passt sie
      nicht, landet die Quelle in `corrupt` ohne Rückfall aufs Asset (`IocStore.kt:104–108`, bestätigt per Test
      `readsource-prefers-local`). Abnahme: Unit-Test – korrupte lokale Datei einer gebündelten Quelle → Asset wird
      geladen, Quelle steht nicht in `corrupt`, lokale Datei ist gelöscht.
- [x] **R2 – API-29-Absicherung (CA-F1)**: `openAllFilesAccess` startet `ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION`
      (erst ab API 30) ohne `SDK_INT`-Prüfung (`MainActivity.kt:508`, Pfad bestätigt); Absturz auf echtem API-29-Gerät
      **Verdacht**. Abnahme: Auf einem API-29-Emulator stürzt die App beim Tippen auf „Erlauben“ nicht ab, die UI zeigt
      den Hinweis „ab Android 11“.
- [x] **R3 – Kein Klartext-ADB-Schlüssel (DA-03)**: Bei Keystore-Fehler schreibt `AdbKeys` den Schlüssel als
      `FORMAT_PLAIN` (`AdbKeys.kt:97–106`, bestätigt); wie oft das vorkommt: **Verdacht** (ungemessen). Abnahme:
      `FORMAT_PLAIN` wird nicht mehr geschrieben; ein Test mit simuliertem Keystore-Fehler erzeugt eine Fehlermeldung,
      und es wird keine Schlüsseldatei angelegt.
- [x] **R4 – CI-Pipeline (DA-22)** (erledigt: Lint 0 Errors seit e425916; `.github/workflows/ci.yml` via PR #2 = 4edbd54, CI grün auf PR 04c2090 und auf main, Lauf 42177966355; erster PR-Lauf rot nur wegen Zeitzonen-Drift der audit*-Goldens, Tests jetzt fest auf Europe/Berlin): Kein Workflow unter `.github/workflows/`; `lintDebug` scheitert mit 10 Errors
      (128 Warnungen, Audit-Kopie). Abnahme: `.github/workflows/` führt bei jedem PR assemble, testDebugUnitTest und
      lint aus; CI grün, Lint mit 0 Errors (Baseline nur mit Begründung).
- [x] **R5 – Doku/Compliance-Sync (DA-23/28/29/30/31/32)** (erledigt 2026-11-06: eine MB-Beschreibung in NOTICE, Asset-NOTICE, README, README.de, data-README, ANTIVIRUS §1 – „~9.900 Hashes, im Repo gepinnt, nicht in der APK, erst bei Quellen aktualisieren, max. wöchentlich“; Abschnitt „Fonts“ (Inter, Space Grotesk, OFL 1.1) im NOTICE; UI-Text seit 0.3.14; Original ST7319719 intern unter `~/.config/spyhound/abusech-consent-ST7319719.txt`, SHA-256 b7f63abe…; LicenceAssets-/Antivirus-/MalwareBazaarTest 30/30 grün): NOTICE, README, data-README und ANTIVIRUS §1 beschreiben
      MalwareBazaar unterschiedlich; UI nennt „~10.000 … offline“, obwohl die Hashes nicht in der APK liegen (Text
      bestätigt, Täuschungswirkung **Verdacht**); Original der Zustimmung ST7319719 nicht im Repo (Gültigkeit
      **Verdacht**). Abnahme: NOTICE, README, data-README und ANTIVIRUS §1 beschreiben MB einheitlich; UI-Texte nennen
      „nach Listen-Update“; OFL-Fonts stehen in NOTICE; F-Droid-YAML steht auf 0.3.13/18 (erledigt 1b09255, Pipeline grün); ein Beleg für ST7319719
      liegt intern vor.

## Funde 2026-11-22 (Prüfrunde nach 0.3.17, jeder Fund vor dem Eintrag am Code nachgesehen)
- [x] Datenschutztext in der App nannte den Ersatzweg `api.github.com` für die Listen nicht und sagte bei der
  Versionsabfrage „nichts wird geladen“, obwohl die Antwort gelesen wird; Datum stand noch auf 2026-11-05. 570f103:
  Wortlaut von LEGAL.md 2.3 in `legal_privacy_body` DE/EN und beiden READMEs, Daten nachgezogen. 424 Tests und
  Bildvergleich grün.
- [x] **Fehlertext bei „Quellen aktualisieren“ ist im englischen UI deutsch** (`IocStore.kt:124/127`: „Prüfsumme
  stimmt nicht …“, dazu rohe Ausnahmetexte, bei `message == null` steht „null“). Trifft jeden, der offline oder
  hinter einem Anmelde-WLAN tippt. Abnahme: Fehlergrund als Aufzählung, je Grund ein Text in `values` und `values-de`,
  Test je Grund; kein deutscher Text im englischen UI.
- [x] **`startActivity` ohne Absicherung**: `MainActivity.kt:266, 380, 419` (Browser), `:535, :547` (Teilen),
  `InfoScreen.kt:487`, dazu laut Prüfung `DeepCheckSetupIntents.kt:19`, `DnsGuard.kt:32`, Fehlerbericht-Auswahl
  `MainActivity.kt:498` (diese drei noch nicht selbst nachgesehen). Absturz auf Geräten ohne Browser oder mit
  abgeschalteter Dateiauswahl. Abnahme: jeder Aufruf fängt `ActivityNotFoundException` und zeigt einen ruhigen
  Hinweis; Robolectric-Test ohne passende App wirft nicht.
- [x] **`TextsEnCoverageTest` prüft handkopierte Texte** (`mirroredEngineTexts`, Z. 216–237) statt der echten aus
  `ScanEngine`; `BUILTIN_ADB_NO_KEYSTORE` fehlt in der Liste. Gleiche Fehlerklasse wie der Absturz vom 21.11.
  Abnahme: Texte als Konstanten wie `BUILTIN_ADB_RESTART`, der Test liest die Konstanten.
- [x] **Ein Test, der den Ergebnisbildschirm mit jeder Art rendert** (jeder Fundtyp, jede `LeadKind`, jede `GapFix`,
  jede `GapKind`, alle Karten aufgeklappt, DE und EN, auch Verlauf, `ReportText`, `ReportHandoff`). Die Demo-Daten
  zeigen nur einen Fund, einen Hinweis und zwei Lücken. Abnahme: Test läuft in der Suite und schlägt fehl, sobald ein
  Schlüssel oder Text fehlt.
- [x] `IocStore.CURATED_SHA256.getValue` (`IocStore.kt:225`) wirft außerhalb von `runCatching`, wenn `CURATED` und die
  Prüfsummen-Tabelle auseinanderlaufen. Abnahme: Test `CURATED.toSet() == CURATED_SHA256.keys`.
- [x] Stille Rückfälle ohne vollständigen Test: `RadarProgress.sectorForCheck`, `MalwareCoverage.sourceName`,
  `sourceGroupTitleRes` und Lizenz-Zuordnung in `InfoSourceLines.kt` (neues Repo bekäme „nur auf dem Gerät“).
  Abnahme: je ein Test über alle echten Werte (Check-Namen, Quellen-IDs, `ALLOWED_REPOS`).
- [x] Einzahl fehlt noch bei „1 Indikator-Quellen sind noch nicht geladen“. Abnahme: „1 Indikator-Quelle ist …“ DE/EN
  mit Test.
- [x] Verlauf: mehrere Karten mit demselben Platzhalter-Titel, wenn Texte beim Speichern geleert wurden
  (`BackgroundReportStore.sanitize`, `HistoryScreen.kt:190-195`). Noch nicht selbst nachgesehen. Abnahme: zwei
  `READ_FAILED`-Lücken im Verlauf sind unterscheidbar.
- [x] **Urteil bei „nur Hinweise“ sagte „Keine Spuren · N Hinweise“**, das „bekannten“ fehlte (Ehrlichkeitsregel).
  82cb411: „Keine bekannten Spuren · N Hinweis(e)“ / „No known traces · N lead(s)“. Offen: am kleinen Handy ansehen,
  ob die längere Zeile in den Kopf passt (kein Bildtest rendert diesen Zustand).
- [x] **Abrufe nannten Gerätemodell und Build** (Android-Standardkennung, weil die App keine eigene setzte); LEGAL.md
  2.3 sagt „keine Daten über Dein Gerät“. 4272541: fester Wert „Spyhound“ in `IocStore.request`. Offen: am Gerät
  belegen, dass GitHub den Wert annimmt („Quellen aktualisieren“ auf dem S21), und mit einem Mitschnitt prüfen.
- [x] Info-Bildschirm zeigte für die mitgelieferte ISDi-Liste „keine Lizenz zur Weitergabe“; sie steht unter MIT
  (NOTICE). 60273dc, Test `noBundledSourceIsShownAsDeviceOnly` über den echten Katalog.
- [x] **Indikatoren werden ohne App-Update nie neuer** und die App zeigt kein Datum: „Quellen aktualisieren“ lädt nur
  fehlende Listen, der Katalog steckt mit festen Pins in der APK (so gewollt, `IocStore.kt:117-133`). Wer die App
  nicht aktualisiert, prüft dauerhaft mit altem Stand. Abnahme: Start und Bericht zeigen das Datum des
  Indikator-Stands aus dem Release; ab 90 Tagen ein ruhiger Hinweis, ohne Netz und ohne Tipp; eine einmal erkannte
  neuere Version bleibt über den Neustart gespeichert und ein Netzfehler löscht sie nicht.
- [x] **Karte „Tiefenprüfung einrichten“ öffnet immer die Shizuku-Einrichtung** (`ResultScreen.kt:579`), auch bei
  Lücken mit `GapFix.ROOT`, `RESTART_BUILTIN_ADB` und bei `READ_FAILED` (`Guidance.kt:65-72`). Abnahme: der Knopf
  löst die Abhilfe der eigenen Lücke aus, Test je `GapFix`.
- [x] **mDNS-Suche ohne Tipp ab Android 17**: `MainViewModel.refreshHardening` (Z. 210-212) ruft bei jedem Start und
  jeder Rückkehr `AdbShell.discoverPort` auf, auch ohne Kopplung. Geht nur ins lokale WLAN, nicht ins Internet; ob
  wirklich Pakete gesendet werden, ist nicht gemessen. Abnahme: am Android-17-Gerät mitschneiden; wenn gesendet wird,
  Suche erst auf Tipp oder in LEGAL und Datenschutztext nennen.
- [x] **Installer-Name lässt sich fälschen** (`adb install -i` mit dem Namen eines Stores): der Hinweis „nicht aus
  einem App-Store“ entfällt. Nicht am Gerät geprüft. Abnahme: Installer zählt nur, wenn das Paket installiert und eine
  System-App ist; eine Installation über die Shell (`initiatingPackageName`) wird als eigener Hinweis gezeigt; Test
  mit gefälschtem Installer.
- [x] READMEs DE/EN nennen den DNS-Wächter nicht bei den Netzverbindungen. Abnahme: ein Satz in beiden, gleich wie
  LEGAL.md.
- [x] Langsamer Server lässt „Verbinde …“ bis zu 60 s je Datei stehen (Lese-Timeout). Abnahme: Gesamtgrenze oder
  kürzerer Timeout, gemessen gegen einen gedrosselten Testserver.
- [x] Verdacht: `EmojiCompat` könnte beim Start Schriftdaten nachladen. Abnahme: Mitschnitt beim ersten Start auf
  einem frischen Gerät; falls ja, abschalten.
- Geprüft und in Ordnung (Nachbau der Ausdrücke außerhalb des Builds): `AppRelease` meldet kein Update bei
  Vorabversion, Entwurf, zwei Tags, fünfteiligen oder überlangen Nummern; kein Hänger bei 1 MiB Eingabe; die
  Umstellung `fetch` → `request` ändert die gepinnten Downloads nicht; Versionsabfrage läuft nur nach Tipp; die
  Hintergrundprüfung nutzt kein Netz. Galaxy Wearable als Installer: gleiches Restrisiko wie jeder andere Eintrag in
  `STORES` (Installer-Name lässt sich per adb setzen), Apps mit Bedienungshilfe oder Geräteadmin bleiben Hinweise.

## Gerätetest 2026-11-25 (S21 Ultra SM-G998B, Android 15; Build aus 68b3db6 als Update über 0.3.17)
- [x] Abnahme der Korrekturen vom 22.11., alles aus dem Bedienbaum gelesen, Crash-Log leer:
  Kopfzeile „Keine bekannten Spuren · 7 Hinweise“ passt in eine Zeile (Bild); Galaxy Wearable und Buds stehen nicht
  mehr unter den Hinweisen; „Datei-Fingerabdrücke. 2 Datei(en) … (z. B. Android/data). Aufklappen“ mit einem Punkt;
  „1 Indikator-Quelle ist veraltet und wurde nicht benutzt (abuse.ch MalwareBazaar Android).“; nach „Quellen laden“
  46/46 statt 45/46 und 23.485 statt 13.589 Spuren, also nimmt GitHub den festen Client-Namen an; Info-Bildschirm
  zeigt unter `stopipv/isdi` „MIT-Lizenz · in der App enthalten“. Basis-Scan: 0 Funde · 7 Hinweise · 3 Lücken,
  20.007 geprüft.
- [x] **„Quellen laden“ im Ergebnis gibt keine Rückmeldung**: Der Knopf in der aufgeklappten Lücke lädt (belegt am
  Startbildschirm), aber im Ergebnis ändert sich 32 s lang nichts, die Lücke bleibt stehen. Abnahme: sichtbarer
  Zustand „lädt …“, danach „geladen – noch einmal prüfen“ oder ein Fehlertext, Test. Erledigt 2026-11-28: Knopf zeigt
  die gerade geladene Liste und ist so lange gesperrt, das Ergebnis steht in einer festen Zeile darunter
  (ResultSourcesFeedbackTest, 2 Fälle). Offen: am Gerät ansehen, sobald wieder eine Liste veraltet ist (auf dem S21
  sind seit dem Test alle 46 aktuell).
- [x] Erklärtext der Lücke sagt „weil einige Listen fehlen oder beschädigt sind“, auch wenn die Liste nur veraltet
  ist (`guide_gap_update_indicators_meaning`). Jetzt „fehlen, veraltet oder beschädigt sind“, DE und EN.
- [x] Widerspruch in einem Bericht: Lücke „Die Tiefenprüfung lief nicht: Das Debugging über WLAN ist aus“ und
  zugleich Hinweis „Debugging über WLAN“ (es war an). Ursache nicht untersucht; möglich ist, dass die eingebaute
  Verbindung nur den Port nicht fand. Abnahme: Ursache am Gerät klären; der Text sagt nur „aus“, wenn es aus ist.
- Offen bleibt: Kopfzeile auf einem schmalen Handy, Mitschnitt des tatsächlich gesendeten Client-Namens.

## Funde 2026-11-25 (CI)
- [x] CI rot nach dem Push von 5cefd75, dreimal in Folge: Maven Central antwortet den Runner-Adressen mit HTTP 429,
  Robolectric bekam seine Android-15-Laufzeit nicht (10 Testklassen scheitern vor dem Start; Meldung nur im
  hochgeladenen Bericht, nicht im Log). b300505: CI nennt Robolectric einen Spiegel über `ROBOLECTRIC_REPO_URL`,
  SHA-512-Prüfung bleibt. Beleg: Datei vom Spiegel bytegleich zur früheren Kopie, Lauf 45523529144 grün (Versuch 2).
- [x] Derselbe 429 trifft auch Gradle-Abhängigkeiten im Schritt „Unsigned release build“ (erster Versuch rot, Neustart
  grün). Die Repositories des Builds bleiben wegen der Reproduzierbarkeit unverändert. Abnahme: fünf Läufe in Folge
  ohne Neustart grün, z. B. durch einen Abhängigkeits-Cache, der auch nach einem roten Lauf gespeichert wird.

## Funde 2026-11-21 (Gerätetest S21 Ultra, 0.3.16 als Update über 0.3.13)
- [x] **Absturz im Ergebnis**: `IllegalStateException: Unknown guidance key: guide_gap_builtin_adb_meaning`, sobald die
  Lücke „Debugging über WLAN ist aus“ ins Bild scrollt (S21 Ultra, Android 15, 0.3.16, Crash-Log 15:58). Trifft jedes
  Gerät, das einmal eingebaut gekoppelt war und dessen WLAN-Debugging aus ist (z. B. nach Neustart). Ursache: Die
  handgeschriebene Tabelle `guidanceStringId` kannte den Schlüssel nicht; GuidanceTest prüfte nur die XML-Dateien.
  Fix 757873c mit Test `everyKeyResolvesInTheResultScreen`. Abnahme S21 mit 0.3.17: Ergebnis bis ans Ende gescrollt,
  Lücke sichtbar und aufgeklappt („Was bedeutet das?“, „Was kann ich tun?“, Knopf), Crash-Log leer.
- [x] Zeitraum „App-Installationen“ auf dem S21 Ultra zeigt ein reales Datum: „reicht bis 19.08.2024“ (0.3.16,
  Bedienbaum 2026-11-21), nicht mehr 31.12.2008.
- [x] S21: „Galaxy Buds2 Pro“ und „Galaxy Wearable“ standen als „Nicht aus einem App-Store installiert (Installiert
  von: com.samsung.android.app.watchmanager)“ unter den Hinweisen. Galaxy Wearable aktualisiert sich selbst und
  installiert die Plugins. Jetzt in `AppAnalyzer.STORES`, Test `samsungSystemUpdatersAreNotSideloading` erweitert.
  Offen: auf dem S21 mit 0.3.17 nachsehen, dass beide Hinweise weg sind (Gerät war gesperrt).
- [x] **Update-Prüfer für die App** (Wunsch Belkis 2026-11-21): Nach „Quellen aktualisieren“ liest die App bei
  `api.github.com` nur die Versionsnummer des neuesten Releases (`AppRelease`, `IocStore.latestAppVersion()`); ist sie
  höher, erscheint „Spyhound x ist da. Du hast y.“ mit Knopf „Download-Seite öffnen“ (Browser, nur auf Tipp). Kein
  Laden oder Installieren durch die App, kein neues Recht, kein Netzwerk ohne diesen Tipp. LEGAL DE/EN, README DE/EN,
  SPEC, WORKFLOW und der Datenschutztext in der App nennen es. Beleg: AppReleaseTest (4 Fälle: nur glatte
  Final-Releases, Zahlenvergleich, Unlesbares meldet nie ein Update), Bild `start_app_update_*`, 412 Tests grün.
  Offen: Der Hinweis lässt sich erst mit dem nächsten Release nach 0.3.17 am echten Gerät sehen; er gilt nur bis zum
  App-Neustart. F-Droid (ab 2027-02): prüfen, ob der Hinweis dort auf F-Droid statt GitHub zeigen soll.
- [x] Nach einem App-Update mit neuem Pin heißt eine früher geladene Liste „beschädigt“ („1 Indikator-Quellen sind
  beschädigt und wurden nicht benutzt (abuse.ch MalwareBazaar Android)“, S21 nach Update 0.3.16 → 0.3.17). Sie ist
  nur veraltet. Abnahme: eigener Text „veraltet – Quellen aktualisieren“, richtige Einzahl, Test. Erledigt e1cfe9b:
  `IocStatus.outdated` für nicht mitgelieferte Quellen, deren Datei den Pin verfehlt (wird weiter nie geladen);
  „1 Indikator-Quelle ist veraltet …“ / „N … sind veraltet …“ DE und EN, Einzahl auch bei „beschädigt“; Knopf
  „Quellen aktualisieren“ bleibt. Tests IocSourceStatusTest, IndicatorSourceGapTest. Am S21 gesehen 2026-11-25.
- [~] Neue Geräte für die Gerätebreite: TABWEE W90 (Android 16), Galaxy Tab A8 SM-X200 (Android 14). Abnahme: 0.3.17
  installiert, Start + Basis-Scan ohne Absturz, Hinweise auf Falschmeldungen geprüft. Tab A8 erledigt 2026-11-21 mit
  der veröffentlichungsfertigen APK (23f01fee…): Neuinstallation, Einführung, Basis-Scan 0 Funde · 3 Hinweise · 4
  Lücken, 1.334 geprüft, alle Lücken bis „Prüfumfang“ durchgescrollt, Crash-Log leer. Hinweise plausibel (Family Link
  als Doppelnutzen-Hinweis, Patch 2025-08, WLAN-Debugging). W90 offen (war von einer anderen Sitzung belegt).
- [x] Bedienhilfen-Text der Lückenkarten endet doppelt: „… fehlt.. Aufklappen“ (Bedienbaum Tab A8). Abnahme: ein
  Satzzeichen, Test auf den zusammengesetzten Text. Erledigt 73beb79: `joinAccessibilitySentenceParts` setzt „. “ nur,
  wenn der Teil davor kein Satzende hat; JoinAccessibilitySentencePartsTest (7 Fälle, beide echten Texte). Am S21 im
  Bedienbaum gelesen 2026-11-25.
- [x] MalwareBazaar-Wochen-Update: 10.095 Hashes (+146, 0 entfernt, 0 Positivlisten-Treffer), e57e8f2; Pin e230838,
  gepinnte Datei online geladen, SHA-256 aca34316… gleich. Prüfumfang jetzt 10.228 Fingerabdrücke, 150 Familien.
  Nächster Abruf frühestens 2026-11-28. Der Schlüssel liegt im Vault (`infra/dev`), Abruf mit
  `vault run ABUSECH_AUTH_KEY=ABUSECH_AUTH_KEY -- python3 scripts/fetch-malwarebazaar.py`.

## Funde 2026-11-19 (Issues #3, #4)
- [x] Kurzfassung zum Teilen (`spyhound-local-handoff`, Format von Damadori/@IA-DAMA in #3): „Bericht teilen“ fragt
  „Ganzer Bericht“ oder „Kurzfassung“; JSON nur mit Anzahlen, Indikatorname + Quelle, Lücken als Codes, nie Apps,
  Gerät, Pfade oder Trefferwerte. `ReportHandoff.kt`, `docs/HANDOFF.md`, Credit in README/HANDOFF. Beleg: 5 neue Tests
  (u. a. „nichts Persönliches verlässt das Handy“), 402/402 grün, verifyRoborazzi grün; Pixel 9 (Release-Test-Build):
  Dialog ohne Überlappung (erster Entwurf: „Abbrechen“ lag über „Kurzfassung“, behoben), Teilen-Menü zeigt das JSON.
  Commit 332e977. Abnahme Pixel 11 Pro XL 2026-11-19: Teilen-Dialog sauber, Scan 0 Funde, 10 harmlose Hinweise.
  „Was ist neu“ steht in 0.3.17. Rückmeldung Damadori 2026-11-20: Empfänger-Prototyp mit v1 geprüft (37 Bench-Checks,
  7 synthetische Kurzfassungen), v1 bleibt unverändert; der echte Teilen-Weg Spyhound → Empfänger-App ist dort noch
  ungeprüft.
- [x] Ergebnis zeigte „nur letzte 0 Stunden“, wenn das Systemprotokoll nur Minuten zurückreicht (Pixel 11 Pro XL hat
  einen 256-KiB-Logpuffer). Jetzt „weniger als 1 Stunde“. Beleg: 0ca80ea, TimeRangeTest (+1 Fall), Pixel 11 Pro XL.
- [x] #4 (Bauen ohne Gradle wie ytsave): geprüft, nicht übernommen – ytsave ist Java/XML ohne Compose, AARs, R8,
  Prüfsummen; Spyhound braucht Compose-Plugin, AAR-Merge, R8, Robolectric und hat reproduzierbare/F-Droid-Builds.
  Übernommen: `distributionSha256Sum` im Wrapper (offizieller Wert services.gradle.org), Beleg: `./gradlew --version`
  mit leerem Gradle-Home → „Gradle 9.6.1“.

## Funde 2026-11-15 (ZBT 3.0, Apache-2.0, Klon 2525377)
- [x] `iocs/curated_targeted.txt` übernehmen (1.231 Zeilen: Hashes + 17 Paketnamen gezielter Spyware; Lookout, Volexity, Unit42, Talos, Amnesty). Abnahme: als gepinnte Quelle mit Lizenz/Herkunft je Publisher in NOTICE (Amnesty CC BY 2.0), SHA-1-Zeilen nur gegen ganze Datei, 0 Falschtreffer auf Positivliste. Erledigt: c97c43a, 921 Einträge, 383/383 Tests.
- [x] Cornell-ISDi-Paketliste (MIT, stopipv/isdi): Stalkerware als Fund, Dual-Use nur als Hinweis. Abnahme: Test mit Beispielpaketen, keine Store-App mit Dual-Use als Fund. Erledigt: 161bd16, 628 App-IDs als Fund, Dual-Use als ein Hinweis je App (DUAL_USE_APP), 389/389 Tests.
- [x] Cellebrite-USB-Spuren (5 VID:PID, logcat „USB device attached“) in der Tiefenprüfung. Abnahme: Parser-Test mit Beispielzeile; Lücke nennen, wenn logcat zu kurz zurückreicht. Erledigt: ed1dbe3 + 17d1f71, 397/397 Tests; Tiefenprüfung liest logcat jetzt mit `-v threadtime` (Pixel 9: 33162/33168 Zeilen mit Zeitstempel, Spanne 2 h 18 min, 0 Treffer).
- [ ] Device-Owner, Always-on-VPN, abgeschaltete Restricted Settings als Hinweis mit „Entfernen kann den Täter warnen“. Abnahme: Pixel-Test, kein Hinweis auf sauberem Gerät.
- [ ] Offline-Linkprüfung (Signal-/WhatsApp-Kopplungsköder, Doppelgänger-Domains) für SMS. Abnahme: Testsätze, 0 Treffer auf normalen Links.
- [x] Zurück an ZBT (nur nach Belkis' OK): fehlende Stores in `_AN_STORES` (Droid-ify, Neo Store, Obtainium, Samsung updatecenter), doppelte hihonor-Zeile; ESET-Android-Listen, die ZBT fehlen (vorher Abgleich: BadBazaar hat ZBT schon über Volexity). Stores + hihonor: PR #50 übernommen als ZBT cd16c7c (signierter Commit, Credit an BEKO2210). ESET-Abgleich erledigt 2026-11-15: 14 Listen gegen ZBT origin/main (2525377), 6 komplett drin; BadBazaar 2 von 5 Hashes + 2 App-IDs fehlten → Branch `android-eset-badbazaar` (bfb64e5, 3846 Tests grün), PR #51 übernommen als ZBT 7e7f8b9; beide kommen ins nächste ZBT-Release. ProSpy/ToSpy steht in ZBTs `_NOT_TAKEN`-Test = bewusst abgelehnt; NGate, SpyLoan, CallPhantom, PWA-Phishing, PromptSpy, EvilVideo sind Massen-/Finanz-Malware, außerhalb `curated_targeted`.

## Funde 2026-11-13
- [x] „Handy absichern“ zeigte auf Android 17 USB-Debugging, WLAN-Debugging und Entwickleroptionen als „Aus“ mit Haken, obwohl alle drei an waren (Pixel 11, Screenshot Belkis 03:05; `settings get` = 1/1/1). Sicherheitsrelevant: falsche Entwarnung. Jetzt `DebugSwitches`: ab SDK 37 gilt eine gemeldete 0 als „nicht prüfbar“ (kein Haken, „Öffnen“), Beweise schlagen die Einstellung (eigener mDNS-Dienst ⇒ WLAN-Debugging an; Shell der tiefen Prüfung liest `settings get global …`; ein Debug-Schalter an ⇒ Entwickleroptionen an). Der Scan nutzt dieselbe Logik, damit Hinweise wie „WLAN-Debugging an“ nicht verschwinden. Beleg: HardeningTest (+2), Screenshot `hardening_android17`, 382/382 Tests.
- [x] Keine Kopplungs-Benachrichtigung auf Android 17 (Pixel 11 Pro XL, CP4A.261105.040.D1; Belkis nach App-Reset): Android meldet Apps `adb_wifi_enabled` **und** `development_settings_enabled` als 0, obwohl beides an ist. Die Einrichtung blieb bei Schritt 1 und ignorierte den offenen Kopplungsdialog. Jetzt gilt WLAN-Debugging als an, sobald das Telefon seinen eigenen `_adb-tls-connect`- oder `_adb-tls-pairing`-Dienst per mDNS zeigt; beim Fund des Dialogs wird sofort neu geprüft und die Benachrichtigung gepostet (der Prozess wird ~10 s nach dem Wechsel in die Einstellungen eingefroren). Wiederverbinden vor dem Scan sucht bei „aus“ kurz (2 s) statt gar nicht. Beleg: 0.3.15-Release-Build auf dem Pixel 11, Schritt 1 abgehakt, Benachrichtigung id 4712 mit Eingabefeld ~1 s nach Öffnen des Dialogs; 376/376 Unit-Tests grün. Offen: Code-Eingabe und Tiefen-Scan durch Belkis.

## Funde 2026-11-11
- [x] Honor-Store fehlte in `AppAnalyzer.STORES` (`com.hihonor.appmarket`, `com.honor.appmarket`): Store-Apps mit Rechten galten auf Honor-Handys als „außerhalb eines Stores installiert“. Gefunden in interplains/Zero-Breach-Toolkit#43 (gleicher Fehler im Desktop-Toolkit). Beleg: `honorStoreIsNotSideloading`, ScanIocEdgeCasesTest 13/13. Geht mit 0.3.15 raus.
- [x] Quellen-Update aus Festland-China (erledigt 2026-11-12: `IocStore.withMirror`, DownloadMirrorTest 4/4; live alle 48 gepinnten Dateien über api.github.com geladen, 48/48 SHA-256 gleich; Grenze: ohne Anmeldung 60 API-Abrufe/Stunde je IP, also ein volles Ersatz-Update pro Stunde; nicht aus China selbst getestet): raw.githubusercontent.com dort nicht erreichbar (ZBT#43). Abnahme: Ausweich-URL über `api.github.com/repos/{repo}/contents/{path}?ref={commit}` mit `Accept: application/vnd.github.raw`, gleiche SHA-256-Prüfung; Unit-Test mit Fake-Fehler auf raw.

## Runde 2026-11-28 – alle offenen Befunde vom 22., 25. und 28.11. behoben (455 Tests, Lint, Bildvergleich grün)
Belege je Paket; die abgehakten Einträge stehen weiter unten bei ihrem Fundtag.
- 82a1ad6 **Quellen laden**: Die Rückmeldung zählt nur wirklich geladene Dateien („46 Quellen bereit · alle schon
  aktuell“ / „… · 1 neu geladen“), nennt den Grund eines Fehlers in der gewählten Sprache (keine Verbindung, GitHub
  antwortet nicht, Speichern fehlgeschlagen, Prüfsumme passt nicht) statt immer „Keine Verbindung“, hat zwei Zeilen
  Platz und rückt in der Ergebniskarte ins Bild. Eine tröpfelnde Übertragung endet nach 90 s (Timeouts 15 s/20 s).
  Einzahl bei „1 Indikator-Quelle ist noch nicht geladen“. Tests UpdateFailureTest, ResultSourcesFeedbackTest.
- e3c4bc3 **Ergebnis**: ResultScreenAllKindsTest rendert jede Fund-, Hinweis- und Lückenart in DE und EN und klappt
  jede Karte auf (rund 60 Karten). Der Knopf „Tiefere Prüfung einrichten“ löst die Abhilfe der eigenen Lücke aus;
  die Root-Lücke („Du musst nichts tun“) hat keinen Knopf mehr. Lückentext sagt „Die eingebaute Verbindung ist
  getrennt“ statt „Debugging über WLAN ist aus“. Die Texte des Scan-Ablaufs liegen in `EngineTexts`, der
  Abdeckungstest liest sie per Reflexion. Aufgeklappte Karten bleiben nach dem Scrollen offen.
- bef7011 **Fremde Apps**: Browser, Teilen, Wählhilfe, Dateiauswahl und VPN-Freigabe laufen über `openExternal`; ohne
  passende App kommt der Hinweis „Auf diesem Gerät gibt es keine App, die das öffnen kann.“ (OpenExternalTest). Die
  Frage nach Benachrichtigungen kommt nicht mehr beim Start.
- 8b51a7f **Installer über die Shell**: Ein Store-Name mit Auftraggeber `com.android.shell` gilt als Fremdinstallation
  („Über USB-Debugging installiert, nennt aber einen App-Store als Quelle“). LookupTablesTest schickt jede echte
  Quelle und Prüfung durch Titel-, Lizenz-, Namens- und Radar-Tabelle; ISDi hat jetzt einen Titel. Geleerte
  Verlaufseinträge heißen nach ihrer Art und werden bei Gleichheit nummeriert.
- b965127 **Kein Netz ohne Auftrag**: mDNS-Suche ab Android 17 nur noch bei gekoppelter tiefer Prüfung oder
  installiertem Shizuku (LocalNetworkQueryTest). Der Emoji-Initialisierer ist aus dem Manifest entfernt (im
  zusammengeführten Manifest geprüft). LEGAL 2.5, Datenschutztext und READMEs nennen die lokale mDNS-Anfrage, die
  READMEs den DNS-Wächter.
- 4e9bad6 **Alter der Listen**: `assets/iocs/as_of.txt` trägt das Datum des Pin-Stands; Start, Ergebnis und Textbericht
  zeigen „Stand der Listen“, ab 91 Tagen kommt ein ruhiger Hinweis. Eine einmal erkannte neuere Version bleibt über
  Neustart und Netzfehler erhalten (IndicatorAgeTest; ein Test hält das Datum mindestens so neu wie den
  MalwareBazaar-Abruf).
- e408cf3 **CI**: `scripts/ci-gradle.sh` wartet und wiederholt nur bei HTTP 429 des Paketservers.
- Am Gerät gesehen (Galaxy A15, Build aus e408cf3 als Update über 0.3.18): Start ohne Benachrichtigungs-Dialog, „Stand
  der Listen: 28.11.2026“ am Start und im Ergebnis, „46 Quellen bereit · alle schon aktuell“ ungekürzt, Basis-Scan
  0 Funde · 9 Hinweise · 3 Lücken, Crash-Log leer.
- [x] Am Gerät belegt (Galaxy A15, 2026-11-29, Beleg-Build mit falschem Pin, Listendatum 01.08. und Versionsname
  0.3.17, nach den Belegen wieder durch den regulären Build ersetzt): „Eine Liste passt nicht zu ihrer Prüfsumme und
  wird nicht benutzt“ bei 45/46 Quellen; „Keine Verbindung – später erneut versuchen“ bei gesperrtem Netz nur für
  Spyhound; „Die Listen sind über 90 Tage alt …“ mit „Stand der Listen: 01.08.2026“ am Start und im Ergebnis;
  „Spyhound 0.3.18 ist da. Du hast 0.3.17.“ bleibt nach Beenden und Neustart ohne Netz stehen; ohne Browser (Chrome
  kurz deaktiviert, danach wieder an) Meldung „Auf diesem Gerät gibt es keine App, die das öffnen kann.“ und kein
  Absturz; leere Test-App mit `adb install -i com.android.vending` → Hinweis „Über USB-Debugging installiert, nennt
  aber einen App-Store als Quelle“ (Test-App danach entfernt). Start ohne eine Zeile zu Emoji-Schrift im Log.
- [ ] mDNS-Anfrage auf Android 17: kein Gerät mit Android 17 im Netz (A15, Tab S9, W90 haben Android 16). Abnahme:
  Mitschnitt auf einem Android-17-Gerät ohne mDNS-Anfrage vor der Einrichtung.
- [ ] CI-Wiederholung hat noch keinen echten 429 erlebt. Abnahme: ein Lauf, der wegen 429 wartet und dann grün wird.
- [x] 08cf24a Abgestürzte Root-Shell: eigene Lücke `ROOT_RETRY` mit Text und Knopf „Root anfragen“ (GuidanceTest).

## Release 0.3.21 (2026-12-17) – neue Listen
- [x] Release-Commit: versionCode 26 / 0.3.21, „Was ist neu“ DE/EN, fastlane-Changelog 26, Stand der Listen
  2026-12-17. Inhalt: MalwareBazaar 10.252 Hashes (+100), Phishing.Database ffc62fab (2026-12-10), CI-Wiederholung bei
  „Plugin … was not found“ (Ursache ist ein verdeckter 429 von Maven Central, in der Cloud mit
  `--refresh-dependencies` gesehen). 473 Tests, Lint, Bildvergleich grün.
- [x] Veröffentlicht nach Belkis' OK: github.com/BEKO2210/spyhound/releases/tag/v0.3.21, Tag-Commit aeb5112.
  APK-SHA-256 2ef4c11bdf517992ec4d12ae07de4f395f556506c86916b0c47b2061b9ed619d, Signatur 2ae3bd1b… wie bisher, Rechte
  identisch zu 0.3.20, `REPRODUCIBLE: 473 files identical`, Download gegen SHA256SUMS geprüft. `check-pins.py` vor dem
  Tag: 0 veraltet.

## Release 0.3.20 (2026-12-03) – Kopplung sagt, wenn Benachrichtigungen aus sind
- [x] Veröffentlicht nach Belkis' OK: github.com/BEKO2210/spyhound/releases/tag/v0.3.20, Tag-Commit 46e6f9b.
  APK-SHA-256 3583aa25c721757fb49effe0cb15eeba4cf810d8511371fc5c5b61e5b4144a11, Signatur 2ae3bd1b… wie bisher, Rechte
  identisch zu 0.3.19, `REPRODUCIBLE: 473 files identical`, Download gegen SHA256SUMS geprüft. StevenBlack-Pin neu
  (eine Domain), Stand der Listen 2026-12-02.
- [x] Tab S9 Ultra: 0.3.20 als Update über 0.3.10 installiert, Prozess gestartet und am Leben, kein Spyhound-Absturz
  im Protokoll. Die Oberfläche wurde nicht angesehen: Auf Tablet und A15 lief gleichzeitig ein Ordo-Test, darum
  dort nichts angetippt. Der Fix selbst ist am A15 mit dem Build aus d43b10c belegt (siehe unten).
- [x] CI-Lauf 46990679389 war im ersten Versuch rot: „Plugin org.jetbrains.kotlin.plugin.compose 2.4.10 was not found“
  nach 11 s, zweiter Versuch grün ohne Änderung. `scripts/ci-gradle.sh` wiederholt nur bei „429“ im Text und erkennt
  diesen Fall nicht. Abnahme: Wiederholung auch bei „was not found in any of the following sources“ für Plugins,
  höchstens zweimal; ein echter Tippfehler in der Plugin-Version bleibt rot.
  Erledigt 2026-12-17: `ci-gradle.sh` wiederholt bei „Plugin [id: …] was not found in any of the following sources“
  höchstens zweimal (429 weiter bis dreimal), `scripts/test_ci_gradle.sh` 8/8 grün mit nachgebautem Gradle (u. a.
  „Tippfehler bleibt nach 3 Läufen rot“), läuft als erster CI-Schritt. Gleicher Fehler traf auch Lauf 46992520466
  (3b9c423) auf main. Offen: ein echter CI-Lauf, der so wiederholt und grün wird.

## Fund 2026-11-29 (Belkis am A15: „ich kann keinen Deep-Scan machen“) – Kopplung ohne Benachrichtigung
- [x] Ursache am Gerät gelesen: `POST_NOTIFICATIONS: granted=false, USER_FIXED`, WLAN-Debugging an, 0 aktive
  Spyhound-Benachrichtigungen. Nach zwei Ablehnungen zeigt Android keinen Dialog mehr; Spyhound postete den
  Kopplungscode ins Leere und sagte nichts. Auch „Erlauben“ am Start tat dann nichts. Betrifft alle Versionen.
- [x] Behoben (lokal, noch nicht veröffentlicht): Der Assistent zeigt oben „Benachrichtigungen sind aus“ mit Knopf
  „Benachrichtigungen erlauben“; zeigt Android keinen Dialog, öffnet der Knopf die Benachrichtigungs-Einstellungen
  von Spyhound. Gleiches für „Erlauben“ am Start; nach der Rückkehr stimmt die Anzeige. NotificationAskTest
  (Entscheidung, Ziel der Einstellungen, Karte da/weg, Knopf ruft).
- [x] Gerätebeleg (Galaxy A15, 2026-12-02, Build aus d43b10c, Recht stand auf `granted=false, USER_FIXED`): Assistent
  zeigt „Notifications are off“ mit Knopf; Tipp öffnet `Settings$AppNotificationSettingsActivity` von Spyhound; nach
  dem Einschalten `granted=true`, zurück in Spyhound ist die Karte weg und 1 Spyhound-Benachrichtigung aktiv
  (vorher 0).
- [x] Ganzer Weg am A15 (2026-12-02): Belkis tippte den Code in die Benachrichtigung, Assistent zeigt „Deep check is
  ready“, Kopplungs-Benachrichtigung danach weg, kein Absturz im Protokoll.

## Release 0.3.19 (2026-11-29) – Rechte auf der App-Karte, ruhige Scan-Anzeige, alle Schritte auf kurzen Handys
- [x] Veröffentlicht nach Belkis' OK („Veröffentliche 0.3.19 ausdrücklich“):
  github.com/BEKO2210/spyhound/releases/tag/v0.3.19, Tag-Commit 51191bb, CI-Lauf 46280885509 grün.
  APK-SHA-256 9f076ffadb859fa424f0eccd408a4551d8f1d4093564a1d20e7edf06e2db3052, Signatur 2ae3bd1b… wie 0.3.18, Rechte
  identisch zu 0.3.18, `REPRODUCIBLE: 473 files identical`, Download gegen SHA256SUMS geprüft. Genau diese APK lief
  vorher auf dem Galaxy A15 als Update, Start ohne Absturz. Listen unverändert (Stand 2026-11-28).

## Runde 2026-11-29 – Gerätebelege, Scan-Anzeige, Rechte auf der Karte (469 Tests, Lint, Bildvergleich grün)
- [x] 08cf24a Erklärung zum Sideload-Hinweis nennt jetzt auch „kein Symbol im App-Menü“ (am A15 gesehen: Karte sprach
  von weitreichenden Rechten bei einer App ohne jedes Recht).
- [x] 9fdac3d Wunsch Belkis: **Scan-Anzeige**. Der wandernde Lichtstreifen auf der laufenden Zeile sah wie ein
  Zeichenfehler aus. Jetzt ruhige, runde Tönung und ein Bogen, der um den Ring läuft; ohne Bewegung ein Bernstein-Ring.
- [x] 9fdac3d Wunsch Belkis: **Was darf welche App**. Zugeklappte App-Karten zeigen die Rechte als Marken (Mikrofon,
  Genauer Standort, Bedienungshilfe …) und lesen sie vor. Aus dem Hinweistext gelesen (`LeadAbilities`), darum auch
  für gespeicherte und übersetzte Berichte. Tests: LeadAbilitiesTest nimmt die Texte aus dem echten Analyzer in DE/EN,
  ResultAbilityMarksTest prüft zugeklappt, Vorlesetext und kleines Handy mit doppelter Schrift, Bild `result_abilities`.
- [x] Fund am A15, behoben: Auf kürzeren Handys wurden die fünf Schritt-Zeilen gequetscht, „Tiefenprüfung“ lag unter
  „Abbrechen“. Das Radar gibt jetzt nach (96–260 dp), unter 700 dp Höhe engere Zeilen ohne Einleitungssatz.
  ScanLayoutTest (A15-Maß, hohes Handy, 360×640) schlägt gegen den alten Stand fehl (2 von 3) und ist jetzt grün.
  A15: alle fünf Zeilen im Abstand von 135 px, Scan 0 Funde · 9 Hinweise · 3 Lücken, Crash-Log leer.
- [ ] Offen: Bei sehr großer Schrift (ab ~1,5-fach) auf kurzen Handys kann die Schrittliste wieder eng werden.
  Abnahme: ScanLayoutTest mit Schriftgröße 1,5 auf 384×760 grün.
- [ ] Offen: Beim kleinen Radar ragt die Beschriftung „TIEFENPRÜFUNG“ leicht in den Radarrand. Abnahme: Foto A15 ohne
  Überlappung.

## Release 0.3.18 (2026-11-28) – „veraltet“ statt „beschädigt“, ehrliches Urteil, kein Gerätemodell an GitHub
- [x] Veröffentlicht nach Belkis' OK: github.com/BEKO2210/spyhound/releases/tag/v0.3.18, Tag-Commit b6239fd.
  APK-SHA-256 4822ffd909b44e522c085fb1b384e539b15721f6f9c48cf0a0eefc0aa36e4c90, Signatur 2ae3bd1b… wie bisher, Rechte
  gleich 0.3.17. `verify-reproducible.sh`: REPRODUCIBLE, 472 Dateien gleich. Download geprüft (`sha256sum -c` OK),
  `releases/latest` zeigt v0.3.18. 427 Tests, Lint, Bildvergleich grün; CI-Lauf 46162270142 grün im ersten Versuch.
- [x] MalwareBazaar-Wochen-Update: 10.152 Hashes (+57, 0 entfernt, 0 Positivlisten-Treffer), c87a76f; Pin 945c831,
  gepinnte Datei online geladen, SHA-256 a74f6de0… gleich. Prüfumfang 10.285 Fingerabdrücke, 150 Familien. Nächster
  Abruf frühestens 2026-12-05.
- [x] `check-pins.py`: StevenBlack-Liste auf Stand 2026-11-24 (af09103, +241 Zeilen), danach „0 outdated“.
- [x] Abnahme am Gerät, 2026-11-28 nach der Veröffentlichung, Galaxy A15 (SM-A156B, Android 16, 1080 px breit) mit
  den veröffentlichten APKs: 0.3.17 neu installiert, „Weitere Quellen laden“ → 46/46 und der Hinweis **„Spyhound
  0.3.18 ist da. Du hast 0.3.17.“** mit Knopf „Download-Seite öffnen“ (erstes Mal am echten Gerät, Bild). 0.3.18 als
  Update darüber: Start zeigt 45/46, Basis-Scan 0 Funde · 9 Hinweise · 4 Lücken, Kopfzeile „Keine bekannten Spuren ·
  9 Hinweise“ passt auch hier in eine Zeile; Lücke „1 Indikator-Quelle ist veraltet …“, Erklärtext mit „veraltet“;
  „Quellen laden“ in der Karte zeigt den Namen der Liste im Knopf und danach „Alle 46 Quellen aktuell …“ darunter;
  „… fehlt. Aufklappen“ mit einem Punkt; Crash-Log leer. Der Knopf „Download-Seite öffnen“ wurde nicht getippt.
- [x] Rückmeldung zählt falsch: „Alle 46 Quellen aktuell – 16 neu geladen und geprüft“, obwohl nach dem Update nur
  eine Liste neu geladen wurde; schon vorhandene, geprüfte Dateien zählen mit (`IocStore.update`, `ok++` vor dem
  Laden). Abnahme: die Zahl nennt nur wirklich geladene Dateien, Test.
- [x] Die Rückmeldezeile ist auf 1080 px abgeschnitten („… 16 neu geladen u…“), am Start wie in der Karte. Abnahme:
  ganzer Satz lesbar (kürzerer Text oder zwei Zeilen im festen Platz), Bildtest auf Handy-Breite.
- [x] In der Karte liegt die Rückmeldezeile unter der unteren Leiste, wenn der Knopf am Bildschirmrand steht (A15):
  sichtbar erst nach Scrollen. Abnahme: Karte scrollt die Zeile ins Bild, sobald sie erscheint.
- [x] Die Frage nach Benachrichtigungen kommt beim ersten Start vor der Einführung und nach „Nicht erlauben“ beim
  nächsten Start noch einmal. Abnahme: erst fragen, wenn die Hintergrundprüfung eingeschaltet wird.

## Release 0.3.17 (2026-11-21) – Kurzfassung, Absturz-Fix, Update-Prüfer
- [x] Kurzfassung beim Teilen (332e977), „weniger als 1 Stunde“ (0ca80ea), Absturz der Lücke „WLAN-Debugging aus“
  (757873c), Update-Prüfer (ae12578), Galaxy Wearable als Installer (9c84c70), MalwareBazaar 10.095 (e57e8f2, e230838).
- Beleg: 412 Tests, Lint und Bildvergleich grün; `check-pins.py` 0 veraltet; APK aus Tag b6074f7 gebaut, SHA-256
  8ec1d300…, CI 44920554215 grün, Signatur 2ae3bd1b…, Rechte wie 0.3.16, `verify-reproducible.sh`: 472 Dateien gleich; Download per
  `sha256sum -c` OK. Geräte: S21 Ultra (Absturz-Fix abgenommen), Tab A8 (Neuinstallation, Basis-Scan, „Alle 46
  Quellen aktuell – 16 neu geladen und geprüft“, Crash-Log leer). Belkis: „ja danach releasen“.
  github.com/BEKO2210/spyhound/releases/tag/v0.3.17

## Release 0.3.15 (2026-11-13) – Android 17: Kopplung + Absichern-Karte
- [x] Kopplungs-Benachrichtigung auf Android 17 (b8e09b8): Pixel 11, Benachrichtigung ~1 s nach Öffnen des Dialogs.
- [x] Versteckte Debug-Schalter „nicht prüfbar“ statt „Aus ✓“ (87afad8). Belkis: „Jap funktioniert“.
- [x] Honor-Store (6a69eda), GitHub-API-Ersatzweg (bd5c2a7), MalwareBazaar 9.949 (addc230), StevenBlack-Pin.
- Beleg: CI 43352343942 grün, verify-reproducible 470 gleich, Signatur 2ae3bd1b…, Download per `sha256sum -c` OK. Belkis: „Go“.
  github.com/BEKO2210/spyhound/releases/tag/v0.3.15

## Release 0.3.14 (2026-11-05) – Abbrechen repariert, Audit-Korrekturen
- [x] Abbrechen stoppt den ganzen Scan (f5cf076): auf dem S21 nach ≤ 0,5 s wieder Startbildschirm (Bilder), 0.3.13 lief weiter.
- [x] Audit R1–R3, Lint 0 Errors, DNS-Wächter nennt DoH/IP-Grenzen, MalwareBazaar-Text „Liste per Quellen aktualisieren“.
- [x] Android 10: Dateizugriff per Laufzeit-Dialog, Dateiprüfung liest den Speicher (requestLegacyExternalStorage, c9a783f).
- [x] Start: „Wer darf was“ und „Verlauf“ als ganze antippbare Karten mit Pfeil (8eed304); „1 Quelle fehlt“ (Plural).
- Geräte: Pixel 11 (Belkis: „läuft“), Galaxy S21 Ultra (Scan, Zeitraum, Abbrechen), API-29-Emulator. Belkis: „Go“.

## Release 0.3.13 (2026-11-05) – Wünsche Belkis 2026-11-05
- [x] **MalwareBazaar**: 9.919 Android-APK-Hashes (offizieller Gesamt-Export, Zustimmung abuse.ch ST7319719), nur auf
      dem Gerät geladen, gepinnt 3199eb1/SHA-256; 0 Treffer gegen 1.143 APKs (Pixel 11 + Pixel 9) und Positivliste.
- [x] **abuse.ch: Spenden geklärt** – GitHub Sponsors (freiwillig, ohne Freischaltung) offengelegt, abuse.ch hat es
      bestätigt (Belkis, 2026-11-05).
- [x] **Malware-Hinweis schöner**: Umfangskarte statt Textwand (Anzahl, geladene Quellen, Familienzahl, ehrliche
      Grenze), Familien aufklappbar ohne Groß/Klein-Dubletten; keine „Lücke“ mehr, denn der Abgleich lief. Screenshots
      DE/EN zu/offen angesehen. Details: `docs/handoff/malware-coverage.md`.
- [x] **Verlauf**: bis 30 Prüfungen (auch Hintergrund) nur auf dem Gerät, nicht im Backup, persönliche Fundstellen
      entfernt; Liste, altes Ergebnis, Einzel-/Gesamtlöschen mit Rückgängig; LEGAL DE/EN. Tests + Screenshots angesehen.
      Merge-Fund: Verlauf verlor die Umfangskarte (behoben, Test). Übergabe: [history.md](handoff/history.md).
- [x] **Startbildschirm**: Laufband mit belegbaren Aussagen (live Zahlen, nur aktive Quellen), sanfteres Einklappen
      (220 dp, weiche Kurve, Einrasten), Bewegung-reduzieren respektiert.
- [x] **Abbrechen** wirkt sofort: laufende Shell-Befehle werden unterbrochen, Neustart wartet auf den alten Scan
      (6d8f599, 3 Unit-Tests). Auf dem Pixel vorher: Scan lief nach „Abbrechen“ bei 79 % weiter.
- Belkis hat die Test-APK unterwegs getestet: „Go mit allem“.

## Zeitraum „App-Installationen“ (2026-11-05)
- [x] (Abnahme 2026-11-21: S21 zeigt 19.08.2024) S21 Ultra zeigte „reicht bis 31.12.2008“, Pixel „01.01.2020“ – Platzhalter. Fix f3fdeeb: Daten vor dem Erscheinen
      der Auslieferungs-Android-Version (`ro.product.first_api_level`, −6 Monate) fallen weg; Unit-Test mit beiden Daten
      grün. Abnahme offen: S21 zeigt ein reales Datum (Sperrbildschirm unterbrach den Gerätetest).

## Ergebnis auf kleinen Handys (2026-11-03)
- [x] Zusammenfassung scrollt als erstes Listenelement mit; Kopfbereich blendet leicht aus, Fußbuttons bleiben fest.
      Tablet unverändert. Unit-Tests + verifyRoborazzi grün, 4 Ergebnisbilder (DE/EN, Fund/Hinweis) neu, nichts abgeschnitten
      (ea9ef8d). Signiert aufs Pixel 11 installiert. Belkis auf dem Pixel: „Läuft“ → Release 0.3.12.

## Release 0.3.9–0.3.11 (2026-11-03) – 0.3.9/0.3.10 nur Build-Fixes für F-Droid (verification-metadata für leeren Gradle-Home, kein „Dependency metadata“-Signaturblock); F-Droid-Pipeline 0.3.10 grün, „compared built binary to supplied reference binary successfully“. 0.3.11: Startbildschirm passt auf kleine/gezoomte Handys (Radar skaliert mit Höhe, < 700 dp scrollt alles, beim Scrollen schrumpft Radar auf 55 % und Statusleiste auf Icons, fingergeführt), 3 ungenutzte Rechte aus libadb entfernt, LEGAL/App-Text nennen jede Netzwerknutzung. Belkis auf Samsung-Handy mit Anzeigezoom: „läuft super“. Reproduzierbar (466) + apksigcopier lokal bestanden.

## Release 0.3.8 (2026-11-03) – Bedienhilfen: Startbildschirm unter offenen Seiten für Bildschirmleser ausgeblendet (Bedienbaum aller Hauptseiten auf dem Pixel ausgelesen), fastlane-Store-Texte DE/EN, README-Installation. verify-reproducible: 466 gleich; apksigcopier compare (F-Droid-Prüfung) bestanden. Tab S9 Ultra: Update + Start ohne Absturz; Fix vorher auf dem Pixel geprüft. Download geprüft.

## Release 0.3.7 (2026-11-03) – Sicherheits-Review (Falschtreffer URL/DNS/STIX/CSV, gepinnte kuratierte Listen), Positivliste + Xiaomi (20.841), robuster Fehlerbericht-Import und DNS-Wächter, fette Begriffe in Anleitungen, einfache Sprache, Lizenztexte, „1 Fund“. verify-reproducible: 466 Dateien gleich. Pixel 11: Update über 0.3.6, „Tief“ blieb, Tief-Scan 42 s, 0 Funde · 5 Hinweise · 2 Lücken (wie vorher), „Wer darf was“ < 3 s, 0 Abstürze. Download geprüft. Tab S9 Ultra (One UI 8): Update über 0.3.6, „Tief“ blieb, Tief-Scan 79 s, 58.105 geprüft, 0 Funde · 5 Hinweise · 2 Lücken (vorher 8 Hinweise · 4 Lücken vor den Samsung-Korrekturen), 0 Abstürze. Belkis: „es funktioniert“.

## Release 0.3.6 (2026-11-03) – „Wer darf was“ ~2 s statt ~12 s mit Fortschritt und „Genauer ansehen“, ruhigere Kopplungs-Benachrichtigung, Samsung-Korrekturen (Updater, Einstellungsnamen, Akku), Kopfzeile in einer Reihe, Quellen in „Über“ zugeklappt. verify-reproducible: 464 Dateien gleich. Pixel 11: Test-Build als Update über 0.3.5, Kopplung blieb, tiefe Prüfung 42 s ohne Absturz; 0.3.6 installiert und startet. Offen: Flacker-Test der Benachrichtigung nach Neukopplung (Unit-Tests grün), veröffentlicht auf Belkis' Go: github.com/BEKO2210/spyhound/releases/tag/v0.3.6 (Download geprüft).

## Rückmeldung zur Bildschirmaufnahme 0.3.5 (2026-11-02)
- [x] „Wer darf was“ zeigte ~12 s nur „Apps werden gelesen …“. Ursache: hashte jede APK (GB). Behoben in a1751f2: ohne
      APK-Hashes, Fortschritt „n von m“. Beleg: ~2 s auf dem Pixel 11 (Belkis, Test-Build 4753783, 2026-11-03).
      Kein Zwischenspeicher: ~2 s reichen (Belkis, 2026-11-03); dafür bleibt die Liste nie veraltet.
- [x] „Wer darf was“: auffällige Kombinationen oben unter „Genauer ansehen“ (Regeltabelle `LookRule`, Amber, Text nennt
      harmlose Träger wie Uhr-/Auto-Apps), normale Rechte darunter ohne Warnfarbe; alles an einer Textkante.
      Beleg: 44a0aad, 5418521, PermissionAuditTest, audit_*.png.
- [x] „Über Spyhound“: Quellen zugeklappt („44 Quellen“), gleiche Karte und Zeile wie „Rechtliches“. Beleg: info_*.png,
      info_expanded_*.png.
- [x] Lizenzhinweise in der App: „Über Spyhound“ → „Lizenzen“ (zugeklappt, „4 Lizenztexte“) zeigt LICENSE, NOTICE
      (Quellen, libadb-android, Shizuku, Conscrypt) und die OFL-Texte von Inter und Space Grotesk wortgetreu.
      LicenceAssetsTest hält die Kopien in assets/licenses gleich mit LICENSE/NOTICE im Repo. Beleg: info_licences_*.png.
- [x] Grenze „findet nur bekannte Spuren“ steht im Onboarding, im Ergebnis („Keine Spuren“, nie „sauber“) und als Lücke.

## Sicherheits-Review 2026-11-03 (ioc/, bugreport/, dns/; 14 Befunde, jeder vor dem Fix selbst am Code geprüft)
- [x] Falschtreffer: URL-Pfad wurde kleingeschrieben (/AbC traf /abc) und ein DNS-Label „evil.example“ (ein Label mit
      Punkt) traf evil.example. Jetzt nur Schema+Host klein, Labels nur [A-Za-z0-9-], Name ≤ 255 Byte. Beleg: CoreTest,
      DnsPacketTest (beide vor dem Fix rot), Merge 2026-11-03.
- [x] Fehlerbericht-ZIP: abgelehnter Eintrag umging das Byte-Budget, viele Log-/dumpsys-Abschnitte ohne Gesamtgrenze
      (jetzt 96 MiB), Zeilen > 1 MiB still gekürzt (jetzt Lücke). Beleg: 4 neue BugreportTest-Fälle.
- [x] Englische Analyse-Texte: 3 blieben teils deutsch (Fremdinstallation/„Darf:“, „Diese Apps dürfen …“, WLAN-
      Debugging). TextsEnCoverageTest treibt die echten Analyzer (169 Texte) und schlägt bei Deutsch fehl.
- [x] STIX: `AND`-Ausdrücke werden zu Einzel-Indikatoren, widerrufene Indikatoren zählen (Parsers.kt:56). Abnahme:
      Test mit `domain AND hash` → kein Domain-Treffer allein; `revoked: true` → ignoriert.
- [x] MISP-CSV: mehrzeilige Kommentare in Anführungszeichen werden zeilenweise als Indikator gelesen (Parsers.kt:185).
- [x] Kuratierte Toolkit-Listen werden ohne SHA-256 und ohne KnownGood-Ablehnung geladen (IocStore.kt:64).
- [x] Katalog: `commit` muss 40-stelliger Hex-Wert sein (sonst wäre ein Branch-Name möglich).
- [x] Parser-Speicher: Felder/Zeilen vor dem Anlegen begrenzen (CSV mit Millionen Kommas).
- [x] Fehlerbericht-Import ohne Zeitlimit (hängende Content-Provider-Pipe).
- [x] DNS-Wächter: unbegrenzte Arbeitswarteschlange (DnsGuardService.kt:104); DnsHitStore-Schreibkonflikt bei
      gleichzeitigen Treffern (DnsHitStore.kt:31).
      Beleg zu den sieben Punkten oben: IocHardeningTest (9 Fälle, vorher rot; 8.296 mitgelieferte Indikatoren je Quelle
      unverändert gepinnt), Robustness2Test (Warteschlange 256, 60 gleichzeitige Treffer, Stillstand > 60 s statt
      Gesamtlimit, damit große Berichte nicht als „unlesbar“ enden). Quellenzahl bleibt 44 (kuratierte Listen gehören
      zum Toolkit). Gerätetest offen.
- [x] DNS-Wächter leitet nicht blockierte Anfragen an das Netz weiter (notfalls Quad9/Cloudflare): gewollt und in
      LEGAL.md 2.4 DE/EN genau so beschrieben (Code DnsGuardService.FALLBACK_DNS stimmt überein); SPEC nennt die Ausnahme.

## Galaxy-Test (2026-11-02, Tab S9 Ultra, One UI 8 / Android 16, X910XXS6EZI2)
- [x] Alle 8 Knöpfe der Anleitungen lösen auf die richtige One-UI-Seite auf (`scripts/check-settings-intents.sh`, 812537e).
- [x] Eingebaute Kopplung ohne PC: Code in die Benachrichtigung, „Spyhound – Derzeit verbunden“; tiefe Prüfung „Tief“
      in 64 s, 58.161 geprüft, 0 Funde · 8 Hinweise · 4 Lücken, kein Absturz.
- [x] Fund: Deutsche Namen stimmten weder auf Samsung noch auf Pixel: „Debugging über WLAN“ und „Gerät über einen
      Kopplungscode koppeln“ (aus SettingsGoogle- und SecSettings-Ressourcen belegt). Behoben 0b1a176.
- [x] Fund: Samsung-Uhr und Galaxy-Buds-Plugins als „nicht aus App-Store“ gemeldet – Installer `updatecenter` und
      `budsunitemgr` (System-Apps) fehlten. Behoben dc7fc24, Test `samsungSystemUpdatersAreNotSideloading`.
- [x] Fund: Fertig-Seite nach eingebauter Kopplung sprach von Shizuku. Behoben dc7fc24.
- [x] Fund: Samsung nennt die Akku-Stufe „Nicht eingeschränkt“, nicht „uneingeschränkt“. Behoben.
- [x] Auto Blocker, „Sicherheit und Datenschutz“, „Eingeschränkte Einstellungen zulassen“: Bezeichnungen stimmen (SecSettings de).
- [x] Assistent wartet 5 Min. auf den Kopplungscode. Beleg: Belkis hat die Einrichtung rund zehnmal durchlaufen, ohne
      Timeout (2026-11-03). Nur bei echten Rückmeldungen wieder öffnen.
- [x] Kopplungs-Benachrichtigung wurde alle 1,5 s neu gepostet (lautlos). Abnahme: nur bei Zustandswechsel neu posten.
      Code: f07529f, Test ceec635. Pixel 11 mit 0.3.6, 2026-11-03 (Mitschnitt `notification_enqueue`): 5 Posts in
      ~2,5 min statt ~100 – 2 min Warten ohne Post, 18 s Code-Eingabe ohne Post, je ein Post nur beim Öffnen des
      Kopplungsdialogs und beim Koppeln. Danach „Tief“ über die eingebaute Kopplung.
- [x] Tablet-Kopf einzeilig: Logo, DE/EN und Info in einer Zeile, sobald die Spalte ≥ 320 dp breit ist. Beleg:
      start_de_tablet.png, verifyRoborazziDebug grün.
- [ ] SMS-Rechte: Tab ohne Telefonie – SMS-Pfad braucht ein Galaxy-Handy (S24 Ultra, nur mit Freigabe der Besitzerin).

## Tagesrunde 2026-11-02 (17:40)
- [x] Positivliste um echte Systemdateien erweitert: 1450 SHA-256 aller APK/JAR/ODEX/VDEX/.so eines Pixel 11 Pro XL
      (Android 17, CD1A.261005.003), Asset `iocs/knowngood-pixel.sha256` (heute `knowngood-system.sha256`) (166 KB). Eine Quelle, die eine davon listet,
      fliegt ganz raus. Beleg: 0 Überschneidung mit den 161 Malware-Hashes; 243 Tests grün; Release auf Pixel 11:
      Start ohne Absturz, 44/44 Quellen gültig, Tief-Scan 26 s, 0 Funde, 0 Zeilen im Crash-Log.
- [x] Scan-Schritt-Text (behoben: erst aus, dann ein, je 80 ms; Wechsel höchstens alle 400 ms. Beleg Pixel 11: 40
      Serienaufnahmen ohne Überlagerung, verifyRoborazzi grün, 0 Abstürze): Beim Wechsel überlagern sich alter und neuer Untertitel sichtbar („Checking file fingerprints…“
      über „File list…“, Screenshot Pixel 11, 17:38). Abnahme: Überblendung ohne lesbare Überlagerung (alter Text erst
      aus, dann neuer ein, ≤ 200 ms), Screenshot-Test unverändert.
- [x] Positivliste um Pixel 9 (Android 17, CP3A.261005.005) ergänzt: +1435 → 2885 Hashes. Beleg: 0 Überschneidung mit
      allen 44 Quellen (3675 Hashes mitgeliefert + 7 aus 14 Download-Quellen, am gepinnten Commit geladen), Tests grün.
- [x] Positivliste um Samsung ergänzt: Galaxy S24 Ultra (One UI, Android 16, +3615) und Galaxy Tab S9 Ultra (+4330) →
      10830 Hashes, Asset umbenannt in `knowngood-system.sha256` (1,2 MB, im APK 0,5 MB). Beleg: 0 Überschneidung mit allen
      44 Quellen, Tests grün, Release-Start Pixel 9 ohne Absturz; Pixel 11: 44/44 Quellen, Tief-Scan 0 Funde · 5 Hinweise · 2 Lücken (wie vorher), 0 Abstürze. Geräte nur lesend per adb, danach getrennt.
- [x] Positivliste um Xiaomi ergänzt, ohne Gerät: offizielle Voll-OTAs (EEA, HyperOS 3/Android 16) von Redmi Note 14
      Pro+, Xiaomi 15, POCO F7, Xiaomi 14 über `scripts/knowngood-from-ota.py` (lädt per HTTP-Range nur die Partitionen,
      prüft jede Operation und jedes Abbild gegen die Hashes im Payload-Manifest) → +10.011, gesamt 20.841. Beleg: 0
      Überschneidung mit allen 44 Quellen (Test + 7 Hashes der Gerät-Quellen), Tests grün.
- [ ] Positivliste OnePlus/Motorola: keine stabile Hersteller-Quelle (OnePlus-Links signiert und ablaufend, Motorola
      nur per Login-Werkzeug/inoffizielle Spiegel). Abnahme: Hersteller-URL belegt oder echtes Gerät per adb.

## Release 0.3.2 (2026-11-02) – Virenschutz Schritt 2: 161 Malware-Hashes (ESET 14 Kampagnen + Meta), Positivliste, 0 Falschtreffer auf 703 APKs (Pixel 9), Datei-Fund offline belegt (Emulator, Flugmodus). Offen: abuse.ch/YARAify anfragen, Positivliste um echte Systembibliotheken erweitern.

## Release 0.3.1 (2026-11-02) – offiziell nach Abnahme durch Belkis auf dem Pixel 11 Pro XL („funktioniert“): Virenschutz Schritt 1, DNS-Tracker/Phishing, Quellenzähler-Fix.

## Offen (Tagesrunde 2026-11-02)
- [x] Screenshot-Test der Info-Seite hängt von der Versionsnummer ab (behoben: Test zeigt fest 0.0.0, Beleg versionName 9.9.9 → verify grün) (jede Version = 4 neue Bilder). Abnahme: Version im
      Test fest „0.0.0-test“, Bilder ändern sich beim Hochzählen nicht.
- [x] Virenschutz-Gerätetest A3/A5/A6: APK in Downloads erkannt, Scan im Flugmodus, 25 s (Emulator) – Belege in docs/ANTIVIRUS.md. Positivliste: läuft (Copilot, weitere Quellen).

## Offen nach der Nacht (2026-11-02, 02:45)
- [x] **Gerätetest Pixel 9/11** (Pixel 9: Release-Start ohne Absturz; Pixel 11: Belkis „Läuft“, 2026-11-02) für alles aus den Nachtrunden 1–5 (Assistent ohne PC, Querformat, Übergänge, Handy
      absichern, Zeitraum, Wer darf was, Hintergrundprüfung). Danach Release 0.2.0 (APK + Notizen liegen bereit in
      ~/StudioProjects/spyhound-release/v0.2.0/).
- [x] Tablet-Start: linke Spalte zeigt Radar und Panel klein oben, darunter leer. Abnahme: Radar skaliert mit der
      Spaltenhöhe, Inhalt vertikal zentriert, keine leere Hälfte (Screenshot start_de_tablet).
- [x] Tablet-Scan: viel Leerfläche (handoff-polish.md). Abnahme wie oben.
- [x] Assistent-Titel kleiner als andere Bildschirmtitel; Gedankenstriche uneinheitlich (– vs —). Beleg: Tagesrunde 1.
- [x] Test `ReviewFixesTest.timeoutEndsReadEvenIfAChildKeepsThePipeOpen` einmal zeitabhängig rot. Abnahme: 20 Läufe
      grün oder Test deterministisch gemacht.

## Nachtrunde 4 (2026-11-02, ab 02:00) – Beleg 295ff6d: 173 Tests, verifyRoborazzi + Release grün, Gerätetest offen
- [x] Rechte-Prüfer „Wer darf was“: Apps je Recht-Gruppe, lokaler Verlauf „seit letzter Prüfung neu“. Abnahme: reine
      Auswertung + Tests, Bildschirm DE/EN, Screenshot-Test.
- [x] Prüfung im Hintergrund (WorkManager, wöchentlich, nur Basis, Standard aus), Benachrichtigung nur bei neuem Fund.
      Abnahme: Worker-Test, Schalter DE/EN, keine Netzwerkzugriffe.
- [x] Release 0.2.0 vorbereiten → veröffentlicht als 0.2.2 (0.2.0 Startabsturz, 0.2.1 Fix, 0.2.2 SMS-Hilfe) – veröffentlichen erst nach Gerätetest auf Pixel 9/11.

## Nachtrunde 3 (2026-11-02, ab 01:50) – Beleg 491530d: 156 Tests, verifyRoborazzi + Release grün, Gerätetest offen
- [x] Barrierefreiheit-Durchgang (s. u.). Abnahme: TalkBack-Labels aller Bedienelemente, Tippflächen ≥ 48 dp, Kontrast AA
      (Liste mit Messwerten), Screenshots unverändert oder bewusst neu aufgenommen.
- [x] Geräte-Härtung „Handy absichern“ (Gerätetest offen): Checkliste mit Direkt-Knöpfen (Bildschirmsperre, USB-/WLAN-Debugging aus wenn
      nicht genutzt, Apps mit Erlaubnis „unbekannte Apps installieren“, Sicherheitspatch-Alter, Entwickleroptionen).
      Abnahme: reine Bewertungsfunktion mit Tests, Karte auf dem Start, DE/EN, Screenshot-Test.
- [x] Zeitreichweite (Stufe 3): wie weit reichen SMS/Logs/Dateien zurück; im Ergebnis ehrlich anzeigen. Abnahme: reine
      Funktion + Tests, Zeile „Geprüfter Zeitraum“ im Ergebnis und im geteilten Bericht.

## Nachtrunde 2 (2026-11-02, ab 01:35) – Beleg a8bcc48: 139 Tests, verifyRoborazzi grün, Release-Build grün
- [x] Übergänge Start → Scan → Ergebnis (gemeinsames Radar, Überblendung + 16 dp). Abnahme: kein Sprung, reduzierte
      Bewegung = sofortiger Wechsel, Tests grün.
- [x] JVM-Screenshot-Tests (Roborazzi + Robolectric) für Start, Scan, Ergebnis, Assistent – DE/EN, Telefon/Tablet.
      Abnahme: PNGs im Repo, `./gradlew verifyRoborazziDebug` grün. Grund: UI ohne Gerät nachts prüfbar.
- [x] Barrierefreiheit-Durchgang (erledigt in Nachtrunde 3, 491530d) (DESIGN §1.6): TalkBack-Labels aller Knöpfe/Chips/Karten, Tippflächen ≥ 48 dp,
      Kontrast AA. Abnahme: Liste der Funde + Fixes, Unit-/Screenshot-Test wo möglich.

## Offen aus Gerätetests (2026-11-01/02)
Beleg Nachtrunde 1: 1186e7d, 114 Tests grün, Release-Build mit Prüfsummen grün. **Gerätetest auf dem Pixel 9 offen** (Gerät nachts gesperrt) – morgens nachholen.
- [x] Einführung: Seitenpunkte ungleich verteilt (Lücke nach der breiten Pille kleiner). Abnahme: gleiche Abstände
      Mitte-zu-Mitte, Pixelmessung.
- [x] Start-Radar zeigt >100 graue Punkte vom letzten Scan → unruhig. Abnahme: nur Funde/Hinweise sichtbar, Rest als
      zarter Schimmer (≤ 15 % Deckkraft).
- [x] Systemprotokolle (logcat) brauchen lange ohne sichtbaren Fortschritt. Abnahme: Zähler/Fortschritt im Schritt,
      Obergrenze 45 s, danach ehrliche Lücke statt Hängen.
- [x] Assistent zeigt unter Android 17 „Entwickleroptionen“ evtl. fälschlich als offen (Flag vor Apps verborgen).
      Abnahme: WLAN-Debugging aktiv ⇒ Schritt abgehakt (Test).
- [x] DNS-Wächter: JVM-Tests für Upstream-Auswahl (eigene Adresse ausgeschlossen, Link-Local zuletzt). Abnahme: Tests grün.
- [x] Release-Build-Abhängigkeit libadb von JitPack: Prüfsumme pinnen (Gradle dependency verification). Abnahme:
      `gradle/verification-metadata.xml` mit SHA-256 für libadb/conscrypt, Build grün.

## Erledigt 2026-11-02 (Release-Runde)
- [x] Eingebauter Prüf-Dienst ohne PC und ohne Shizuku. Beleg: 8cc3f73; Pixel 9 (Android 17): Kopplung per
      Benachrichtigung, Tiefen-Scan 73 s (Debug) / 58 s (Release, R8), 0 Abstürze; Pixel 11 Pro XL: Kopplung und Scan durch
      Belkis abgenommen; nach App-Update sofort wieder „Tief“ ohne neue Kopplung.
- [x] UI/UX-Durchgang: Statuspanel, Karten, Scan- und Ergebnisbildschirm, Einführung. Beleg: 1532fe2, f7a1d2c; Abnahme
      Belkis auf Pixel 11 Pro XL („Läuft alles“).
- [x] DNS-Wächter legte DNS lahm und ließ sich nicht abschalten – behoben, gemessen auf Pixel 9. Beleg: f71bb84.
- [x] Release nur ARM (15 MB statt 20 MB). 16-KB-Seiten: alle `.so` mit `LOAD 0x4000`; RELRO-Warnung nur bei Debug-Builds.

## Stufe 1 – Fundament
- [x] Indikator-Engine: STIX 2, MISP-CSV, Domainlisten, Toolkit-TSV; Host-Suffix-Matching; Shared-Services ausgenommen.
      Beleg: 8ac9fff, CoreTest 9/9, 7.547 mitgelieferte Indikatoren.
- [x] Analysen: Apps (ID, APK-SHA-256, Zertifikat, Sideload+Rechte), Gerät (Props, Patch, Bootloader, Root, Debugging),
      SMS-Links, Shell (Prozesse, alle Pakete, logcat/dumpsys, Dateien, Hashes). Beleg: 8ac9fff.
- [x] Zugriffsstufen APP / SHELL (Shizuku) / ROOT mit Lücken-Meldung je fehlender Stufe. Beleg: 8ac9fff.
- [x] Oberfläche (Start, Scan, Ergebnis) – eigenständige, hochwertige Optik. Abnahme: Screenshots aller Zustände, kein
      Material-Standardlook, Belkis-Abnahme.
- [x] App-Icon + Spürhund-Maskottchen (Vektor). Abnahme: adaptive Icon, hell/dunkel.
      Beleg: `hound_mark`, Adaptive Icon (Grund, Vordergrund, Monochrom), Spot-Bilder, `docs/brand`, `:app:assembleDebug`.
- [x] Elfenbein vereinheitlichen (2026-11-02: Code und Vektoren nutzen nur `#F2EBE0`, BRAND.md angeglichen): die Oberfläche nutzt `#F2EBE0`, die Marke `#F3EEE3`.
      Abnahme: eine Elfenbeinfarbe in Theme und Vektoren.
- [x] Indikator-Update auf dem Gerät. Beleg: Pixel 11 Pro XL (Android 17), 29/29 Quellen, 12.566 Indikatoren, 2026-11-01.
- [x] Erster echter Scan (Basis). Beleg: Pixel 11 Pro XL, 16 s, 15.208 Elemente, 0 Funde, 5 plausible Hinweise, 2 Lücken.
- [x] Shizuku-Tiefenprüfung auf echtem Gerät. Beleg: Pixel 11 Pro XL, 43 s, 18.228 Elemente, 0 Funde nach Fix eines
      Falschtreffers (com.microsoft.familysafety aus `queriesPackages`).
- [x] Shizuku nach Neustart/Update der App automatisch neu verbinden, wenn Freigabe besteht. Abnahme: nach `adb install -r`
      steht die Stufe ohne Tippen auf Shizuku. Beleg: Pixel, e3bfe51.
- [x] Scan-Bildschirm ohne Springen. Beleg: Pixel, 6 Aufnahmen à 300 ms unterhalb der Detailzeile pixelgleich (f528096).
- [x] Logo v2 (runder Spürhund, Witterungsbögen), Belkis-Wahl „A“. Beleg: Pixel-Kopfzeile, Launcher im Emulator (b3a36af).

- [x] Einführung beim ersten Start + Info-Knopf „Über Spyhound“ (was/was nicht, Datenschutz, Quellen, Hilfe). Abnahme:
      Screenshots de/en, Belkis-Abnahme. (Wunsch Belkis 2026-11-01) Beleg: 29feeaa, docs/shots/intro-*, info-*.
- [x] Spot-Illustrationen (illu_*.xml) im Stil von Logo v2 (erledigt in 5c4173f, Render-Kontrolle 2026-11-02: alle fünf v2) – Einführung zeigte den kantigen v1-Hund.
- [x] Englische Oberfläche + Sprachwahl. Beleg: Cherry-Pick der i18n-Commits, 58 Tests, docs/shots/en-*.

- [x] UI/UX-Durchgang (erledigt: 1532fe2, f7a1d2c, Abnahme Belkis „Läuft alles“) (Cloud-Sitzung): übersichtlicher, animierter, selbsterklärend in DE+EN; u. a. weiche Ausblendung
      an der Scroll-Kante unter dem festen Kopfbereich (Abschnitte wirken dort „abgeschnitten“). Abnahme: Belkis testet
      auf dem Pixel.
      - Klar sichtbar, **was genutzt wird**: Prüftiefe (Basis/Shizuku/Root) und welche Quellen/Rechte aktiv waren (SMS,
        Dateien, Indikator-Quellen x/29, DNS-Wächter) – auf Start und im Ergebnis als übersichtliche Statusleiste mit
        Symbolen statt Fließtext. (Belkis 2026-11-01)
      - Phase A Start/Fundament: Tokens, Bewegung, Haptik und fünf Statuschips gebaut; 61 Unit-Tests und Debug-Build
        grün (2026-11-01). Offen: DE-/Chip-Screenshots und Pixelvergleich unter dem Radar. Auf pop-os fehlt `/dev/kvm`;
        beide x86_64-AVDs zeigen bei Software-Emulation wiederholt System-UI-ANR. Abnahme: DE/EN/Chip-Aufnahmen
        ohne Systemdialog, drei Aufnahmen im Abstand 300 ms unter dem Radar pixelgleich.
      - Scan-Bildschirm (§3/§4): Sweep-Nachleuchten, Punkt-Aufleuchten, monotone Prozentzahl, Häkchen-Pfad, Shimmer,
        Haptik, Abbrechen fest, zwei Spalten ab 600 dp. Abnahme: Pixel DE/EN, drei Aufnahmen im Abstand 300 ms
        pixelgleich (nichts wandert), Querformat mit Radar links.
- [x] Shell-Probe schlägt fehl → einmal automatisch trennen und neu verbinden (Shizuku-Dienst), erst dann Lücke melden.
      Fund: Pixel 2026-11-01, veralteter Dienst nach App-Update; App-Neustart behob es. Abnahme: Update der App bei
      laufendem Shizuku → Tiefenprüfung läuft ohne Neustart. Code fertig (281c49b, `probeWithReconnect` + Test),
      Abgenommen 2026-11-02 22:42 auf dem Pixel 11: `adb install -r` 0.3.5 bei laufendem Shizuku, App ohne Neustart
      → Tiefe Prüfung „Tief“, 0 Funde · 5 Hinweise · 2 Lücken (Virenschutz-Umfang, Root), keine Shell-Lücke, kein Absturz.

## Stufe 2 – Tiefe ohne Root
- [x] Fehlerbericht-Import, Analyse-Schicht: `bugreport/` liest bugreport-*.zip (Prozesse, Pakete inkl.
      Hidden/deinstalliert, dumpsys, logcat, getprop) und füttert die Shell-Analysen.
      Beleg: BugreportTest 7/7, `:app:testDebugUnitTest` 16/16.
- [x] Fehlerbericht in der Oberfläche (Teilen/Auswählen). Beleg: 69ca581. Offen: Abnahme mit echtem Bericht (Pixel).
- [x] DNS-Wächter gebaut (e91f5d7, 6 Tests). Offen: Abnahme auf Gerät mit Test-Domain.
      löst Warnung aus, kein Datenabfluss.
- [x] Geführter Assistent „Tiefere Prüfung einrichten“ (Checkliste hakt sich selbst ab, Direkt-Knöpfe). Beleg: 6764331, e62c904.
- [x] Assistent ohne Hilfe bis „bereit“. Beleg: Belkis rund zehn Durchläufe auf Pixel und Tab (2026-11-03); ein
      eigener Laientest entfällt auf seinen Entscheid. Echte Nutzer-Rückmeldungen ersetzen ihn.

## Upstream (Zero Breach Toolkit)
- [x] PR #31 „Android: package names in <queries> declarations are not install traces“: Fix ist upstream in 2.0.0
      und 2.0.1 ausgeliefert, mit Nennung im Changelog; der Betreuer hat ihn als eigenen signierten Commit übernommen
      und den PR geschlossen (gh, 2026-11-03). Signierte Commits sind damit für uns kein Blocker mehr.
- [x] Issue: Spyhound als Begleit-App vorgeschlagen: interplains/Zero-Breach-Toolkit#40 (2026-11-03), Antwort offen.

## Testmatrix (Emulatoren, strikt nacheinander – RAM 15 GB)
- [x] Pixel 11 Pro XL, Android 17, echt: Basis + Shizuku. Beleg: siehe Stufe 1.
- [x] API 29 (minSdk), 31, 34: Start, Scan Basis, Testspy rot, keine Abstürze. Neu belegt 2026-11-03 mit Assistent und
      eingebauter Kopplung (TESTMATRIX.md). API 37 im Emulator instabil, auf echten Pixeln belegt.
- [x] Shizuku im Emulator: Ursache war der Testablauf, nicht die Verbindung. Der Server lief, aber das Skript tippte nur
      „Scan“ und fragte nie die Shizuku-Erlaubnis an; außerdem blockierte Schritt 2 („Entwickleroptionen“), weil das
      Flag im Emulator aus ist. Behoben: Assistent zählt laufendes Shizuku als Schritt 2 erledigt (DeepCheckSetupTest),
      Matrix geht wie ein Nutzer über „Alternative: Shizuku“ → „Spyhound erlauben“ → Shizuku-Dialog. Ergebnis API 34:
      Tief, 1.360 geprüft, Testspy rot, keine Abstürze. Beleg: api34-shizuku-*.png.
- [x] Fund dabei: Schritt-Titel im Shizuku-Teil des Assistenten waren hart deutsch (auch in englischer App). Jetzt
      Ressourcen `deep_step_*` DE/EN.
- [x] Tablet-Profil (Pixel Tablet, API 36): Spalte zentriert ≤ 640 dp (868 px ≤ 1392 px), Testspy rot. Neu belegt 2026-11-03
      mit dem Stand nach 0.3.6. Beleg: api36-tablet-*.png.
- [x] Root: Emulator mit Magisk (rootAVD), Stufe ROOT, Testspy rot. Neu belegt 2026-11-03.
- [ ] Magisk-Freigabedialog: im Emulator nicht prüfbar. Versuch 2026-11-03: Magisk-App 31.1 nachinstalliert, „Zusätzliche
      Einrichtung“ + Neustart, `root_access=3` – Magisk lehnt **jede** su-Anfrage nach ~10 ms ohne Dialog ab, auch die
      aus der adb-Shell (`su: request rejected (2000)`), also kein Spyhound-Fehler. Spyhound fragt `su -c id` und wertet
      `uid=0`; mit gesetzter Magisk-Freigabe läuft „Root“ (oben). Abnahme: echtes Root-Gerät zeigt den Dialog,
      „Gewähren“ → Stufe Root. Braucht ein Gerät mit offenem Bootloader (Pixel 11 nicht, Entsperren löscht alles).
- [x] Testfund: Emulator mit installierter harmloser Test-APK (`testapp`, Paketname/Zertifikat in `debug-test.tsv`) →
      „Testspy“ erscheint rot; Release-Build zeigt ihn nie. Beleg: matrix-emulator-test.sh (check_finding, release-Stufe),
      TESTMATRIX 2026-11-03: API 29/31/34 und Root rot.
- Samsung One UI (Auto Blocker, eigene Menüs) lässt sich im Emulator nicht nachstellen – auf dem Tab S9 Ultra geprüft
  (2026-11-02, siehe Galaxy-Test); SMS-Pfad offen.

- [x] Eingebauter Prüf-Dienst statt separater Shizuku-App (erledigt: 8cc3f73, Pixel 9 + 11): Kopplung per WLAN-Debugging direkt in Spyhound (libadb-android,
      Apache-2.0/GPL-3.0 dual; Shizuku Apache-2.0, API MIT → NOTICE), eigener Dienst per app_process mit ADB-Rechten.
      Abnahme: Pixel ohne installierte Shizuku-App erreicht Stufe „Tief“; nach Neustart ein Tipp zum Neustarten.

## Stufe 3 – Qualität und Reichweite
- [x] „Zeitreichweite“ wie im Toolkit (491530d): wie weit reichen SMS/Logs zurück, überlappt das die Kampagnenzeit?
- [x] Signierte Release-APK + SHA256SUMS (v0.1.0, 2026-11-02).
- [x] Reproduzierbarkeit (2026-11-02): v0.3.4 aus frischem Klon (anderer Pfad) neu gebaut → 463 Dateien byte-gleich, auch
      unsigniert (ohne Schlüssel). Einzige Abweichung: eingebettete Git-Revision, weil die veröffentlichte APK vor dem
      Commit gebaut wurde. Prüfskript `scripts/verify-reproducible.sh`, README DE/EN. Abnahme ab 0.3.5: Skript meldet
      REPRODUCIBLE.
- [x] Neueste Indikatoren: entschieden, **keine** ungepinnten Downloads (bräche „nur fester Commit + SHA-256“; eine
      vergiftete oder kaputte Liste könnte Falschtreffer erzeugen). Stattdessen prüft `scripts/check-pins.py`, ob eine
      gepinnte Datei upstream neuer ist (Git-Blob-Vergleich, ohne Download); `--apply` zieht Pin, SHA-256 und
      mitgelieferte Kopie nach. Frische Indikatoren kommen so mit jedem Release. Stand 2026-11-03: 47 von 47 aktuell.

## Stufe 4 – Weitere Schutzfunktionen (Ideen, jeweils mit Abnahme vor Start präzisieren)
- [~] Antivirus offline – Schritt 1+2 erledigt (161 Hashes ESET+Meta, 0 Falschtreffer, Gerätetest A3/A5/A6, Positivliste 10830; Release 0.3.2/0.3.5). Offen: nur noch weitere lizenzklare Quellen (abuse.ch anfragen, YARAify prüfen). Ursprünglich: APKs und Downloads gegen öffentliche Malware-Hashlisten (z. B. MalwareBazaar-Exporte) und
      YARA-Regeln prüfen; Lizenz jeder Quelle prüfen. Abnahme: EICAR-ähnliche Test-APK wird erkannt, 0 Falschtreffer
      auf Pixel.
- [x] Rechte-Prüfer „Wer darf was“: 11 Rechte-Gruppen, Systemapps ausblendbar, Verlauf lokal, „neu seit letzter Prüfung“.
      Beleg: PermissionAuditTest, Screenshots audit_*; auf dem Pixel abgenommen (0.3.6, ~2 s).
- [x] Netzwerk-Wächter ausbauen – gebaut und geprüft (Emulator: Auflösen/NXDOMAIN/Aus; Release 0.3.1/0.3.4 von Belkis abgenommen). War: DNS an, Phishing-Testdomain → Warnung; Blockieren → NXDOMAIN; Aus → normales DNS (Lehre vom 2026-11-01!). Erst danach Release.
- [x] Geräte-Härtung: Checkliste mit Direkt-Knöpfen (491530d) (Bildschirmsperre, Play Protect, unbekannte Quellen, Updates).
- [x] Zeitgesteuerte Prüfung im Hintergrund (WorkManager) mit Benachrichtigung bei neuem Fund (295ff6d).

- [x] Finanzierung ohne Bezahlschranke – entschieden von Belkis 2026-11-01: Spenden über GitHub Sponsors (FUNDING.yml,
      README, Info-Bildschirm). Später optional „Pro“. Ursprünglicher Vorschlag: Prüfung immer kostenlos; Spenden
      (GitHub Sponsors/Ko-fi); optional „Pro“ mit Komfortfunktionen (Hintergrundprüfung, Verlauf, PDF) per Offline-Lizenz-
      schlüssel, kein Server. Kein Bezahlen pro Scan (bricht „offline“, schreckt gefährdete Menschen ab, bei Apache-2.0
      leicht zu umgehen).

- [x] Rechtstexte-Prüfung 2026-11-02 (Compliance-Check, Fakten an Primärquellen geprüft): 10 Funde behoben in LEGAL.md
      DE/EN – Aufsichtsbehörde BW umgezogen (Heilbronner Str. 35, seit 22.12.2025), neue Funktionen fehlten (eingebauter
      Prüf-Dienst/WLAN-Debugging, Hintergrundprüfung, Wer-darf-was-Verlauf, Domainlisten, Sperren = lokale Antwort),
      Berechtigungen ACCESS_NETWORK_STATE/POST_NOTIFICATIONS/VIBRATE ergänzt, § 25 Abs. 2 Nr. 2 TDDDG, Art. 13 Abs. 2 e/f
      (keine Pflicht, keine Art.-22-Entscheidung), DPF-Stand (EuG 03.09.2025, Rechtsmittel C-703/25 P anhängig, GitHub
      B.V.), Spenden ohne Funktionsfreischaltung, §§ 202a ff. StGB-Hinweis, neutrale Formulierung „Besitzer“. Links öffnen
      nur auf Tipp (Code geprüft). Restrisiko: keine anwaltliche Prüfung – optional, wenn die App gewerblich wird.
- [ ] DPF: Entscheidung des EuGH zu C-703/25 P beobachten; fällt das DPF, Abschnitt 2.3 auf Art. 49 Abs. 1 lit. a/b DSGVO
      bzw. GitHub B.V. (EU) umstellen. Abnahme: LEGAL.md binnen einer Woche nach dem Urteil angepasst.
- [x] abuse.ch (MalwareBazaar): Zustimmung erteilt am 2026-11-05 (Ticket ST7319719, abuse.ch-Team), mit Bedingungen –
      Wortlaut und Umsetzung in `docs/ANTIVIRUS.md` Abschnitt 6.
- [ ] **MalwareBazaar-Android-Hashes einbauen** (Bedingungen aus ANTIVIRUS.md § 6 sind Pflicht):
      1. Belkis legt das Konto auf auth.abuse.ch an und legt den Auth-Key im Vault ab (`ABUSECH_AUTH_KEY`); nie im Repo.
      2. Skript `scripts/fetch-malwarebazaar.py`: offizieller Export/API mit Auth-Key, nur Dateityp APK, je Eintrag nur
         SHA-256, Familie/Tag, Link; höchstens 1×/Woche (Zeitstempel-Sperre im Skript); Positivliste muss leer schneiden.
      3. Liste liegt im Spyhound-Repo außerhalb von `app/` (nicht in der APK → keine NonFreeAssets für F-Droid), wird nur
         auf dem Gerät über „Quellen aktualisieren“ geladen, gepinnt per Commit + SHA-256 wie die anderen Quellen.
      4. Hinweis (Wortlaut abuse.ch) in App (Info → Quellen/Lizenzen), README DE/EN und NOTICE; nicht als CC0
         bezeichnet, „subject to the abuse.ch Terms of Use, included with permission“; Fork-Bedingung im NOTICE.
      5. Löschweg: Eintrag auf Zuruf von abuse.ch per Sperrliste im Skript entfernen, nächstes Release.
      Vorbereitung (2026-11-05, ohne echten Abruf): APK-Filter mit Wochensperre, Positiv-/Sperrliste,
      TSV-Parser und deaktivierter Katalogeintrag; 44 aktive Quellen unverändert. Hinweise in NOTICE,
      App-Lizenzansicht und README DE/EN. Ablauf: `data/malwarebazaar/README.md`.
      Beleg: 46cd1b6, e800102; 8 Offline-Skripttests grün. Gezielte JVM-Tests durch schreibgeschützten Cache blockiert.
      API-Dateitypabfrage liefert höchstens 1000 aktuelle Einträge, nach Filterung ggf. weniger.
      Abnahme: Liste ≥ 1000 APK-Hashes, 0 Falschtreffer auf Pixel 11/9 + S21 Ultra, Fund einer Test-Datei offline belegt,
      Hinweis in App/README/NOTICE sichtbar, F-Droid-Pipeline weiter grün.
- [x] Ursprünglicher Prüfauftrag, abgearbeitet am 2026-11-02 (Liste aus 33939df: § 18 MStV, DPF-Status GitHub,
      Rolle als Verantwortlicher, § 25 TDDDG, Haftung/Apache-2.0, Aufsichtsbehörde-Adresse, § 202a StGB-Hinweis, Art. 13
      Pflichtangaben) – plus: externe Links (Hilfe, GitHub Sponsors) öffnen nur auf Tipp den Browser.

## Genom (was wir gelernt haben – nie löschen, nur verfeinern)
- CI-Ergebnis erst lesen, dann taggen: nie in einer Befehlskette. Ein roter Lauf hinter einem `;` setzte am
  2026-12-03 den Tag lokal, bevor das Ergebnis gelesen war (nichts gepusht, aber knapp).
- Vor `uiautomator dump` auf einem Gerät prüfen, ob dort schon ein fremder Test läuft: Zwei UiAutomation-Verbindungen
  schließen sich aus, der zweite Aufruf stürzt ab und kann den fremden Test stören. (2026-12-03, Tab S9, Ordo-Test)
- Ein Recht, von dem ein Ablauf abhängt, kann dauerhaft abgelehnt sein: Android antwortet dann sofort und ohne Dialog.
  Jeder solche Ablauf braucht eine sichtbare Meldung und den Weg in die Einstellungen, sonst wartet er stumm.
  (2026-11-29, A15: Kopplungscode-Benachrichtigung)
- Bildtests auf einem hohen Handy beweisen nichts für kurze: Feste Höhen passen dort, auf einem A15 quetscht die
  Spalte still. Layout braucht einen Maß-Test je Gerätegröße (Zeilenhöhe, nichts unter dem Knopf). (2026-11-29, A15)
- Ein Gerätebeleg für Fehlerfälle braucht kein präpariertes Gerät: ein Beleg-Build mit falschem Pin, altem Datum und
  älterem Versionsnamen, Netz nur für die App sperren (`cmd connectivity set-package-networking-enabled`). (2026-11-29)
- Neue Angaben für alte Berichte aus dem vorhandenen Text lesen statt ein Feld anzubauen, wenn Speicher, Übersetzung
  und Hintergrundlauf den Bericht aus Texten neu aufbauen. Der Test nimmt die Texte dann aus dem echten Analyzer.
- Zahlen und Gründe als Daten weiterreichen, nie als fertigen Satz: Die Rückmeldung „16 neu geladen“ zählte falsch und
  war nicht übersetzbar, weil der Speicher einen deutschen Satz baute und die Oberfläche darin nach „fehlgeschlagen“ suchte.
- Ein Text darf nur behaupten, was die App an dieser Stelle weiß („Verbindung getrennt“, nicht „Debugging ist aus“).
- Roter CI-Lauf: zuerst den hochgeladenen Bericht lesen, nicht das Log. Das Log zeigte nur „IOException“, der Bericht
  die Ursache (HTTP 429 von Maven Central). Erst mit der echten Meldung ändern, nie auf Verdacht neu starten.
- Eine Zuordnungstabelle von Hand (Schlüssel → Ressource) braucht einen Test, der jeden erzeugbaren Schlüssel durch genau diese Tabelle schickt. Bis 0.3.16 stürzte das Ergebnis ab, sobald die Lücke „WLAN-Debugging aus“ erschien; der Test prüfte nur, dass die Texte in den XML-Dateien stehen. Gefunden erst auf einem zweiten Gerät (S21), nie auf dem Haupt-Testgerät: Gerätebreite findet, was Tests und ein einzelnes Gerät nicht zeigen (2026-11-21).
- Die MalwareBazaar-Liste allein zu pushen macht CI rot (Lauf 44917577706: Pin- und Zähltests, Umfangsbilder), weil der Pin erst im Folge-Commit steht und dafür der Daten-Commit schon online sein muss. Das ist die Reihenfolge aus `data/malwarebazaar/README.md`; den roten Zwischenlauf erwarten, den Lauf des Pin-Commits prüfen (2026-11-21).
- Während ein Build läuft, keine Dateien ändern, die Tests lesen: Der MalwareBazaar-Abruf mitten im Lauf ließ 4 Bildtests rot werden (2026-11-21).
- Zeitlogik braucht Zeitstempel im Eingabeformat: Die Tiefenprüfung las logcat mit `-v brief`, darum blieben Logalter (`oldestLog`) und jede Zeitlücke seit dem ersten Commit stumm, obwohl die Tests (mit `threadtime`-Fehlerberichten) grün waren. Ein Fehlerbericht ist ein alter Schnappschuss: Spannen gegen seinen jüngsten Eintrag messen, nie gegen jetzt.
- Ein Unit-Test belegt nur den Pfad, den er abdeckt: 0.3.13 machte Shell-Befehle abbrechbar, doch die App-Schleife und das Fortschritts-Callback holten den Prüfbildschirm zurück – erst das S21 zeigte es (Basis-Prüfung lief nach „Abbrechen“ von 4 % auf 16 % weiter). Abbruch-Fixes immer auf einem Gerät mit Bildern im Halbsekundentakt belegen (2026-11-05).
- `pkill`/`pgrep -f <muster>` trifft auch die eigene Shell, deren Kommandozeile das Muster enthält – zweimal passiert. Prozesse nur per gespeicherter PID beenden.
- Installationsdaten lügen: Samsung stempelt vorinstallierte Apps mit 31.12.2008, Pixel installiert bei der Einrichtung vor dem Stellen der Uhr (01.01.2020) – auch Store-Apps behalten das. Zeitangaben nie ungeprüft als „reicht bis“ zeigen, gegen ein plausibles Mindestdatum (Auslieferungs-Android) prüfen (2026-11-05, S21 Ultra).
- Systemschalter sind für Apps nur Hinweise: Android 17 meldet Entwickleroptionen und WLAN-Debugging als aus, während beides an ist. Was sich direkt beobachten lässt (die eigenen mDNS-Dienste), schlägt jede Einstellung (2026-11-13).
- Aufnahmeregeln vor dem Antrag ganz lesen: F-Droid verlangt, dass eine App über 3 Monate gepflegt wird. Der Antrag nach 2 Tagen Repo-Alter kostete Arbeit an 7 Metadaten-Updates (2026-11-06 geschlossen).
- Fragen kostet nichts: eine höfliche, konkrete Anfrage (Zweck, Umfang, Bedingungen) brachte abuse.ch-Daten, die nach den Nutzungsbedingungen tabu waren (2026-11-05).
- Das Matrix-Skript baute die Debug-APK nicht selbst; ein Lauf hätte fast einen alten Stand getestet (2026-11-03). Jetzt baut `main` vor jedem Lauf. Ein Testbeleg gilt nur für den Stand, der wirklich installiert war.
- Bibliotheken ohne targetSdk im Manifest bringen über den Manifest-Merger alte Rechte mit (libadb → READ_PHONE_STATE, Speicher). Nach jeder neuen Abhängigkeit `aapt2 dump permissions` der Release-APK lesen.
- F-Droid-Probe vor jedem Antrag lokal: frischer Klon des Tags, leerer Gradle-Home (`-g`), ohne gradle-wrapper.jar und ohne Schlüssel bauen, dann `apksigcopier compare`. Ein warmer Cache verdeckt fehlende Einträge in verification-metadata.xml (0.3.9).
- AGP legt standardmäßig einen verschlüsselten „Dependency metadata“-Block in die Signatur; F-Droids Scanner lehnt ihn ab → `dependenciesInfo { includeInApk = false }` (0.3.10).
- uiautomator meldet Elemente unter fest stehenden Leisten mit abgeschnittenen Grenzen: eine „zu kleine“ Fläche erst prüfen, ob sie am Rand klebt. Und Knöpfe nie nur über ihren Text suchen („Öffnen“ gibt es mehrfach; einmal öffnete das die Entwickleroptionen).
- Ein Meilenstein (z. B. 1.0) beendet die Roadmap nie; er ist ein Abnahmepunkt, danach wächst sie weiter (Belkis, 2026-11-03).
- Xiaomis bigota-CDN lieferte hier 35 KB/s, derselbe Pfad im Xiaomi-Bucket `bkt-sgp-miui-ota-update-alisgp` 14 MB/s. Vor großen Downloads Tempo beider Hosts messen.
- Für Gerätetests der eingebauten Kopplung erst prüfen, welcher Weg aktiv ist: Läuft Shizuku, nimmt Spyhound Shizuku und der Kopplungsweg wird gar nicht berührt. Benachrichtigungen zählt `logcat -b events | grep notification_enqueue`.
- „Verbindung kommt nicht zustande“ erst glauben, wenn der Server-Prozess geprüft ist: Shizuku lief im Emulator die ganze Zeit, nur der Test bediente die App nicht wie ein Mensch. Testabläufe gehen den Weg des Nutzers.
- Die Liste „Was ist neu“ (arrays.xml `info_whats_new_items`) war bis 0.3.6 auf dem Stand von 0.3.0. Sie gehört zu jedem Release-Schritt, vor dem Tag; Screenshot info_top_* zeigt sie.
- `am start`/`install` holt Spyhound auch über eine gerade benutzte App nach vorne. Auf dem Pixel 11 ist das erlaubt (Belkis, 2026-11-03: „du darfst mein Handy benutzen, auch wenn ich es benutze“). Vor Bildschirmfotos trotzdem den Fokus prüfen, damit nie Privates im Bild landet.
- Bezeichnungen von Einstellungen nie aus dem Gedächtnis schreiben: aus den Ressourcen der Settings-APK des Geräts lesen (`aapt2 dump resources`, Sprache `(de)`). „WLAN-Debugging“ stand monatelang falsch in der App (2026-11-02).
- Benachrichtigungsleiste nie abfotografieren: Sie zeigt fremde Inhalte. Nur per uiautomator lesen (2026-11-02).
- Fokus-Prüfung und Aktion nie in einem Befehl verketten, wenn die Aktion selbst die App wechselt: Erst prüfen, Ergebnis lesen, dann handeln. Sonst landet ein App-Start über der App, in der Belkis gerade schreibt (2026-11-02).
- Ein einmal gekoppeltes Gerät verbindet adb per mDNS von selbst wieder. Fremde Geräte nach dem Lesen trennen und den
  Besitzer bitten, WLAN-Debugging auszuschalten und pop-os unter „Gekoppelte Geräte“ zu entfernen.
- **Vor jedem Tipp und jeder Aufnahme am Gerät `mCurrentFocus` prüfen – auch mit Freigabe.** Steht Spyhound nicht vorne:
  abbrechen. Am 2026-11-02 ging ein Tipp in eine fremde App und die Serienaufnahmen zeigten private Inhalte (sofort gelöscht).
- **Release erst committen und taggen, dann bauen.** AGP schreibt die Git-Revision in `META-INF/version-control-info.textproto`;
  0.3.4 wurde aus dem Arbeitsbaum vor dem Commit gebaut und ist darum nur inhaltlich, nicht vollständig reproduzierbar (2026-11-02).
- Hängende Agentenläufe nach jeder Runde prüfen (`pgrep -af cursor-agent`): ein Lauf hing 14 h auf einem gelöschten Worktree.
- 0.2.0 stürzte beim Start ab: R8 entfernte den von WorkManager per Reflexion genutzten Room-Konstruktor. Debug-Build,
  181 Unit-Tests und Screenshot-Tests waren grün – keiner davon läuft verkleinert. Lehre: Vor jeder Veröffentlichung
  die **Release-APK auf einem echten Gerät starten** und das Absturzprotokoll lesen (`am start` + `logcat -b crash`
  geht auch bei gesperrtem Gerät). Jede neue Bibliothek mit Reflexion braucht Keep-Regeln. (2026-11-02, behoben 0.2.1)
- JVM-Screenshot-Tests fanden in der ersten Runde drei echte Fehler, die Unit-Tests nie zeigen: Knopf bricht mitten im
  Wort um, Tablet-Spalte schneidet das Statuspanel ab, Zahlen nach Systemsprache statt App-Sprache („4,200“ auf
  Deutsch). Lehre: Jede sichtbare Änderung bekommt ein Screenshot-Bild DE/EN × Telefon/Tablet, und jemand sieht es an.
- Fremde Agenten-Arbeit nie ungelesen mergen: Ein Auftrag „Lizenzen aufklappbar“ brachte eine neue Rubrik mit selbst
  formulierten Lizenzzusammenfassungen („DNS-Listen stehen unter MIT“) – ungeprüfte Rechtsaussagen. Rechtstexte nur
  im Original oder geprüft (2026-11-03).
- Bildbelege nach Animationen erst aufnehmen, wenn sie ausgelaufen sind: Ein API-29-Bild zeigte „0 Funde“ neben einem
  Fund, weil der Zähler noch hochzählte (2026-11-03). Ein Matrix-Skript nie per `source` mit gesetztem `$0` laden –
  dann läuft sein `main` mit (ganze Matrix startete ungewollt).
  (2026-11-02)
- Nachts ist das Testgerät gesperrt, Zugangsdaten werden nie automatisch eingegeben. Lehre: Gerätetests in Arbeitszeiten
  legen, nachts auf Screenshot-Tests und Release-Build stützen; offene Gerätetests in der Roadmap vermerken. (2026-11-02)
- DNS-Wächter legte das DNS des ganzen Handys lahm (Pixel 9, 2026-11-01), vier Fehler in Folge: (1) Tunnel-Adresse =
  DNS-Adresse → Android stellt lokal zu, keine Anfrage erreicht den Tunnel; (2) `activeNetwork` ist bei laufendem VPN
  das VPN selbst → Anfragen im Kreis; (3) fehlende `ACCESS_NETWORK_STATE` → Absturz bei der ersten Anfrage; (4)
  `stopService` beendet einen VpnService mit offenem Tunnel nie. Lehre: Netzwerkfunktionen nur mit Messung auf echtem
  Gerät abnehmen (Anfrage zählt durch den Tunnel, `ping` eines frischen Namens, Ein/Aus) – Unit-Tests der Paketlogik
  allein beweisen nichts.
- Unter `sudo` zeigt `~` auf /root: Das Desktop-Toolkit verlor so Browser, Home und Indikator-Cache. Rechte-Erhöhung
  darf nie den Prüfgegenstand wechseln. (2026-11-01)
- Android-Sandbox: Ohne Shell sieht eine App keine fremden App-Daten, Logs oder Prozesse. Das muss als Lücke sichtbar
  sein, sonst wiegt „nichts gefunden“ Laien in falscher Sicherheit.
- Animierte Größe (`Modifier.size(animiert)`) misst die ganze Spalte jedes Frame neu: der Bildschirm wippt. Puls immer als
  Zeichnung (drawBehind/graphicsLayer) in fester Box. (2026-11-01, Pixel)
- `dumpsys package` nennt in `queriesPackages=` Apps, die eine App nur sehen *möchte* – das ist kein Beleg. Nur echte
  Paket-/Prozess-/Verlaufsnennungen zählen. (2026-11-01, Pixel: Microsoft Family Safety)
- Binder-Transaktionen sind auf ~1 MB begrenzt: Shell-Ausgaben (logcat, dumpsys) über Pipe streamen, nie als String.
- Dumpstate-Abschnitte enden an der nächsten `------ TITLE`-Zeile bzw. `DUMP OF SERVICE`; Zeilen mit
  „was the duration of“ sind Zeitmessung, keine Grenze. (2026-11-01)
- Fehlerbericht-ZIP nie auf die Platte entpacken: Zip-Slip und Zip-Bomben über Eintragszahl und
  unkomprimierte Gesamtgröße abwehren, je Abschnitt 32 MB. (2026-11-01)
- Lizenzen der Indikatoren: MVT MIT, ECHAP CC BY 4.0, Toolkit CC0 → mitliefern; Amnesty/Citizen Lab ohne Lizenz →
  nur auf dem Gerät laden.
