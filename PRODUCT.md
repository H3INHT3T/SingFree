# Product

<!-- impeccable:product-schema 1 -->

## Platform

android

## Stack

delegated: Native Android — Kotlin + Jetpack Compose with Material 3 Adaptive (NavigationRail on tablets/landscape, NavigationBar on phones/portrait), Coroutines/StateFlow, OkHttp WebSocket client + offline demo repository, Gradle wrapper producing a universal 64-bit/32-bit Android APK under an open-source (MIT / Apache-2.0) license.

## Users

- **Karaoke / KTV room guests** sitting in a dimly lit private room around a shared tabletop Android tablet (or personal Android phone), browsing songs across Myanmar, English, and Chinese catalogs, queuing tracks, adjusting vocal/pitch/volume, ordering food and drinks to the room, and toggling room lighting scenes without needing staff assistance.
- **Venue operators and self-hosters** deploying a free, open-source tablet controller APK on modern 64-bit and 32-bit Android tablets, connecting over local Wi-Fi WebSockets to a room server (or running standalone/demo mode).

## Product Purpose

Provide a clean-room, free, and open-source Android KTV room controller and hospitality tablet application (`SingFree`, inspired by the functional capabilities discovered via static analysis of `MI7_Tablet7.1.5.apk`) that replaces dated, cluttered legacy 32-bit Qt5 touch skins with a fast, modern, clean, minimalist native Android experience that runs on any modern Android tablet or phone.

## Positioning

A zero-bloat, clean-room open-source native Android room tablet app combining instant song discovery, queue & pitch/vocal room transport controls, multi-language F&B room ordering with live bill totals, and one-tap room lighting scenes in a calm, legible Material 3 adaptive workspace.

## Operating Context

- Used primarily on **shared landscape Android tablets** (10–13 inch tabletop terminals) and secondarily on **portrait Android phones** inside **low-ambient-light KTV / lounge rooms**.
- Sessions involve multiple guests passing the tablet around mid-conversation: controls must be immediately scannable at arm's length, forgiving to touch, and free of modal traps or visual clutter.
- Network environment is local venue Wi-Fi connecting to a room WebSocket server (`ws://<host>:<port>`), with instant offline/demo operation when no room server is connected.

## Capabilities and Constraints

- **100% Free & Open Source (Clean-Room Implementation):** No proprietary binaries, images, fonts, or code from `MI7_Tablet7.1.5.apk` are copied or redistributed. All source code, vector icons, and sample datasets are original open-source assets.
- **Modern Android Compatibility:** Ships as a standard Android `.apk` supporting modern 64-bit (`arm64-v8a`, `x86_64`) and 32-bit (`armeabi-v7a`) Android devices (API 26+ / Android 8.0 through Android 15+).
- **Core Functional Surfaces:**
  1. **Songbook & Search:** Instant search and filtering by All, Artists (`AA`), Song Titles (`TT`), Duets/Couple songs, Festival/Thingyan picks, MP3/Disco, and language (`Myanmar`, `English`, `Chinese`), plus popular/history sorting and one-tap Add-to-Queue or Priority-Top.
  2. **Now Playing, Queue & Room Audio Transport:** Persistent room transport bar & expandable control sheet/pane for Play/Pause, Next/Skip, Vocal Original/Instrumental toggle, Key/Pitch shift (`-6` to `+6` semitones), Master & Mic Volume, EQ presets, and active playlist reordering/removal.
  3. **Food & Drink Menu + Room Invoice:** Category/subcategory menu with Today's Specials, unit/size tier selection, cart quantity steppers, order submission, and live room bill/invoice summary with one-tap Bill Request.
  4. **Room Lighting Control:** Quick room scene presets, individual zone switches, and smooth RGB ambient accent selection.
  5. **Free Saved Songs, `.db3` Catalog Import & Room Server Connection:** 100% free on-device saved song library (zero accounts, memberships, IDs, or PINs), external `.db3` / `.sqlite` catalog importer, UI language switcher (English / Myanmar / Chinese), and WebSocket room-server connection configuration with live connection status and built-in offline demo mode.

## Brand Commitments

- **100% Free and open-source software** (`MIT` license — no memberships, no user accounts, no ads, no paywalls).
- **User-pinned aesthetic constraint:** Modern, clean, minimalist UI/UX.

## Evidence on Hand

- Static reverse-engineering report [mi7_tablet_analysis.md](file:///C:/Users/Ich8g9/.gemini/antigravity/brain/e1eaf69c-c33e-4da7-899e-ee1c81007fdb/mi7_tablet_analysis.md) documenting the functional domain models (`PlayListModel`, `BookData`, `AAModel`, `TTModel`, `MP3Model`, `FoodMenuModel`, `FoodOrderModel`, `FoodInvoiceModel`, `LightingCtrl`, `MemberModel`, `UI_LanguageModel`, `MI5ServerConnection`) of `MI7_Tablet7.1.5.apk`.
- All sample songs, artists, menu items, and room bills shipped in offline/demo mode are explicitly synthetic demonstration data (no commercial venue claims or copyrighted media bundled).

## Product Principles

1. **Zero-Friction Room Flow:** Searching a song, queuing it to the top, or flipping vocal accompaniment takes one direct tap—never buried inside nested dialogs.
2. **Calm Minimalism in a Busy Room:** Quiet surfaces, generous spacing, and restrained hierarchy keep the tablet restful and readable in a dark lounge room.
3. **Tablet-First, Phone-Ready Adaptive Layout:** Landscape tablets get a persistent navigation rail, two-pane master/detail browsing, and always-accessible room transport; phones adapt cleanly to a compact navigation bar and bottom sheet player.
4. **Offline-Resilient by Default:** Every interaction works immediately against local state with clear sync feedback when paired to a room WebSocket server.

## Accessibility & Inclusion

- Minimum `48×48 dp` touch targets with `≥8 dp` spacing for shared tabletop operation.
- High-contrast text (`≥4.5:1` body, `≥3:1` large text), full support for Android system font scaling (`sp` units), predictive Back gesture, edge-to-edge window insets, and both Dark (default for dim KTV rooms) and Light Material 3 themes.
- Multilingual UI labels and catalog support across English, Myanmar Unicode, and Chinese.
