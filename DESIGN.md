---
name: SingFree
description: Calm mastering-studio cue sheet design system for the SingFree native Android KTV room controller.
colors:
  jade-signal: "#2DD4BF"
  jade-ink-deep: "#05201D"
  jade-chamber: "#123934"
  jade-mist: "#A7F3D0"
  deep-teal-signal: "#0F766E"
  mint-chamber: "#CCFBF1"
  steel-secondary: "#94A3B8"
  steel-chamber: "#232B36"
  steel-mist: "#DCE3EC"
  slate-secondary-light: "#475569"
  amber-priority: "#F59E0B"
  amber-ink-deep: "#241500"
  amber-chamber: "#3B2607"
  amber-glow: "#FDE68A"
  burnt-amber-priority: "#92400E"
  obsidian-well: "#0D0F11"
  charcoal-canvas: "#111315"
  studio-surface: "#14171B"
  rail-slate: "#161A1E"
  cue-slate: "#1A1E24"
  variant-slate: "#222830"
  control-slate: "#21262E"
  peak-slate: "#29303A"
  slate-hairline: "#252B34"
  slate-border: "#3A4350"
  muted-pewter: "#A5B0BE"
  chalk-ink: "#F3F4F6"
  coral-fault: "#F87171"
  coral-chamber: "#451217"
  alabaster-sheet: "#F5F7F8"
  paper-surface: "#FFFFFF"
  mist-rail: "#EFF2F5"
  ash-card: "#E8ECEF"
  ash-control: "#DFE4E9"
  ash-hairline: "#CFD6DF"
  graphite-muted: "#46505D"
  slate-ink: "#11151A"
  crimson-fault: "#B91C1C"
typography:
  headlineMedium:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "26sp"
    fontWeight: 600
    lineHeight: "34sp"
    letterSpacing: "-0.4sp"
    fontFeature: "tnum"
  headlineSmall:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "22sp"
    fontWeight: 600
    lineHeight: "28sp"
    letterSpacing: "-0.2sp"
    fontFeature: "tnum"
  titleLarge:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "19sp"
    fontWeight: 600
    lineHeight: "26sp"
    letterSpacing: "-0.1sp"
    fontFeature: "tnum"
  titleMedium:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "16sp"
    fontWeight: 600
    lineHeight: "23sp"
    letterSpacing: "0sp"
    fontFeature: "tnum"
  titleSmall:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "14sp"
    fontWeight: 500
    lineHeight: "20sp"
    letterSpacing: "0.1sp"
    fontFeature: "tnum"
  bodyLarge:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "15sp"
    fontWeight: 400
    lineHeight: "22sp"
    letterSpacing: "0.1sp"
    fontFeature: "tnum"
  bodyMedium:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "13sp"
    fontWeight: 400
    lineHeight: "19sp"
    letterSpacing: "0.15sp"
    fontFeature: "tnum"
  bodySmall:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "12sp"
    fontWeight: 400
    lineHeight: "17sp"
    letterSpacing: "0.2sp"
    fontFeature: "tnum"
  labelLarge:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "13sp"
    fontWeight: 600
    lineHeight: "18sp"
    letterSpacing: "0.1sp"
    fontFeature: "tnum"
  labelMedium:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "12sp"
    fontWeight: 500
    lineHeight: "16sp"
    letterSpacing: "0.2sp"
    fontFeature: "tnum"
  labelSmall:
    fontFamily: "Roboto, Noto Sans Myanmar, Noto Sans SC, sans-serif"
    fontSize: "11sp"
    fontWeight: 500
    lineHeight: "15sp"
    letterSpacing: "0.25sp"
    fontFeature: "tnum"
  codeMono:
    fontFamily: "Roboto Mono, monospace"
    fontSize: "13sp"
    fontWeight: 600
    lineHeight: "18sp"
    letterSpacing: "0.1sp"
    fontFeature: "tnum"
rounded:
  extraSmall: "8dp"
  small: "10dp"
  medium: "14dp"
  large: "16dp"
  extraLarge: "24dp"
  pill: "9999dp"
spacing:
  xs: "4dp"
  sm: "8dp"
  md: "10dp"
  lg: "12dp"
  xl: "16dp"
  2xl: "18dp"
  3xl: "20dp"
  4xl: "24dp"
  5xl: "28dp"
components:
  button-primary:
    backgroundColor: "{colors.jade-signal}"
    textColor: "{colors.jade-ink-deep}"
    typography: "{typography.labelLarge}"
    rounded: "{rounded.pill}"
    height: "48dp"
    padding: "0dp 24dp"
  button-tonal:
    backgroundColor: "{colors.control-slate}"
    textColor: "{colors.chalk-ink}"
    typography: "{typography.labelLarge}"
    rounded: "{rounded.pill}"
    height: "48dp"
    padding: "0dp 14dp"
  button-tonal-active:
    backgroundColor: "{colors.jade-chamber}"
    textColor: "{colors.jade-mist}"
    typography: "{typography.labelLarge}"
    rounded: "{rounded.pill}"
    height: "48dp"
    padding: "0dp 14dp"
  button-priority-top:
    backgroundColor: "{colors.amber-chamber}"
    textColor: "{colors.amber-glow}"
    typography: "{typography.labelLarge}"
    rounded: "{rounded.pill}"
    height: "48dp"
    padding: "0dp 12dp"
  chip-filter:
    backgroundColor: "{colors.cue-slate}"
    textColor: "{colors.chalk-ink}"
    typography: "{typography.labelLarge}"
    rounded: "{rounded.extraSmall}"
    height: "48dp"
    padding: "0dp 16dp"
  chip-filter-selected:
    backgroundColor: "{colors.jade-signal}"
    textColor: "{colors.jade-ink-deep}"
    typography: "{typography.labelLarge}"
    rounded: "{rounded.extraSmall}"
    height: "48dp"
    padding: "0dp 16dp"
  input-search-pill:
    backgroundColor: "{colors.cue-slate}"
    textColor: "{colors.chalk-ink}"
    typography: "{typography.bodyMedium}"
    rounded: "{rounded.pill}"
    height: "52dp"
    padding: "0dp 16dp"
  song-cue-row:
    backgroundColor: "{colors.cue-slate}"
    textColor: "{colors.chalk-ink}"
    typography: "{typography.titleMedium}"
    rounded: "{rounded.medium}"
    padding: "10dp 14dp"
  nav-rail:
    backgroundColor: "{colors.rail-slate}"
    textColor: "{colors.muted-pewter}"
    typography: "{typography.labelMedium}"
    width: "80dp"
  side-pane-queue:
    backgroundColor: "{colors.rail-slate}"
    textColor: "{colors.chalk-ink}"
    width: "348dp"
    padding: "20dp"
  room-cue-bar:
    backgroundColor: "{colors.cue-slate}"
    textColor: "{colors.chalk-ink}"
    padding: "14dp 24dp"
---

# Design System: SingFree

## Overview
**Creative North Star: "The Mastering-Studio Cue Sheet"**

SingFree treats a shared karaoke-room Android tablet as a calm mastering-studio cue sheet and dim-room monitor controller rather than a neon arcade kiosk. Built dark-first on matte acoustic charcoal and stepped slate surfaces, the interface keeps ambient luminance low so a tabletop terminal never glares across a darkened lounge while remaining legible at arm's length when passed mid-conversation.

Visual discipline rests on a 95% neutral surface budget paired with strict modular alignment across 5-digit song codes, multi-script titles (Myanmar Unicode, English, Chinese, and regional scripts), queue order indices, and multi-tier food and drink prices. Color acts strictly as an operational signal: a single crisp jade-teal marks active playback, vocal accompaniment state, and primary commit actions, while warm amber marks priority top-of-queue pins and chef specials. The system explicitly refuses glossy purple or magenta gradients, backlit neon blooms, dense poster tile grids, decorative kickers, and modal confirmation traps.

**Key Characteristics:**
- Low-glare dark-first acoustic charcoal and stepped slate surfaces (`95%` neutral viewport budget) with a complete daylight alabaster counterpart.
- Dual-signal semantic accents: Jade Signal for active playback, vocal channel state, and primary commits; Amber Priority for top-of-queue pins and promotional tiers.
- Tabular numeric discipline (`tnum` OpenType feature + monospace code columns) aligning 5-digit song codes, `MM:SS` durations, semitone key shifts, and MMK prices.
- Zero-shadow tonal elevation articulated through Material 3 surface containers and `1dp` hairline dividers.
- Adaptive Material 3 console topology scaling from a three-zone landscape tablet desk (`NavigationRail` + primary workspace + `348dp` contextual queue/bill pane + bottom `RoomCueBar`) to a single-pane phone layout (`NavigationBar` + compact cue dock + bottom sheets).
- Forgiving tabletop touch ergonomics enforcing `48×48dp` minimum targets with `8dp` minimum separation across every control.

## Colors
A low-luminance acoustic charcoal and slate palette punctuated only by a crisp jade playback signal and a warm amber priority lamp, paired with a high-contrast alabaster light scheme for sunlit lounges and daytime staff checks.

### Primary
- **Jade Signal** (`#2DD4BF`): Active playback progress bar, live status indicator dot, selected primary filter chips, favorite heart state, and primary commit buttons (`Skip`, `Send Order`, `Connect Server`, `Queue All Saved`) in Dark mode.
- **Jade Ink Deep** (`#05201D`): High-contrast dark label and icon ink over `Jade Signal` fills.
- **Jade Chamber** (`#123934`): Deep teal tonal container for active `Vocal: INST` state, queued `+1` song pills, selected menu tier buttons, room badge (`R-07`), and the currently playing song row (`55%` alpha).
- **Jade Mist** (`#A7F3D0`): Crisp mint foreground ink inside `Jade Chamber` containers.
- **Deep Teal Signal** (`#0F766E`): Daylight Primary accent replacing `Jade Signal` in the Light color scheme for WCAG AA contrast against alabaster and white surfaces.
- **Mint Chamber** (`#CCFBF1`): Soft teal tonal container for active badges, playing states, and secondary selected chips in the Light color scheme.

### Secondary
- **Steel Secondary** (`#94A3B8`): Cool slate supporting accent for secondary indicators in Dark mode.
- **Steel Chamber** (`#232B36`): Subdued slate container for secondary Material 3 selection indicators in Dark mode.
- **Steel Mist** (`#DCE3EC`): Legible foreground ink paired with `Steel Chamber`.
- **Slate Secondary Light** (`#475569`): Supporting cool slate accent in the Light color scheme.

### Tertiary
- **Amber Priority** (`#F59E0B`): Priority queue index (`01`), priority subtitle tag, paused playback indicator lamp, Today's Special discount callouts, and `38%`-alpha border stroke around Songbook `Top` buttons in Dark mode.
- **Amber Ink Deep** (`#241500`): Dark espresso ink over solid `Amber Priority` controls.
- **Amber Chamber** (`#3B2607`): Warm dark amber tonal fill for Songbook `Top` priority queue pills.
- **Amber Glow** (`#FDE68A`): Warm luminous foreground label for `Amber Chamber` in Dark mode and tonal tertiary container fill in Light mode.
- **Burnt Amber Priority** (`#92400E`): High-contrast amber accent for priority indicators and special callouts in the Light color scheme.

### Neutral
- **Obsidian Well** (`#0D0F11`): Deepest recessed surface (`surfaceContainerLowest`) framing the `16:9` silent MV video preview stage.
- **Charcoal Canvas** (`#111315`): Primary workspace background and compact top app bar ground in Dark mode.
- **Studio Surface** (`#14171B`): Base Material 3 surface role in Dark mode.
- **Rail Slate** (`#161A1E`): Structural navigation and drawer surface (`surfaceContainerLow`) used on `NavigationRail`, `NavigationBar`, the persistent `348dp` right side pane, and `ModalBottomSheet` containers.
- **Cue Slate** (`#1A1E24`): Default card and bar surface (`surfaceContainer`) for song cue rows, artist cards, food and drink cards, lighting zone cards, queue items, search pills, unselected chips, and the bottom Room Cue Bar.
- **Variant Slate** (`#222830`): Supporting `surfaceVariant` tone in Dark mode.
- **Control Slate** (`#21262E`): Elevated interactive control surface (`surfaceContainerHigh`) for resting `+ Queue` tonal buttons, menu tier pills, pitch stepper capsules, numeric keypad buttons, artist avatar circles, and progress bar tracks.
- **Peak Slate** (`#29303A`): Highest tonal container (`surfaceContainerHighest`) reserved for pressed/elevated Material 3 internal states.
- **Slate Hairline** (`#252B34`): Subtle `1dp` structural divider (`outlineVariant`) separating the navigation rail, workspace, right queue pane, table header rule, and summary cards.
- **Slate Border** (`#3A4350`): Stronger `outline` stroke for unfocused form text fields in Room Settings.
- **Muted Pewter** (`#A5B0BE`): Secondary metadata text (`onSurfaceVariant`) for artist names, song durations, abbreviations, column headers, and resting icons.
- **Chalk Ink** (`#F3F4F6`): Primary reading ink (`onSurface` / `onBackground`) calibrated just below pure white to eliminate halation in dark rooms.
- **Coral Fault** (`#F87171`) & **Coral Chamber** (`#451217`): Semantic error and muted-audio alert tones in Dark mode (paired with **Crimson Fault** `#B91C1C` in Light mode).
- **Alabaster Sheet** (`#F5F7F8`), **Paper Surface** (`#FFFFFF`), **Mist Rail** (`#EFF2F5`), **Ash Card** (`#E8ECEF`), **Ash Control** (`#DFE4E9`), **Ash Hairline** (`#CFD6DF`), **Graphite Muted** (`#46505D`), and **Slate Ink** (`#11151A`): Complete Light-scheme neutral ramp preserving the exact tonal hierarchy in bright environments.

### Named Rules
**The 95% Acoustic Slate Rule.** Neutral charcoal and slate surfaces must occupy at least 95% of every screen so the tablet stays restful in a dark room; chromatic fills are restricted to active playback, selected filter chips, priority `Top` triggers, and single primary commit buttons.

**The Dual-Signal Cue Rule.** Jade (`#2DD4BF` dark / `#0F766E` light) exclusively communicates active playback, active filter selection, and primary forward actions, whereas Amber (`#F59E0B` dark / `#92400E` light) exclusively communicates queue priority (`Top`, priority `01`), paused standby, and Today's Specials—never swap or blend the two roles.

**The Zero-Neon Rule.** Decorative gradients, glowing drop shadows, and saturated purple or magenta backgrounds are banned across all chrome; in the Room Lighting surface, ambient RGB wash colors remain strictly confined inside `18dp` circular swatch dots.

## Typography
**Display / Body / Label-Mono Fonts:** Android's native geometric-humanist system stack (`Roboto` with automatic `Noto Sans Myanmar` and `Noto Sans SC` script fallback via `FontFamily.SansSerif`) handles all headings, multi-script song titles, and controls, paired with `Roboto Mono` (`FontFamily.Monospace`) for 5-digit song codes, two-digit queue positions, pitch semitone readouts, keypad digits, and EQ frequencies. All sizes are declared in scalable `sp` units and enable OpenType tabular numerals (`tnum`).

### Hierarchy
- **Headline Medium** (SemiBold 600, `26sp` size, `34sp` line-height, `-0.4sp` tracking, `tnum`): Top-level workspace titles on expanded tablets (`Songbook`, `Artists`, `Food & Drink`, `Room Lighting`, `Room Settings`) and the live `# 10482` readout in the numeric keypad sheet.
- **Headline Small** (SemiBold 600, `22sp` size, `28sp` line-height, `-0.2sp` tracking, `tnum`): Reserved secondary section headers when a compact display step is required below `26sp`.
- **Title Large** (SemiBold 600, `19sp` size, `26sp` line-height, `-0.1sp` tracking, `tnum`): Persistent right side-pane headers (`Up Next`, `History`, `Order Tray & Bill`) and modal bottom sheet titles (`Room Audio & 5-Band EQ Mixer`, `Direct Song Number Keypad`, `Handwriting Pad`).
- **Title Medium** (SemiBold 600, `16sp` size, `23sp` line-height, `0sp` tracking, `tnum`): Primary song titles in `SongCueRow`, artist names, menu item titles, lighting zone titles, compact top bar titles, open room bill totals (`27,500 MMK`), and keypad buttons.
- **Title Small** (Medium 500, `14sp` size, `20sp` line-height, `0.1sp` tracking, `tnum`): Compact queue item titles, order tray item titles, compact phone cue bar track title, and mixer subgroup headings.
- **Body Large** (Regular 400, `15sp` size, `22sp` line-height, `0.1sp` tracking, `tnum`): Primary form input text and comfortable prose reading role.
- **Body Medium** (Regular 400, `13sp` size, `19sp` line-height, `0.15sp` tracking, `tnum`): Tablet artist column values, search placeholders, and empty-state guidance copy.
- **Body Small** (Regular 400, `12sp` size, `17sp` line-height, `0.2sp` tracking, `tnum`): Secondary metadata subtitles combining album, initial abbreviation, and duration (`Studio Acoustic Anthology · MRM · 04:18`), menu item descriptions, lighting output percentages, and room server status notes.
- **Label Large** (SemiBold 600, `13sp` size, `18sp` line-height, `0.1sp` tracking, `tnum`): All button labels, filter chips, menu price-tier pills, room badge (`R-07`), and lighting swatch labels.
- **Label Medium** (Medium 500, `12sp` size, `16sp` line-height, `0.2sp` tracking, `tnum`): Songbook table column headers (`Code`, `Track & Album`, `Artist`), queue connection status (`3 queued · Demo`), Today's Special tags, and navigation labels.
- **Label Small** (Medium 500, `11sp` size, `15sp` line-height, `0.25sp` tracking, `tnum`): Compact phone room badge and submitted order status tags (`Served`).
- **Code / Meter Mono** (`Roboto Mono` SemiBold 600, `13sp` size, `18sp` line-height, `0.1sp` tracking, `tnum`): 5-digit song codes (`10482`), zero-padded queue numbers (`01`, `02`), `Key 0` semitone readouts, A–Z initial chips, and `60 Hz` / `0 dB` equalizer readouts.

### Named Rules
**The Tabular Cue Alignment Rule.** Every typography role carries `fontFeatureSettings = "tnum"` and fixed-width numeric columns (`68dp` song code, `32dp` queue index, `60dp` EQ frequency, `52dp` dB gain) pair `tnum` with monospace glyphs so numbers never jitter as timers tick or prices stack.

**The Multi-Script Headroom Rule.** Line heights maintain at least `1.30×` to `1.44×` vertical clearance (`23sp` on `16sp` titles, `17sp` on `12sp` metadata) with explicit `maxLines` ellipsis overflow guards so tall Myanmar Unicode vowel diacritics and stacked consonants never clip.

## Layout
SingFree uses an adaptive Material 3 console layout driven by Android window width (`screenWidthDp`) while honoring edge-to-edge system bars and keyboard insets (`WindowInsets.safeDrawing` + `imePadding()`):

- **Expanded Tabletop Tablet (`>= 840dp`):** Three-zone studio console without a top app bar. A full-height left `NavigationRail` (`80dp` nominal width, `surfaceContainerLow`) sits beside a `1dp` `VerticalDivider`, a fluid primary workspace (`28dp` horizontal padding, `18dp` vertical padding), a second `1dp` `VerticalDivider`, and a persistent `348dp` contextual side pane (`20dp` padding) showing `UpNextQueueSidePane` across music/lighting/room views and `OrderTrayAndInvoiceSidePane` on `Food & Drink`. A full-width `ExpandedRoomCueBar` (`24dp` horizontal, `14dp` vertical padding) docks across the bottom of the main + side-pane column.
- **Medium Tablet / Foldable (`600dp–839dp`):** Retains the left `NavigationRail` and `1dp` `VerticalDivider`, mounts `CompactRoomTopBar` at top for one-tap modal access to the queue/bill count pill, and docks `CompactPhoneCueBar` along the bottom.
- **Compact Phone (`< 600dp`):** Single-pane workspace (`16dp` horizontal, `18dp` vertical padding) framed by `CompactRoomTopBar` above and a stacked `CompactPhoneCueBar` + 5-item `NavigationBar` below. Tapping the top-bar queue/receipt count button opens the queue or order tray inside a `520dp`-high `ModalBottomSheet`.
- **Tabular Songbook Columns (Expanded):** Header and rows align on four fixed/fluid tracks: `68dp` (`Code`), `1f` (`Track & Album` with `12dp` trailing gutter), `148dp` (`Artist` with `8dp` trailing gutter), and `284dp` right-aligned action cluster (`8dp` inter-button spacing).
- **Adaptive Artist Grid:** `LazyVerticalGrid` with `GridCells.Adaptive(minSize = 240.dp)`, `10dp` row and column spacing, and `76dp` minimum card height.
- **Spacing Rhythm & Touch Floor:** Vertical list stacks use `8dp` (`Songbook`, `Up Next` queue, `Order Tray`), `10dp` (`Food & Drink` cards, `Artists` grid, numeric keypad), and `16dp` (`Room Lighting` and `Room Settings` sections). Every interactive control enforces at least `48×48dp` touch bounds with `>= 8dp` gap between neighbors.

## Elevation & Depth
SingFree uses a strictly flat, zero-shadow tonal elevation model (`0dp` shadow elevation across all workspace cards, navigation rails, side panes, and transport bars). In a dimly lit lounge, dark drop shadows muddy adjacent cards, while glowing shadows violate the mastering-studio aesthetic; depth comes exclusively from stepped Material 3 surface luminance and `1dp` hairline borders.

- **Tonal Surface Step Ladder (Dark Default / Light Counterpart):**
  1. **Recessed Media Well:** `Obsidian Well` (`#0D0F11`) / `Paper Surface` (`#FFFFFF`) — `16:9` MV video preview frame.
  2. **Workspace Ground:** `Charcoal Canvas` (`#111315`) / `Alabaster Sheet` (`#F5F7F8`) — Primary scrolling canvas and compact top bar.
  3. **Structural Console Chrome:** `Rail Slate` (`#161A1E`) / `Mist Rail` (`#EFF2F5`) — `NavigationRail`, `NavigationBar`, `348dp` right side pane, and `ModalBottomSheet` drawers.
  4. **Resting Cue Cards & Transport Dock:** `Cue Slate` (`#1A1E24`) / `Ash Card` (`#E8ECEF`) — Song rows, menu cards, lighting zone cards, queue cards, search inputs, resting filter chips, and the bottom Room Cue Bar.
  5. **Interactive Nested Controls:** `Control Slate` (`#21262E`) / `Ash Control` (`#DFE4E9`) — Nested `+ Queue` pills, menu size-tier buttons, `Key -/+` stepper capsule, keypad keys, artist avatar circles, and progress tracks.

- **Shadow Vocabulary:**
  - **Workspace Surfaces (`none`):** Explicit `0dp` shadow elevation (`box-shadow: none`) across all cards, bars, chips, and inputs.
  - **Modal Scrim (`rgba(0, 0, 0, 0.52)` backdrop):** Material 3 `ModalBottomSheet` dim scrim isolating temporary mixer, keypad, handwriting, MV preview, and mobile queue sheets above the console.

### Named Rules
**The Hairline Boundary Rule.** Adjacent structural panes (`NavigationRail`, primary canvas, `348dp` side pane) and framed summary containers (open room bill footer, pitch stepper capsule, keypad code display, MV preview stage) separate via `1dp` `Slate Hairline` (`#252B34` dark / `#CFD6DF` light) strokes rather than drop shadows.

## Shapes
Corner geometry follows a crisp progressive Material 3 scale (`SingFreeShapes`) that distinguishes structural data cards from tactile pill triggers:

- **Filter & Tag Corners (`8dp` `extraSmall`):** Script filter chips, category filter chips, handwriting suggestion chips, and compact metadata tags.
- **Badge & Receipt Corners (`10dp` `small`):** Room identifier badge (`R-07`) in the `NavigationRail` header and submitted room order receipt cards.
- **Cue Card Corners (`14dp` `medium`):** Primary container shape across `SongCueRow`, artist directory cards, `Food & Drink` menu cards, lighting zone dimmer cards, `Up Next` queue cards, open room bill cards, and `Room Settings` configuration cards.
- **Stage & Canvas Corners (`16dp` `large`):** `16:9` MV preview viewport and `220dp`-high handwriting stroke canvas.
- **Bottom Sheet Corners (`24dp` `extraLarge`):** Top leading and trailing corners of all `ModalBottomSheet` drawers.
- **Tactile Capsules (`9999dp` `CircleShape` pill):** Song and menu search bars (`52dp` min height), primary and tonal action buttons, `Key -/+` pitch stepper capsule, ambient RGB swatch pills, `44dp` artist icon discs, and `10dp` playback status dots.

## Components

### Primary & Tonal Action Buttons
Clean pill-shaped triggers sized for effortless arm's-length tabletop taps without visual bulk.
- **Shape & Sizing:** Full capsule (`9999dp` pill), `48dp` minimum height (`50dp` on full-width `Send Order`, `54dp` on numeric keypad buttons), `14dp–24dp` horizontal padding (`48×48dp` square/circle for `IconButton` and `FilledTonalIconButton`).
- **Color Roles:** Primary commit actions (`Skip`, `Send Order`, `Queue All Saved`, `Import .db3`, `Connect Server`) use `Jade Signal` (`#2DD4BF`) fill with `Jade Ink Deep` (`#05201D`). Resting secondary actions (`+ Queue`, `EQ · 72%`, unselected menu price tiers, keypad keys) use `Control Slate` (`#21262E`) fill with `Chalk Ink` (`#F3F4F6`). Active/queued tonal states (`+1`, `Vocal: INST`, `Playing`, in-cart menu tiers) shift to `Jade Chamber` (`#123934`) fill with `Jade Mist` (`#A7F3D0`).
- **States:** Hover/focus adds Material 3 state-layer overlay (`8%–12%` foreground tint) and visible focus ring; pressed (`active`) deepens state layer (`12%`) without shifting layout bounds; disabled (`Staff Notified` after bill request, `Undo` with zero strokes) lowers container and label opacity per Material 3 disabled tokens; muted audio icon shifts tint to `Coral Fault` (`#F87171`).

### Priority Top Cue Button
A distinct warm-amber pill reserved exclusively for pinning a song directly to position `01` of the room queue.
- **Shape & Sizing:** Full capsule (`9999dp` pill), `48dp` minimum height, `12dp` horizontal padding.
- **Color Roles:** `Amber Chamber` (`#3B2607`) container fill, `Amber Glow` (`#FDE68A`) label text (`Label Large`), and a `1dp` `Amber Priority` (`#F59E0B` at `38%` alpha) border stroke so priority insertion is unmistakable next to neutral `+ Queue` buttons.
- **States:** Hover, focus, and pressed states apply warm amber Material 3 state layers while preserving the `1dp` border perimeter.

### Filter & Script Chips
Two-row horizontal scrollable filter strips keeping multi-script catalog slicing one tap away in the first viewport.
- **Shape & Sizing:** Gently rounded rectangles (`8dp` `extraSmall`), `48dp` minimum height (`48dp` minimum width on single-letter A–Z monospace chips), `8dp` horizontal gap between chips.
- **Color Roles:** Unselected chips sit on `Cue Slate` (`#1A1E24`) with `1dp` `Slate Hairline` outline and `Chalk Ink` text. Primary mutually exclusive filter bars (script selector, artist category, menu category, lighting scenes) fill selected chips with `Jade Signal` (`#2DD4BF`) and `Jade Ink Deep` (`#05201D`). Secondary category and UI-language toggles fill selected chips with `Jade Chamber` (`#123934`) and `Jade Mist` (`#A7F3D0`).
- **States:** Selected state swaps fill and ink immediately without layout shift; active artist filter surfaces as a dismissible `AssistChip` with trailing `16dp` close icon.

### Pill Search Inputs & Outlined Form Fields
Low-glare recessed search capsules and structured room-configuration fields.
- **Shape & Sizing:** Search bars (`SongSearchField` and menu search) use full `9999dp` pill shape at `52dp` minimum height with `18dp–24dp` leading search icon and `48×48dp` trailing clear `IconButton` when non-empty. Room Settings server configuration fields (`Room Code`, `WebSocket Endpoint`, `Optional MV Preview Stream Base URL`) use standard Material 3 `OutlinedTextField` geometry in responsive multi-column rows.
- **Color Roles:** Search pills fill both focused and unfocused states with `Cue Slate` (`#1A1E24`), transitioning border stroke from `1dp` `Slate Hairline` (`#252B34`) unfocused to `2dp` `Jade Signal` (`#2DD4BF`) focused, with `Muted Pewter` (`#A5B0BE`) placeholder copy.

### Song Cue Row (Signature Component)
A mastering-sheet catalog row aligning numeric song codes, multi-script titles, artist credits, and immediate one-tap queue controls.
- **Shape & Sizing:** `14dp` (`medium`) rounded surface card with `14dp` horizontal and `10dp` vertical padding on expanded tablets (`14dp` horizontal, `12dp` vertical stacked two-row layout on compact phones) and `8dp` vertical spacing between rows.
- **Color Roles:** Resting rows use `Cue Slate` (`#1A1E24`) with no border, monospace `Muted Pewter` 5-digit code (`68dp` width), `Chalk Ink` `Title Medium` song title, and `Muted Pewter` `Body Small` subtitle (`album · abbr · duration`).
- **States:** **Now Playing (`active`)** tints the card with `Jade Chamber` at `55%` alpha, adds a `1dp` `Jade Signal` border at `50%` alpha, shifts the 5-digit monospace code to `Jade Signal`, and replaces `+ Queue` / `Top` with a `Jade Chamber` `Playing` pill carrying a `16dp` equalizer icon. **Queued** shifts `+ Queue` to a `Jade Chamber` `+1` pill. **Favorited** fills the heart icon in `Jade Signal`.

### Adaptive Navigation Chrome
Size-matched Material 3 navigation keeping all five room domains (`Songs`, `Artists`, `Service` / `Food & Drink`, `Lights`, `Room`) reachable in one tap with live badge counts.
- **Shape & Sizing:** `NavigationRail` on `>= 600dp` widths (`Rail Slate` `#161A1E`, `10dp`-rounded `Jade Chamber` room badge header at top, `8dp` item spacing, `48×48dp` theme toggle pinned at bottom, `1dp` `Slate Hairline` right divider); `NavigationBar` on `< 600dp` widths paired with `CompactRoomTopBar`.
- **Color Roles & States:** Active destination uses Material 3 pill indicator with high-contrast icon and `Label Medium` caption; `Songs` and `Service` icons mount live Material 3 `Badge` counters when tracks are queued or items sit in the order tray. Destination changes crossfade in `180ms` (`0ms` when system Reduce Motion is enabled).

### Room Cue Bar (Signature Component)
An always-docked studio transport and vocal/pitch console spanning the bottom of the workspace so guests never open a full-screen player to flip accompaniment or key.
- **Shape & Sizing:** Full-width `Cue Slate` (`#1A1E24`) bar topped by a `3dp` (`2dp` on phone) edge-to-edge `LinearProgressIndicator`. `ExpandedRoomCueBar` (`24dp × 14dp` padding) houses a `10dp` status lamp, live track title and `#code · artist · elapsed / duration` readout on the left, and `48dp`-high inline controls on the right: `Vocal: ORIG/INST` tonal toggle, bordered `CircleShape` `Key - / Key 0 / +` monospace stepper capsule (`56dp` min reset button), `EQ · %` mixer trigger, mute, replay, play/pause, and primary `Skip` pill. `CompactPhoneCueBar` (`12dp × 8dp` padding) condenses to title, `INST · Key 0 · Tap for EQ & mixer` jade status line, and `48×48dp` mic, play/pause, and skip icons.
- **States:** Playing lights the `10dp` lamp in `Jade Signal`; paused shifts the lamp to `Amber Priority`; non-zero pitch shift tints `Key +2` monospace text in `Jade Signal` (tapping resets to `0`); instrumental vocal mode shifts the vocal button to `Jade Chamber`; mute tints the speaker icon in `Coral Fault`.

### Contextual Side Pane & Room Bill Dock
A persistent `348dp` right-hand studio ledger on landscape tablets (`520dp` modal bottom sheet on phones) uniting live queue management with real-time hospitality billing.
- **Shape & Sizing:** `348dp` fixed width (`Rail Slate` `#161A1E`, `20dp` padding) separated from the main workspace by a `1dp` `Slate Hairline` vertical divider, with `8dp` vertical list spacing and a pinned `14dp`-rounded room-bill summary footer bordered in `1dp` `Slate Hairline`.
- **Color Roles & States:** Queue cards (`Cue Slate` `#1A1E24`) lead with a `32dp` bold monospace position (`01` in `Amber Priority` when pinned to top, `Jade Signal` for standard order) and `48×48dp` promote-up and remove buttons. Switching to `Food & Drink` swaps the pane seamlessly to `OrderTrayAndInvoiceSidePane` with `- / qty / +` `48×48dp` steppers, submitted order receipts, a `50dp`-high primary `Send Order · MMK` button, and a `Request Bill` -> `Staff Notified` disabled-state guard.

### Touch Input & Preview Bottom Sheets
Focused `ModalBottomSheet` drawers (`Rail Slate` `#161A1E`, `24dp` top radius, `24dp` horizontal padding) for specialized room interactions that dismiss cleanly via swipe, tap-outside, or system Back:
- **Audio & 5-Band EQ Mixer (`AudioMixerBottomSheet`):** Full 4-channel vocal selector (`Original`, `Instrumental`, `Left Channel`, `Right Channel`), `-1 / 0 / +1` semitone controls, master and mic `Slider`s (`0–100%`), localized EQ preset chips, and five monospace frequency sliders (`60 Hz` to `14 kHz`, `-12` to `+12 dB`).
- **Direct Song Number Keypad (`SongNumberKeypadSheet`):** `14dp`-rounded live `# _ _ _ _ _` monospace display (`Headline Medium` in `Jade Signal`) showing instant song match with inline `Queue` and `Top` triggers above a `3×4` grid of `54dp`-high monospace keys.
- **Handwriting Search Pad (`HandwritingSearchSheet`):** Scrollable `48dp`-high multi-script `SuggestionChip` strip above a `220dp`-high `16dp`-rounded stroke canvas drawing `8px` round-capped `Jade Signal` ink paths.
- **Silent MV Preview (`VideoPreviewSheet`):** `16:9` `16dp`-rounded `Obsidian Well` (`#0D0F11`) stage bordered in `1dp` `Slate Hairline` streaming silent looping MP4 preview frames when connected (or dual-track audio metadata offline) with `Add to Queue` and `Pin to Top` actions.

## Do's and Don'ts

### Do:
- **Do** keep neutral charcoal and slate surfaces (`#111315`, `#161A1E`, `#1A1E24`, `#21262E`) across at least 95% of every screen so the tablet never glares in a darkened KTV room.
- **Do** reserve `Jade Signal` (`#2DD4BF` dark / `#0F766E` light) strictly for active playback, active primary filter selection, and primary forward commit actions, and reserve `Amber Priority` (`#F59E0B` dark / `#92400E` light) strictly for priority top-of-queue cues, paused lamps, and Today's Specials.
- **Do** enforce `fontFeatureSettings = "tnum"` on every typography style and pair 5-digit song codes, two-digit queue indices, pitch shifts, and EQ band values with `FontFamily.Monospace` inside fixed-width columns.
- **Do** size every interactive button, chip, icon trigger, and stepper to at least `48×48dp` with `>= 8dp` spacing between adjacent touch targets.
- **Do** adapt navigation by window width: `NavigationBar` + modal queue/tray sheet below `600dp`, `NavigationRail` at `600dp+`, and the persistent `348dp` contextual side pane + `ExpandedRoomCueBar` at `840dp+`.
- **Do** articulate depth exclusively with stepped Material 3 surface containers and `1dp` `Slate Hairline` (`#252B34` / `#CFD6DF`) borders and dividers, and honor system `ANIMATOR_DURATION_SCALE` (`0ms` cut when animations are disabled).

### Don't:
- **Don't** apply neon purple gradients, backlit color glows, or drop shadows to cards, navigation rails, or transport bars, or let ambient lighting RGB swatch colors bleed onto container backgrounds.
- **Don't** insert uppercase eyebrow kickers above screen titles or modal headers; lead directly with the `Headline Medium` (`26sp`) or `Title Large` (`19sp`) heading.
- **Don't** bury one-tap room actions (`+ Queue`, `Top`, `Vocal: ORIG/INST`, `Key -/+`, `Skip`, menu size-tier add) inside nested confirmation dialogs or full-screen modal players.
- **Don't** hardcode fixed pixel (`px`) font sizes or tight single-line heights (`< 1.3×`) that clip Myanmar Unicode stacked diacritics or break at `1.3×` Android system font scale.
- **Don't** introduce ad-hoc corner radii outside the `8dp / 10dp / 14dp / 16dp / 24dp / 9999dp` `SingFreeShapes` and capsule vocabulary.
