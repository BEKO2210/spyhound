<p align="center">
  <img src="docs/brand/hero.webp" width="100%" alt="Spyhound – a radar sweeps over a phone's apps and lights up one known spyware trace">
</p>

<p align="center">
  <b>Check your Android phone for traces of known spyware and stalkerware.</b><br>
  On the phone itself. Offline. No account, no tracking, free for everyone.
</p>

<p align="center">
  <a href="https://github.com/BEKO2210/spyhound/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/BEKO2210/spyhound?color=FFB547&labelColor=0A0E14"></a>
  <img alt="Android 10+" src="https://img.shields.io/badge/Android-10%2B-3FC9A8?labelColor=0A0E14">
  <a href="LICENSE"><img alt="Apache-2.0" src="https://img.shields.io/badge/license-Apache--2.0-F2EBE0?labelColor=0A0E14"></a>
  <img alt="No telemetry" src="https://img.shields.io/badge/telemetry-none-3FC9A8?labelColor=0A0E14">
</p>

<p align="center">
  <a href="README.de.md">Deutsche Version</a> ·
  <a href="#install">Install</a> ·
  <a href="#verify-the-apk">Verify the APK</a> ·
  <a href="#getting-help">Getting help</a>
</p>

<p align="center">
  <img src="docs/shots/release/start-en.png" width="30%" alt="Start screen with the status panel">
  &nbsp;
  <img src="docs/shots/release/scan-en.png" width="30%" alt="Scan with the radar">
  &nbsp;
  <img src="docs/shots/release/guidance-en.png" width="30%" alt="Result with plain-language guidance">
</p>

---

## Why Spyhound

Checking a phone for spyware such as **Pegasus, Predator or Graphite** usually needs a computer, a command line and
expert tools. People who fear they are being watched – by a state, an ex-partner or an employer – rarely have any of
that. Spyhound brings the same published indicators to the phone, in plain language, in English and German.

- **One tap.** Press *Scan now*; the radar shows what is being checked, item by item.
- **Honest results.** Never "your phone is clean" – only *no known traces in the checked areas*, and every area that
  could not be checked is listed.
- **What to do next.** Every finding and every lead explains *What does this mean?* and *What can I do?*, with direct
  buttons (open app info, open the right setting, contact a helpline).
- **Nothing leaves your phone.** The scan runs offline. No telemetry, no ads, no account.

## What it checks

Spyhound compares what it can see on your phone with **published indicators of compromise** from security researchers
– app package names, APK hashes, signing certificates, domains, IP addresses and file names – from 46 pinned sources
(Amnesty Tech / MVT, Citizen Lab, ECHAP stalkerware list, ESET malware sample hashes and more). Installed APKs and
files in shared storage are also checked against **ESET Research** lists (`eset/malware-ioc`, BSD-2-Clause): five
Android campaigns, **exact SHA-256 matches only** – not a general virus scan. It also points out things worth a closer look,
such as apps from outside a store with far-reaching permissions, an unlocked bootloader or an old security patch.

<p align="center"><img src="docs/brand/results.webp" width="100%" alt="Three kinds of result: a finding (known trace), a lead (worth a look) and a gap (not checked)"></p>

<details><summary>As a table</summary>

| Result | Meaning |
|---|---|
| 🔴 **Finding** | A published indicator matches. State-grade spyware and stalkerware get different, careful advice. |
| 🟡 **Lead** | Worth a look, never an alarm on its own – many harmless apps look like this. |
| ⚪ **Gap** | A check that could not run, with what would close it. |

</details>

### Check depth

Each level adds to the one before. Without special access Spyhound still does everything Android allows.

<p align="center"><img src="docs/brand/depth.webp" width="100%" alt="Three check levels: Basic (nothing to set up), Deep (wireless debugging, no PC) and Root"></p>

<details><summary>As a table</summary>

| Level | What you need | What is checked |
|---|---|---|
| **Basic** | Nothing | Installed apps (names, APK hashes, certificates, sideloaded apps with sensitive permissions), device state (patch level, bootloader, root traces, debugging), links in SMS (if allowed), files in shared storage (if allowed) |
| **Deep** | Wireless debugging (Android 11+), set up once in the app – or [Shizuku](https://shizuku.rikka.app/) | Everything in Basic, plus running processes, the full package list, system logs and `dumpsys` output |
| **Root** | A rooted phone | Everything in Deep, with root access |

</details>

The status panel on the start screen always shows which level is active and what Spyhound may use (SMS, files,
sources, DNS watch).

### Also included

- **Offline malware fingerprints** – apps and files in Downloads against ESET's bundled hash lists (AridSpy, VajraSpy,
  SpyLoan, NGate, PromptSpy). Only exact matches; a small, named set of campaigns – not Play Protect and not
  real-time protection.
- **Who can do what** – every app with access to camera, microphone, location, SMS, accessibility and more, grouped
  by right; rights that appeared since your last check are marked.
- **Secure your phone** – a short checklist (screen lock, debugging, security patch, apps allowed to install apps)
  with a button straight to the right setting.
- **Checked time range** – the result says how far back messages, system logs and files reach, so you know what a
  scan could and could not see.
- **Weekly background check** (optional, off by default) – basic checks only, no network, and a notification only
  when something new is found.
- **DNS watch** – an optional local filter (no VPN server) that warns when an app on your phone contacts a domain
  known from spyware.
- **Bug report analysis** – read an Android bug report ZIP offline, for checks that need system data you cannot grant
  otherwise.
- **Share report** – a plain-text report you can hand to a helpline. You decide whether and with whom.
- **Short summary** – a small JSON hand-off for another app, e.g. one that warns you before restoring keys: counts,
  names of matched indicators and what was not checked, never your apps or device details. See [docs/HANDOFF.md](docs/HANDOFF.md).

## What Spyhound does not do

- **No real-time protection.** It checks when you ask it to.
- **Only published traces.** New or unpublished spyware will not be detected.
- **"No known traces" is not a guarantee** that your phone is safe.
- **It does not remove spyware.** Removing an app can alert the person watching you – see [Getting help](#getting-help).

## Install

Spyhound is distributed as an APK on GitHub, not in the Play Store.

1. On your phone, open the [latest release](https://github.com/BEKO2210/spyhound/releases/latest) and download
   `spyhound-<version>.apk`.
2. Open the file. Android asks whether to allow installs from this source – allow it for this one install.
3. Install, then switch that permission off again.

Optionally, before installing, check the file on a computer with `sha256sum -c SHA256SUMS`, or compare the APK signing
certificate SHA-256 to the fingerprint on the release page (full value under [Verify the APK](#verify-the-apk)). A newer
version installs over the one you already have – you do not need to uninstall first.

**Automatic updates:** with [Obtainium](https://github.com/ImranR98/Obtainium) you get every new release straight
from GitHub. Add `https://github.com/BEKO2210/spyhound` in Obtainium, or on the phone open
[obtainium://add/https://github.com/BEKO2210/spyhound](obtainium://add/https://github.com/BEKO2210/spyhound).
F-Droid inclusion is requested ([fdroiddata!55616](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/55616)).

Requires Android 10 or newer. The deep check without a PC needs Android 11 or newer.

## Verify the APK

Every release is signed with the same key. Before installing, you can check that the file is genuine:

**Signing certificate (SHA-256)**
```
2A:E3:BD:1B:92:01:73:9C:33:01:97:C3:00:70:6B:ED:B8:00:51:47:01:06:42:02:67:52:F9:29:84:26:BD:4A
```

```
apksigner verify --print-certs spyhound-<version>.apk   # certificate digest must match the line above
sha256sum -c SHA256SUMS                                   # file must match the published checksum
```

Android itself refuses an update that is signed with a different key, so once installed, only genuine updates can
replace it.

**Rebuild it yourself.** Releases are reproducible: building the release tag gives byte-identical contents (every dex
file, resource and library – only the signature differs, because you do not have the key):

```
scripts/verify-reproducible.sh v<version> spyhound-<version>.apk   # prints REPRODUCIBLE or the differing files
```

## Privacy

- **The scan is offline.** It never uses the network.
- **No telemetry**, no trackers, no analytics, no ads.
- **Network only for indicator updates**, and only when you tap *Update sources*: fixed sources, fixed commits, every
  file must match its SHA-256 checksum, no redirects. If `raw.githubusercontent.com` cannot be reached, the same
  files are loaded through `api.github.com`. The same tap asks `api.github.com` for the newest Spyhound
  version number and shows a note if yours is older; the app never downloads or installs an update itself. These
  connections to `raw.githubusercontent.com` and `api.github.com` (GitHub, USA) transmit your IP address.
- **The optional DNS guard** is a local filter on the phone, not a VPN server: it compares DNS lookups with the lists
  and passes them on unchanged to the DNS server of your network. It runs only while you have switched it on.
- **The deep check** talks to its own phone only. To find the debugging service it asks on the local Wi-Fi (mDNS);
  that query never goes to the internet.
- Results stay on your device until you share them.

Legal notice, privacy policy and disclaimer: [docs/LEGAL.md](docs/LEGAL.md) (German version authoritative; also in the
app under *About Spyhound*). Controller: Belkis Aslani, Vogelsangstraße 32, 71691 Freiberg am Neckar, Germany,
belkis.aslani@gmail.com.

## Getting help

If you think you are being targeted, do not rely on this app alone. These organisations help for free:

- **Access Now Digital Security Helpline** – <https://www.accessnow.org/help/> – help@accessnow.org
- **Amnesty International Security Lab** – <https://securitylab.amnesty.org/>
- **Germany, violence against women helpline** – 116 016 (free, 24/7, many languages)

If you fear for your safety, think about how a visible change – removing an app, resetting the phone – might be
noticed by the person monitoring you. Do not reset the phone before an expert has looked at it, or evidence is lost.

## FAQ

**Does Spyhound need root?** No. Basic works on every phone; the deep check needs only wireless debugging.

**Why does it ask for SMS and file access?** To check links in messages and files in shared storage against known
indicators. Both are optional; without them those areas are listed as gaps.

**I can't allow SMS.** Android protects SMS for apps installed outside the Play Store ("restricted settings"). Open
Settings → Apps → Spyhound, tap ⋮ at the top right, choose "Allow restricted settings", then tap "Allow" in Spyhound
again. Spyhound shows these steps itself and opens the app info for you.

**Why does it want wireless debugging?** Android hides processes and system logs from normal apps. Wireless debugging
lets Spyhound read them on the phone itself – no computer, no second app. You can switch it off after the scan.

**It found a lead. Am I hacked?** Not necessarily. A lead is something worth checking. Open it to see what it means
and what you can do.

## Building from source

Requirements: JDK 21 and the Android SDK (`sdk.dir` in `local.properties`).

```
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`. Documentation (German): [specification](docs/SPEC.md),
[roadmap](docs/ROADMAP.md), [design standard](docs/DESIGN.md), [test matrix](docs/TESTMATRIX.md).

## License and credits

Apache License 2.0, see [LICENSE](LICENSE). Spyhound reimplements the logic of the
[Zero Breach Toolkit](https://github.com/interplains/Zero-Breach-Toolkit) in Kotlin. Indicator sources and libraries
are credited in [NOTICE](NOTICE). The short-summary format was proposed by Damadori
([@IA-DAMA](https://github.com/IA-DAMA)) in [#3](https://github.com/BEKO2210/spyhound/issues/3).

## Support

Spyhound is free and stays free – every scan, for everyone, without accounts, ads or a paywall. If it helped you, you
can support its development: **[Become a sponsor on GitHub](https://github.com/sponsors/BEKO2210)**.

### MalwareBazaar

Spyhound checks app hashes against the Android subset of abuse.ch MalwareBazaar: only APK SHA-256, family and sample link (about 10,100 hashes). The list lives in this repository under [`data/malwarebazaar/`](data/malwarebazaar/README.md) and is pinned by commit and SHA-256 like every other source. It is not bundled in the APK: the phone downloads it only when you tap "Update sources". It is refreshed at most once a week from the authenticated official export.

Malware hash data courtesy of abuse.ch MalwareBazaar (https://bazaar.abuse.ch), provided in collaboration with Spamhaus Technology. Used with permission. Data is provided as-is, without guarantee of accuracy; detections may include false positives.

Data is subject to the abuse.ch Terms of Use, included with permission.
See [NOTICE](NOTICE) for redistribution and fork conditions.
