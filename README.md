# Puntos Agricola - Score Calculator for Agricola Board Game

An Android application for calculating and tracking scores for the Agricola board game.

## Project Status

This is a modernized version of legacy Android code (originally targeting Android API 4 from 2009). The code has been migrated to work with modern Android development tools and APIs.

**Migration**: Android API 4 → Android API 34 (Android 14)

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- JDK 8 or later
- Android SDK with:
  - Min SDK: API 21 (Android 5.0)
  - Target SDK: API 34 (Android 14)
  - Compile SDK: API 34

## Building the Project

### Using Android Studio (Recommended)

1. Open Android Studio
2. Click "Open" and select the `PuntosAgricola` folder
3. Wait for Gradle sync to complete
4. Click "Run" or press Shift+F10

### Using Command Line

```bash
# On Linux/Mac
./gradlew assembleDebug

# On Windows
gradlew.bat assembleDebug
```

The APK will be generated in: `app/build/outputs/apk/debug/app-debug.apk`

### Installing on Device

```bash
# On Linux/Mac
./gradlew installDebug

# On Windows
gradlew.bat installDebug
```

## Project Structure

```
PuntosAgricola/
├── app/
│   ├── build.gradle.kts          # App-level build configuration
│   ├── proguard-rules.pro        # ProGuard rules for release builds
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/zeneke/  # Java source files
│           │   ├── PuntosAgricola.java        # Main activity
│           │   ├── PuntosCartas.java          # Card scoring activity
│           │   ├── FrameRanking.java          # Rankings display
│           │   ├── ResumenPuntos.java         # Score summary
│           │   └── PuntosAgricolaScore.java   # Score data model
│           └── res/              # Resources (layouts, strings, drawables)
│               ├── layout/       # XML layouts
│               ├── values/       # Strings and values (Spanish)
│               ├── values-en/    # English translations
│               └── drawable-*/   # App icons
├── build.gradle.kts              # Root build configuration
├── settings.gradle.kts           # Gradle settings
├── gradle.properties             # Gradle properties
└── CLAUDE.md                     # Development guide

```

## Release Files

- `store/` - Google Play images and release notes, in Spanish (`es`) and English (`en`)
- `release/` - APKs to upload. Not in Git
- `screenshots/` - working screenshots. Not in Git

The signing key and its password must never be added to the repository.

## Features

- Calculate Agricola game scores across all categories:
  - Animals (sheep, boars, cows)
  - Crops (grain, vegetables)
  - Spaces (fields, pastures, empty spaces)
  - Buildings (rooms, stables)
  - People and beggars
  - Improvement cards with bonus calculations
- Save and view score rankings
- Bilingual support (Spanish/English)
- AdMob integration for ads

## Architecture

The app uses traditional Android Activity-based architecture:

- **PuntosAgricola** - Main scoring interface with button-based input
- **PuntosCartas** - Improvement card scoring calculator
- **FrameRanking** - Display saved rankings
- **ResumenPuntos** - Detailed score breakdown comparison
- **PuntosAgricolaScore** - Data model for score storage and ranking

Scores are persisted to internal file storage.

## Known Limitations

This is Phase 1 migration (minimal viable modernization). The code maintains the original architecture with the following known limitations:

- File I/O operations run on the main thread (should use background threads)
- No modern Android architecture components (ViewModel, LiveData, etc.)
- Manual findViewById calls (could use ViewBinding)
- Static shared state for rankings
- Basic UI without Material Design components
- Hard limit of 100 saved scores

These are acceptable for Phase 1 but could be addressed in future Phase 2 modernization.

## AdMob Configuration

The app includes AdMob integration. To use your own ads:

1. Update the AdMob App ID in `app/src/main/AndroidManifest.xml`:
   ```xml
   <meta-data
       android:name="com.google.android.gms.ads.APPLICATION_ID"
       android:value="YOUR-ADMOB-APP-ID"/>
   ```

2. Update the Ad Unit ID in `app/src/main/res/layout/main.xml`:
   ```xml
   <com.google.android.gms.ads.AdView
       ads:adUnitId="YOUR-AD-UNIT-ID"
       .../>
   ```

## Troubleshooting

### Gradle Sync Failed
- Ensure you have a stable internet connection
- Try: File → Invalidate Caches / Restart
- Check that Android SDK is properly installed

### Build Errors
- Clean the project: Build → Clean Project
- Rebuild: Build → Rebuild Project
- Check that JDK 8+ is configured in Android Studio

### App Crashes
- Check Logcat in Android Studio for error messages
- Verify minimum SDK version (API 21) on target device

## Contributing

This is a legacy code preservation project. The focus of Phase 1 was getting the code running on modern Android with minimal changes.

## License

Original application by zeneke (com.zeneke package).

## Version History

- **0.8** - New look and icon, points for occupations and minor improvements, Android 16
- **0.7** - Modernized for Android API 34 (Phase 1 migration)
- **0.6** - Original legacy version (Android API 4)
