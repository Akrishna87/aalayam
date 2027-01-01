# 🛕 Aalayam

**Hindu temples of India — darshan & pooja timings, offline.**

Aalayam is a small native Android app to browse famous Hindu temples across India and see their approximate opening / darshan hours and main pooja / aarti times. Built for Aravind, by Chitti (the app factory 🏭).

> **Honest scope (v2.17):** Aalayam does **not** literally contain every temple in India — that is hundreds of thousands of temples. v2.17 ships a curated list of **789 temples**, including all **108 Divya Desams** (106 earthly + Thirupparkadal & Thiruparamapadam, the 2 celestial), the **Arupadai Veedu** (6 Murugan abodes), **Navagraha temples of Tamil Nadu (9)**, **Pancha Bhoota Sthalams (5)**, **Jyotirlingas (12)**, **all 51 Shakti Peethams (Tantra Chudamani list)**, **Sapta Puri (7)**, **Char Dham (4)**, **Pancharama Kshetras (5)**, **Ashta Vinayak (8)** and **Sapta Vidanga Thyagaraja temples (7)**, **Paadal Petra Sthalams (68 of 274 tagged so far, growing in daily batches)**, across Tamil Nadu, Andhra Pradesh, Telangana, Karnataka, Kerala, Maharashtra, Gujarat, Uttar Pradesh, Uttarakhand, Odisha, West Bengal, Assam, Jammu & Kashmir, Rajasthan, Madhya Pradesh, Delhi, Himachal Pradesh, Punjab, Goa, Chhattisgarh, Haryana, Bihar, Jharkhand, Tripura, Arunachal Pradesh, Manipur, Meghalaya, Nagaland, Sikkim and Sri Lanka (Paadal Petra Eezha Nadu temples). More temples can be added easily (see *Adding a temple*).

> 🛕 **v2.17 (2027-01-01):** daily temple batch — Paadal Petra Sthalams batch 1, +36 new temples, 789 total, new Paadal Petra collection chip (68 of 274 tagged).
>
> ⚠️ **Timings disclaimer:** All timings are approximate, based on commonly published darshan hours. Temple timings change on festivals, eclipses, special pooja days and seasons. **Please verify before visiting** — ideally on the temple's official site / trust office.

## Features

- 📍 Near me (v2.4): nearest temples from your current location, sorted by approximate distance with radius filters (10/25/50/100 km) and "Temples near <city>"; location permission is asked only when you open Near me, approximate location only, used only on the phone, never stored or shared — the app works fully without it
- ✨ Modern UI (v2.1): Kotlin + Jetpack Compose + Material 3 — gradient hero header, Material search bar, filter chips, elevated cards with initial avatars, bottom navigation (Home / Near / Groups / Saved / Recent / Settings), dark mode following system
- ⚙️ Settings (v2.3, themes + version + backup): app version, temple/favourite counts, and favourites import/export — save favourites + recently viewed to a JSON file (or share it via WhatsApp/Drive) and import it on a new phone with Merge or Replace; no permission needed
- ⭐ Favourites (star, saved on phone), 🕘 recently viewed, ↗ share temple, ⇅ sort by name/state
- 🟢 "Open now?" pill (approx, from India time, or local time for temples abroad; seasonal/celestial show "Hours vary")

- 🔍 Search by temple name, city, state or deity (e.g. `Murugan`, `Chennai`, `Shiva`)
- 🏷️ Collection chips (horizontal scroll): All Temples / Arupadai Veedu (6) / Divya Desams (108) / Navagraha (9) / Pancha Bhoota (5) / Jyotirlingas (12) / Shakti Peethams (51) / Sapta Puri (7) / Char Dham (4) / Pancharama (5) / Ashta Vinayak (8) / Sapta Vidanga (7) / Paadal Petra (68 of 274 so far), plus filter chips by state. Detail screen shows all group memberships (e.g. Thirunallar = Navagraha Sani + Sapta Vidanga)
- 📍 "Open in Google Maps" button on every earthly temple (coordinates where known, otherwise temple+city search; opens Maps app, no API key, no permission needed for the link itself)
- 🛕 Temple cards with city, deity and opening hours
- 📄 Detail screen: deity, darshan hours, main poojas/aartis, good-to-know notes
- 📴 Fully offline, no account, no ads; the only Android permission is location for Near me (optional, on-phone only)
- 📦 Compose APK (R8-minified release build, debug-signed; the v1.x plain-Java APK was tiny, v2.x trades size for a modern Material 3 UI)

## Screenshots

<!-- TODO: add screenshots after first device install -->
| Temple list | Temple detail |
|---|---|
| _screenshot placeholder_ | _screenshot placeholder_ |

## Requirements

- Android **8.0 (API 26)** or newer
- Target SDK 34 (Android 14)

## Install (debug APK)

1. Download `aalayam-debug.apk` (from GitHub Actions artifacts or a release).
2. Copy it to your Android phone's Downloads folder and open it from the Files app.
3. Allow **"Install unknown apps"** for Files if prompted.
4. If Play Protect warns, choose **Install anyway** (this is a debug-signed personal build, not a Play Store release).

> **Updating:** From v1.2.1 onwards, published APKs install over the old version. If you installed a pre-1.2.1 build and the update fails with a signature mismatch, uninstall Aalayam once, install 1.2.1, and future updates will install over it.

### Signing

Android takes an update only from the key that signed the installed app. The old key, `signing/aalayam-debug.keystore.b64`, is public, so published builds are signed with a private key, `signing/release.p12`, which is locked with the `RELEASE_KEY_PASSWORD` repository secret. `signing/rotation.lineage` tells phones that it took over from the old key, so installed copies update in place and Android 9+ then refuses the old key. Android 8 only knows the old one.

To set it up once, add the secret (at least 20 characters, and keep a copy in a password manager: without it no more updates can be made), then run the [Signing key](https://github.com/Akrishna87/aalayam/actions/workflows/signing-key.yml) workflow. Until then, builds use the old key. Never make a second key.

`build.sh` on its own always signs with the old key. Once the private key is in use, such an APK is for testing only: install the one from GitHub instead.

## Build from source

Gradle + Kotlin + Jetpack Compose (Material 3). `build.sh` is still the entry point: it bootstraps Gradle 8.7 itself (downloads it if needed, no wrapper jar in the repo), decodes the persistent debug keystore, and runs `:app:assembleDebug`. That keeps GitHub Actions working without workflow changes.

Prerequisites: JDK 17 and Android SDK with `platforms/android-34` + `build-tools/34.0.0`, plus internet on first build for Compose dependencies (cached afterwards).

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
./build.sh
# Output: build/aalayam-debug.apk
```

On the factory machine the defaults already point at `~/workspace/android-toolchain/`, so just `./build.sh` works there. If you have Gradle installed, `./gradlew assembleDebug` equivalents also work via `gradle :app:assembleDebug` once `local.properties` points at your SDK.

### Run the unit tests

Pure search/filter logic is unit-tested with plain `javac`/`java` (no emulator needed):

```bash
javac -encoding UTF-8 -d /tmp/aalayam-test \
  app/src/main/java/com/aravind/aalayam/Temple.java \
  app/src/main/java/com/aravind/aalayam/TempleData.java \
  app/src/main/java/com/aravind/aalayam/SearchLogic.java \
  app/src/main/java/com/aravind/aalayam/OpenNow.java \
  app/src/main/java/com/aravind/aalayam/UserData.java \
  app/src/main/java/com/aravind/aalayam/Appearance.java \
  app/src/main/java/com/aravind/aalayam/Nearby.java \
  app/src/test/java/com/aravind/aalayam/SearchLogicTest.java \
  app/src/test/java/com/aravind/aalayam/AppearanceTest.java \
  app/src/test/java/com/aravind/aalayam/NearbyTest.java
java -cp /tmp/aalayam-test com.aravind.aalayam.SearchLogicTest
java -cp /tmp/aalayam-test com.aravind.aalayam.AppearanceTest
java -cp /tmp/aalayam-test com.aravind.aalayam.NearbyTest
```

### CI

Every push runs [GitHub Actions](.github/workflows/build-apk.yml): unit tests + APK build, with the APK uploaded as a workflow artifact.

## Architecture

```
app/src/main/java/com/aravind/aalayam/
├── MainActivity.java   # Launcher activity (Java stub) -> Compose UI
├── AalayamApp.kt       # Jetpack Compose + Material 3 UI: bottom nav, search, groups, favourites, detail
├── OpenNow.java        # Pure open-now logic over approximate hours (unit-tested)
├── UserData.java       # Pure favourites/recents/sort/share logic (unit-tested)
├── Temple.java         # Plain data model (name, city, state, deity, hours, poojas, note)
├── TempleData.java     # Curated dataset + 108 Divya Desams merge + temple groups (753 temples)
└── SearchLogic.java    # Pure search/filter logic (unit-tested)
app/src/test/java/com/aravind/aalayam/
├── SearchLogicTest.java
├── AppearanceTest.java
└── NearbyTest.java
build.sh                # Bootstraps Gradle 8.7 + builds Compose APK
settings.gradle / build.gradle / app/build.gradle  # Gradle + Compose config
docs/
├── DATA_SOURCES.md     # Where timings come from and how to verify them
└── ROADMAP.md          # Planned improvements
```

Design choices: Kotlin + Jetpack Compose + Material 3 UI, Java data/logic classes kept and unit-tested, offline-first; location permission only for Near me (optional, never stored/shared). Same package and signing key as v1.x, so v2.4 installs over earlier versions.

## Adding a temple

Add one line in `TempleData.java`:

```java
l.add(new Temple("Temple Name","City","State","Deity",
    "Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 9:00 PM",
    "Main poojas / aartis",
    "Good-to-know note"));
```

Rules: use approximate (`~`) timings unless verified from the temple's official source, note seasonal closures, and never invent precise pooja times. See [docs/DATA_SOURCES.md](docs/DATA_SOURCES.md).

## Roadmap

See [docs/ROADMAP.md](docs/ROADMAP.md). Headlines: festival calendar notes, and eventually a verified live data source.

## License

Personal project. Temple names and timings are factual public information.
