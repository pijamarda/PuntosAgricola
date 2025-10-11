# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

PuntosAgricola is an Android application for calculating and tracking scores for the board game Agricola. Originally a legacy app targeting Android API 4 (2009), it has been modernized to work with current Android development tools.

**Package**: `com.zeneke`
**Current Target SDK**: Android API 34 (minSdkVersion 21, targetSdkVersion 34)
**Language**: Java
**Build System**: Gradle (Kotlin DSL)
**Migration Status**: Phase 1 Complete (Minimal Viable Migration)

## Architecture

### Activity Structure

The app follows a traditional Android Activity-based architecture with 4 main activities:

1. **PuntosAgricola** (main activity) - Main scoring interface
   - Entry point of the application
   - Handles primary score calculation with extensive button-based UI
   - Tracks game elements: animals (sheep/ovejas, boars/jabalis, cows/vacas), crops (cereals/cereales, vegetables/hortalizas), spaces (fields/campos, pastures/pastos, free spaces/libres), buildings (rooms/habitaciones, stables/establos), people (personas, beggars/mendigos), and cards (cartas)
   - Uses a Spinner for room type selection (wood/madera, adobe, stone/piedra)
   - Integrates Google AdMob ads
   - Stores persistent ranking data in internal file storage (ARCHIVO_RANKING constant)

2. **PuntosCartas** - Card scoring calculator
   - Launched from main activity via startActivityForResult
   - Calculates points from improvement cards (hogar, cocina, pozo, hornoPiedra, hornoAdobe, ebanisteria, alfareria, cesteria)
   - Uses SeekBars for material counting (wood/maderas, adobe/adobes, reeds/juncos)
   - Returns calculated points back to main activity

3. **FrameRanking** - Ranking display
   - Displays saved game scores in a dynamically generated list
   - Reads from the static PuntosAgricola.ranking instance
   - Provides navigation to ResumenPuntos activity

4. **ResumenPuntos** - Detailed score summary
   - Shows detailed breakdown of up to 5 top scores
   - Displays all scoring categories for comparison

### Data Model

**PuntosAgricolaScore** - Score management system
- Contains nested inner class `PuntuacionesAgricola` representing individual game scores
- Maintains array of up to 100 scores (MAXSCORES constant)
- Implements insertion sort for score ranking
- Provides getter methods for all score components
- Serializes to/from plain text file format (newline-separated name/points pairs)

### Key Design Patterns

- **Static shared state**: `PuntosAgricola.ranking` is a public static instance shared across activities
- **File-based persistence**: Scores stored in internal storage using openFileInput/openFileOutput
- **Intent-based data passing**: Activities communicate via Intent extras with putExtra/getExtras
- **Activity lifecycle management**: PuntosCartas uses onPause/onDestroy to handle cancellation

### Internationalization

The app supports multiple languages:
- Spanish (default): `res/values/strings.xml`
- English: `res/values-en/strings.xml`

All user-facing strings are externalized in resource files.

### Score Calculation Logic

Score calculation in `PuntosAgricola.actualizarPuntos()`:
- Animals, crops, spaces: Direct point mapping based on button selections
- Rooms: Points depend on both quantity (numHabitaciones: 2-5) and material type (spinner selection)
  - Wood: 0 points per room
  - Adobe: 1 point per room
  - Stone: 2 points per room
- Cards: Complex calculation in PuntosCartas based on card combinations and material resources

Button states use enable/disable pattern to show current selection.

## Development Notes

### Building and Running

The project now uses modern Gradle-based Android Studio structure:

```bash
# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Clean build
./gradlew clean build
```

Or use Android Studio:
- Open project in Android Studio
- Wait for Gradle sync
- Click Run or Shift+F10

### Code Style

The codebase exhibits characteristics of early Android development:
- Manual findViewById calls without view binding
- Anonymous inner classes for click listeners
- No dependency injection
- Direct file I/O on main thread (should use background threads)
- Hardcoded UI dimensions and layouts

### Known Issues and Limitations (Phase 1)

Phase 1 migration focused on getting the code running on modern Android. The following are acceptable limitations for Phase 1:

- File I/O operations on main thread (should use coroutines or WorkManager for Phase 2)
- No modern architecture components (ViewModel, LiveData, Room database)
- Manual findViewById calls (ViewBinding recommended for Phase 2)
- Static shared state for rankings
- inicializarFichero() method in PuntosAgricola has logic bug at line 1184: esNombre variable handling is broken
- Hard limit of 100 scores with no overflow handling
- No input validation for player names
- Basic UI without Material Design 3 components

These limitations don't prevent the app from functioning but should be addressed in Phase 2 modernization.

### Google Play Services

The app includes Google Play Services metadata for AdMob integration. The version is defined in `res/values/integers.xml` as `google_play_services_version`.
