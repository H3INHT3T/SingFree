# SingFree — Open-Source Android KTV Room Controller

[![Download Latest APK](https://img.shields.io/github/v/release/H3INHT3T/SingFree?label=Download%20APK&style=for-the-badge&color=2DD4BF)](https://github.com/H3INHT3T/SingFree/releases/latest)
[![License: MIT](https://img.shields.io/badge/License-MIT-0F766E?style=for-the-badge)](LICENSE)

**SingFree** is a 100% clean-room, **completely free and open-source (MIT)** native Android KTV / Karaoke Room Tablet & Phone application built with **Kotlin**, **Jetpack Compose**, and **Material Design 3 Adaptive** — with **zero memberships, zero accounts, zero login walls, zero ads, and zero paywalls**.

### Direct APK Download
- **[Download `SingFree-v1.0.0.apk` (Release APK)](https://github.com/H3INHT3T/SingFree/releases/latest/download/SingFree-v1.0.0.apk)** — Universal Android 8.0–15+ (`API 26–35`, 64-bit & 32-bit)
- **[View All Releases & Checksums](https://github.com/H3INHT3T/SingFree/releases)**

Designed primarily for shared landscape tabletop tablets (`10"–13"`) and secondarily for personal portrait Android phones in dimly lit karaoke rooms, SingFree replaces dated 32-bit legacy touch kiosks with a modern, clean, minimalist **Studio Cue Sheet** interface compatible with all modern 64-bit (`arm64-v8a`, `x86_64`) and 32-bit (`armeabi-v7a`) Android devices (Android 8.0 / API 26 through Android 15 / API 35).

## Complete Feature Set

- **Multilingual Songbook & Precision Search:**
  - Instant search by song title, artist, album, **initial abbreviation (`TitleAbbr`, e.g. `MRM`, `CLAH`)**, or **5-digit song code (`10482`)**.
  - **Direct Song Number Keypad (`0–9`)** with live catalog match preview and one-tap `Queue` or `Top`.
  - **Touch Handwriting Search Pad** supporting drawn strokes and character/word candidates across Myanmar (`မြန်မာ`), English (`A–Z`), and Chinese (`中文`).
  - **13 Language Script Filters:** `All`, `Myanmar`, `English`, `Chinese`, `Shan`, `Thai`, `Korean`, `Japanese`, `Kachin`, `Kayin`, `Pa-O`, `Rakhine`, `India/Hindi`, and `Vietnam`.
  - **Category, Word-Count & Initial-Letter Indexing:** `Popular`, `Duets`, `Thingyan` (Festival), `Acoustic`, `Disco / MP3`, `Saved` favorites, `1–4+ Word` title filters, and `A–Z` initial filters.
- **MV Video Preview Monitor:**
  - Preview any song's `16:9` MV stream silently on the room tablet before adding it to the queue (`VideoView` stream when connected to a venue media endpoint, or silent offline cue monitor).
- **Artists & Albums Directory:**
  - Browse by `All Singers`, `Male`, `Female`, `Duet & Band`, or `Albums`.
- **Up Next Queue, Persistent History & Popular Rankings:**
  - One-tap `+ Queue` or priority `Top`, promote upcoming tracks, clear playlist (`CLEAR PLAYLIST`), and switch to the persistent SQLite **History** tab tracking play counts (`Sung N×`).
- **Room Audio & 5-Band Graphic EQ Transport:**
  - Docked bottom Room Cue Bar with Play/Pause, Replay, Skip, Mute, inline `Vocal: INST` / `ORIG` toggle, and `Key -6..+6` semitone stepper.
  - Expandable **Room Audio & 5-Band EQ Mixer** supporting 4 vocal routing modes (`INST`, `ORIG`, `L-CH`, `R-CH`), Music & Microphone volume sliders, 4 acoustic EQ presets (`Studio Flat`, `Warm Vocal`, `Lounge Bass`, `Bright Stage`), and a **5-Band Graphic Equalizer (`60 Hz`, `230 Hz`, `910 Hz`, `3.6 kHz`, `14 kHz`, `-12..+12 dB`)**.
- **Food & Drink Ordering + EasyCashier Room Invoice:**
  - Real-time menu search, category filters (`Today's Specials`, `Drinks & Tea`, `Lounge Snacks`, `Sharing Platters`), trilingual item names (`English` / `မြန်မာ` / `中文`), up to 3 unit/price tiers per item, and automatic percentage discounts.
  - Live Order Tray with quantity steppers, `Send Order` (`-EASYCASHIER` `-SendOrder`), submitted room invoice history, open balance total, and one-tap `Request Bill` (`-EASYCASHIER` `-RequestBill`).
- **5-Channel Room Lighting Controller:**
  - Direct relay/dimmer control for all 5 hardware outputs (`Output_4` Spot Light, `Output_5` White Light, `Output_3` Disco Light, `Output_2` Laser Light, `Output_1` Flash Light), 5 one-tap room lighting scenes, and 6 ambient RGB wash swatches (`-LIGHTCTRL`, `-SWITCH`, `-RGB`).
- **Free On-Device Saved Songs, Local `.db3` SQLite Importer & WebSocket Server:**
  - 100% free on-device Saved Songs (`singfree_room.db`) with one-tap `Queue All Saved` and `Clear Saved` — no member accounts, Member IDs, or PINs required.
  - Built-in **SQLite `.db3` / `.sqlite` Catalog Importer** supporting `MainSearch`, `MainArtist_*`, `MainItemList`, and `UnitList` tables via Android's document picker or `/sdcard/MI7Droid/Database/` folder scan.
  - Dual-protocol OkHttp WebSocket client (`ws://<host>:<port>`) emitting structured JSON alongside legacy `MI5/MI7` (`_CMD_2`) command tags, paired with zero-setup **Offline Demo Mode**.

## Project Structure

- `app/src/main/java/org/singfree/app/model` — Domain models, 13-language song enums, 5-band EQ & lighting schemas, and trilingual UI localization (`English`, `မြန်မာ`, `中文`).
- `app/src/main/java/org/singfree/app/data` — `LocalDatabaseManager` (on-device SQLite history/favorites persistence & external `.db3` catalog importer), `RoomWebSocketClient` (JSON + `MI5/MI7` WebSocket protocol), and `DemoCatalog` (clean-room synthetic dataset).
- `app/src/main/java/org/singfree/app/ui` — `RoomViewModel`, adaptive `SingFreeApp` shell, screens (`SongbookScreen`, `FoodMenuScreen`, `LightingAndRoomScreens`), and components (`RoomCueBar`, `TouchInputModals`, `VideoPreviewSheet`).
- `app/src/main/java/org/singfree/app/ui/theme` — Material 3 Studio Cue Sheet Dark & Light color tokens (`Color.kt`, `Theme.kt`) and `sp`-scaled tabular typography (`Type.kt`).
- `app/src/test/java/org/singfree/app/SingFreeVerificationTest.kt` — Robolectric + Roborazzi multi-device visual verification captures and end-to-end functional parity unit tests.

## Building from Source

Requires **JDK 17 or 21** and the **Android SDK (`compileSdk 35`)**:

```bash
./gradlew assembleDebug assembleRelease testDebugUnitTest
```

Compiled APKs:
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
- Release APK: `app/build/outputs/apk/release/app-release.apk`

## License

Released under the [MIT License](LICENSE). SingFree is an independent clean-room open-source implementation containing zero proprietary code, binaries, fonts, or media assets.
