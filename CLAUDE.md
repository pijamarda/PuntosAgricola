# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

PuntosAgricola is an Android application for calculating and tracking scores for the board game Agricola. Originally a legacy app targeting Android API 4 (2009), it has been modernized to work with current Android development tools.

**Package**: `com.zeneke`
**Current Target SDK**: Android API 34 (minSdkVersion 21, targetSdkVersion 34)
**Language**: Java
**Build System**: Gradle (Kotlin DSL)
**Migration Status**: Phase 1.5 Complete (Minimal Viable Migration + UI/UX Improvements)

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
   - **Save functionality**: "SAVE POINTS" button immediately persists score to file storage

2. **PuntosCartas** - Card scoring calculator
   - Launched from main activity via startActivityForResult
   - Calculates points from improvement cards (hogar, cocina, pozo, hornoPiedra, hornoAdobe, ebanisteria, alfareria, cesteria)
   - Uses SeekBars for material counting (wood/maderas, adobe/adobes, reeds/juncos)
   - Returns calculated points back to main activity

3. **FrameRanking** - Ranking display
   - Displays saved game scores in a dynamically generated list with modern dark theme
   - Reads from the static PuntosAgricola.ranking instance
   - **Color scheme**: Dark gray background (#2D2D2D, #212121) with green accents (#4CAF50), gold rank numbers (#FFC107), and light gray text (#E0E0E0)
   - Provides navigation to ResumenPuntos activity
   - **RESET button**: Red button with confirmation dialog to clear all saved rankings

4. **ResumenPuntos** - Detailed score summary
   - Shows detailed breakdown of up to 5 top scores in a scrollable table
   - Displays all scoring categories for comparison
   - **ScrollView enabled**: Full table navigation with dark theme matching FrameRanking
   - Shows: campos, pastos, cereales, hortalizas, ovejas, jabalis, vacas, libres, establos, habitaciones, personas, cartas, mendigos, and total points

### Data Model

**PuntosAgricolaScore** - Score management system
- Contains nested inner class `PuntuacionesAgricola` representing individual game scores
- Maintains array of up to 100 scores (MAXSCORES constant)
- Implements insertion sort for score ranking (highest score first)
- Provides getter methods for all score components
- **File format**: 15 lines per score (name + 13 score components + total points)
  - Line 1: Player name
  - Lines 2-14: pcampos, ppastos, pcereales, phortalizas, povejas, pjabalis, pvacas, plibres, pestablos, phabitaciones, ppersonas, pcartas, pmendigos
  - Line 15: Total puntos
- Serializes to/from plain text file format stored in internal storage

### Key Design Patterns

- **Static shared state**: `PuntosAgricola.ranking` is a public static instance shared across activities
- **File-based persistence**: Scores stored in internal storage using openFileInput/openFileOutput
- **Immediate save**: Scores are saved to file immediately upon addition (line PuntosAgricola.java:1215)
- **Intent-based data passing**: Activities communicate via Intent extras with putExtra/getExtras
- **Activity lifecycle management**: PuntosCartas uses onPause/onDestroy to handle cancellation

### Internationalization

The app supports multiple languages:
- Spanish (default): `res/values/strings.xml`
- English: `res/values-en/strings.xml`

All user-facing strings are externalized in resource files (except the RESET button which uses hardcoded "RESET" text).

### Score Calculation Logic

Score calculation in `PuntosAgricola.actualizarPuntos()`:
- Animals, crops, spaces: Direct point mapping based on button selections
- Rooms: Points depend on both quantity (numHabitaciones: 2-5) and material type (spinner selection)
  - Wood: 0 points per room
  - Adobe: 1 point per room
  - Stone: 2 points per room
- Cards: Complex calculation in PuntosCartas based on card combinations and material resources

Button states use enable/disable pattern to show current selection.

## Recent Improvements (Phase 1.5)

### Bug Fixes

1. **Fixed SAVE POINTS functionality** (PuntosAgricola.java:1215)
   - Added immediate file save after adding score to in-memory ranking
   - Scores now persist correctly between app sessions

2. **Fixed inicializarFichero() logic** (PuntosAgricola.java:1171-1192)
   - Corrected esNombre variable scoping issue
   - Moved nombre variable outside loop to preserve value between reads
   - Now correctly reads all 15 lines per score from file

3. **Fixed addScore() method** (PuntosAgricolaScore.java:57-94)
   - Corrected array shifting logic (increment numScores AFTER shifting, not before)
   - Added bounds checking (returns early if numScores >= MAXSCORES)
   - Removed confusing nuevaPos variable
   - Fixed potential ArrayIndexOutOfBoundsException

4. **Fixed ResumenPuntos visibility** (resumenpuntos.xml + ResumenPuntos.java)
   - Added ScrollView wrapper for full table navigation
   - Changed background from white to dark gray (#212121) to fix white-on-white text issue
   - Text now visible with proper contrast

### UI/UX Improvements

1. **FrameRanking (Ranking Screen)**
   - Modern dark theme with alternating row backgrounds
   - Color scheme: Dark grays (#2D2D2D, #212121), green accents (#4CAF50), gold rank numbers (#FFC107)
   - Added rank numbers (1., 2., 3., etc.) before player names
   - Increased text sizes for better readability
   - Added padding to all rows

2. **ResumenPuntos (Points Summary Screen)**
   - Added ScrollView for scrolling through complete table
   - Applied consistent dark theme matching FrameRanking
   - Green labels (#4CAF50) for category names
   - Light gray text (#E0E0E0) for data values
   - Alternating row backgrounds for readability
   - Increased MAX_CHAR_NOMBRE from 4 to 8 characters

3. **RESET Functionality** (FrameRanking.java:109-146)
   - Red button with white text for visual prominence
   - Confirmation dialog with "Yes, Delete All" and "Cancel" options
   - Clears in-memory ranking and deletes file
   - Refreshes activity to show empty state

### Data Persistence

**Enhanced file format** for complete score tracking:
```
[Player Name]
[campos]
[pastos]
[cereales]
[hortalizas]
[ovejas]
[jabalis]
[vacas]
[libres]
[establos]
[habitaciones]
[personas]
[cartas]
[mendigos]
[total puntos]
```

This format allows ResumenPuntos to display detailed breakdowns of all score components.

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
- Some hardcoded strings (e.g., RESET button text)

### Known Issues and Limitations (Phase 1.5)

Phase 1.5 includes bug fixes and UI improvements. The following are acceptable limitations:

- File I/O operations on main thread (should use coroutines or WorkManager for Phase 2)
- No modern architecture components (ViewModel, LiveData, Room database)
- Manual findViewById calls (ViewBinding recommended for Phase 2)
- Static shared state for rankings
- Hard limit of 100 scores with no overflow handling
- No input validation for player names
- Mix of XML-defined colors and programmatic color setting

These limitations don't prevent the app from functioning but should be addressed in Phase 2 modernization.

### Fixed Issues (Previously in Known Issues)

The following issues have been **resolved** in Phase 1.5:
- ~~inicializarFichero() method logic bug~~ - **FIXED**: Variable scoping corrected
- ~~addScore() array shifting bug~~ - **FIXED**: Proper bounds checking and increment order
- ~~SAVE POINTS not persisting data~~ - **FIXED**: Added immediate guardarFichero() call
- ~~ResumenPuntos not displaying data~~ - **FIXED**: Added ScrollView and fixed white-on-white visibility
- ~~File format only storing name/points~~ - **FIXED**: Now stores all 15 data points per score

### Google Play Services

The app includes Google Play Services metadata for AdMob integration. The version is defined in `res/values/integers.xml` as `google_play_services_version`.

## Testing Notes

When testing the app:
1. **Clear old data**: If upgrading from an older version, clear app data or use the RESET button, as the file format has changed from 2 lines to 15 lines per score
2. **Save Points**: Verify that scores persist after closing and reopening the app
3. **Ranking Display**: Check that scores are sorted highest to lowest
4. **Points Summary**: Verify all score components display correctly in the table
5. **Reset Function**: Confirm the RESET button clears all data and shows confirmation dialog
