# Changelog

## 2.3 — 2026-12-20
- Themes & colour customisation (Settings → Appearance), modelled on Aravind's Sievr app: 12 app-colour skins (Aalayam maroon default, Temple Gold, Peacock, Lotus, Sunset, Forest, Ruby, Lagoon, Sandalwood, Slate, Ocean, Royal Indigo) — one accent recolours headers, buttons, chips and cards app-wide, instantly, with live preview
- Background tint None / Light / Strong; theme mode Follow phone / Light / Dark / Pure black; text size (Small–Extra large, multiplies phone font scale) and font choices (Aalayam, System, Serif, Condensed, Monospace, Handwritten) — all persisted on phone
- Bonus beyond Sievr's presets: Custom colour via hue slider
- Pure logic in Appearance.java (unit-tested: skins, modes, tint/font validation, contrast picks, hue round-trip); version 2.3 (versionCode 10), same package/signing key, installs over 2.2

## 2.2 — 2026-12-20
- Settings tab (5th bottom-nav item): app name, version, temple/favourite/recent counts, about + timings note
- Favourites import/export for moving to a new phone: export favourites + recently viewed to a JSON file (Storage Access Framework, no permission), share the backup via the share sheet (WhatsApp/Drive/…), import from file with Merge or Replace choice and a summary (added / already there / skipped unknown temples)
- Backup format v1: temples identified by stable key (name|city|state, with name|city fallback on import), includes app version + export date; invalid files are rejected with a friendly message
- Version bump to 2.2 (versionCode 9); same package and persistent debug signing key, installs over 2.1

## 2.1 — 2026-12-20
- Design overhaul (Aravind: colours, layout/cards, speed all needed work): premium ivory/maroon palette with restrained saffron/gold, serif display typography, gopuram-silhouette + kolam-dot hero art (Canvas), properly designed dark theme
- Layout: Home hero with greeting + temple/open-now/collection stats, featured sacred-collection shortcut cards, cleaner temple cards (monogram medallion, clear name > city > deity hierarchy, tidy status/tag pills), Groups as 2-column gradient cards, detail hero with large monogram and sticky Maps/Share/Save action bar
- Speed: open-now status, state list and group counts precomputed once; filtering keyed with derivedStateOf; immutable row models + stable lambdas; LazyColumn/Grid keys + contentType; removed list-item size animations; R8 minify + resource shrinking (release build, same debug signing key)
- Version bump to 2.1 (versionCode 8); same package and persistent debug signing key, installs over 2.0

## 2.0 — 2026-12-20
- UI rebuilt in Kotlin + Jetpack Compose + Material 3 (Aravind: v1.4 UI felt two decades old): Material search bar, filter chips, elevated cards, bottom navigation, gradient hero headers, animations, dark mode following system
- All v1.4 features preserved: 294 temples, temple groups, favourites, recently viewed, share, sort, "open now?" indicator, Google Maps links, offline, no permissions
- Java data/logic classes (TempleData, SearchLogic, OpenNow, UserData) kept unchanged and unit-tested; MainActivity is now a thin Java launcher into Compose
- Build system: Gradle 8.7 + AGP 8.5.2 + Kotlin 2.0.20 + Compose BOM 2024.09.00, bootstrapped by build.sh (no wrapper jar, no CI workflow change)
- Version bump to 2.0 (versionCode 7); same package and persistent debug signing key, installs over v1.4. APK is larger (8.4 MB) than the tiny v1.x builds

## 1.4 — 2026-12-20
- Modern UI: gradient header, rounded elevated cards with temple-initial avatars, group/status pills, bottom navigation (Home / Groups / Favourites / Recent), Groups tab with collection cards, dark mode following system
- Favourites: star any temple, saved on phone (SharedPreferences), Favourites tab
- "Open now?" indicator (approx): green/red/grey pill from phone time vs approximate hours; seasonal/celestial/unparseable shows "Hours vary", never guessed
- Recently viewed tab (last 12), share temple (name/city/hours/Maps link), sort by name or state, search clear button, efficient ListView
- Modern detail screen: status pill, group pills, section cards, Maps / Share / Save actions
- Version bump to 1.4 (versionCode 6); same persistent debug signing key, installs over v1.3

## 1.3 — 2026-12-20
- Temple groups (collections) like Arupadai Veedu, as suggested by Aravind: Navagraha temples of Tamil Nadu (9, graha-tagged), Pancha Bhoota Sthalams (5, element-tagged), Jyotirlingas (12), Shakti Peethams in app (21), Sapta Puri (7), Char Dham (4), Pancharama Kshetras (5), Ashta Vinayak Maharashtra (8), Sapta Vidanga Thyagaraja temples (7)
- 25 new temples added (294 total); existing temples tagged in place, no duplicates; detail screen shows all group memberships
- Collection chips row now scrolls horizontally with 12 groups; search works within a group
- Version bump to 1.3 (versionCode 5); same persistent debug signing key, updates install over v1.2.1

## 1.2.1 — 2026-12-20
- Signing fix: persistent debug keystore in `signing/` (base64-committed) used by local + CI builds, so every APK has the same signature and updates install over the previous version. Previously the key was generated inside `build/` and changed whenever it was cleaned / on CI runners.
- Note: builds before 1.2.1 may have a different signature — uninstall the old Aalayam once, install 1.2.1, and future updates will install over it.
- Version bump to 1.2.1 (versionCode 4)

## 1.2 — 2026-12-20
- All 108 Divya Desams added/tagged (Chola 40, Nadu 2, Thondai 22, Vada 11, Malai 13, Pandya 18, celestial 2); overlaps deduplicated, 269 temples total
- Arupadai Veedu collection filter (6 Murugan abodes) + Divya Desams collection filter
- "Open in Google Maps" button per earthly temple (coords where known, else name+city search; no permission/API key)
- Version bump to 1.2 (versionCode 3)

## 1.1 — 2026-12-20
- Added 121 temples (179 total): Tamil Nadu expansion incl. remaining Arupadai Veedu, Pancha Bhoota completion, Divya Desam highlights; remaining Jyotirlingas (Grishneshwar, Vaidyanath, Nageshwar); more Shakti Peethams; wider coverage of Goa, Chhattisgarh, Haryana, Bihar, Jharkhand, Tripura and more
- Version bump to 1.1 (versionCode 2)

## 1.0 — 2026-12-19
- First release: 58 curated temples, search, state filter, detail screen
- Offline, dependency-free, no permissions; min Android 8.0
- Gradle-free build (`build.sh`) + GitHub Actions CI
