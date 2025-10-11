# Quick Start Guide

## Get Running in 5 Minutes

### Option 1: Android Studio (Easiest)

1. **Install Android Studio** (if not already installed)
   - Download from: https://developer.android.com/studio
   - Install with default settings

2. **Open Project**
   ```
   Android Studio → File → Open → Select "PuntosAgricola" folder
   ```

3. **Wait for Gradle Sync**
   - First time takes 2-5 minutes (downloads dependencies)
   - Watch the progress bar at bottom of window

4. **Run the App**
   - Connect Android device via USB (enable USB debugging) OR
   - Create an emulator: Tools → Device Manager → Create Device
   - Click the green "Run" button (▶️) or press `Shift+F10`

Done! The app should launch on your device/emulator.

### Option 2: Command Line

1. **Requirements**
   - JDK 8+ installed
   - ANDROID_HOME environment variable set

2. **Build**
   ```bash
   ./gradlew assembleDebug
   ```

3. **Install**
   ```bash
   # Connect device via USB with debugging enabled
   ./gradlew installDebug
   ```

4. **Launch**
   - Open "Agricola Puntos" app on your device

## First Time Setup Issues?

### Gradle Sync Failed
```bash
# Check internet connection, then:
./gradlew --refresh-dependencies
```

### SDK Not Found
```bash
# Set ANDROID_HOME to your Android SDK location
export ANDROID_HOME=$HOME/Android/Sdk  # Linux/Mac
# Or on Windows:
set ANDROID_HOME=C:\Users\YourName\AppData\Local\Android\Sdk
```

### Device Not Detected
```bash
# Check USB debugging is enabled on device
adb devices  # Should list your device
```

## What Can You Do?

The app calculates scores for the Agricola board game:

1. **Main Screen**: Select game elements (animals, crops, buildings, etc.)
2. **Calculate Cards**: Tap button to add improvement card bonuses
3. **Save Score**: Tap "Guardar puntuacion" and enter player name
4. **View Rankings**: Tap "Ranking" to see saved scores

## Need Help?

- **Build errors**: See `README.md` → Troubleshooting section
- **Understanding code**: See `CLAUDE.md` for architecture details
- **Migration info**: See `MIGRATION.md` for what changed

## Quick Commands Reference

```bash
# Clean build
./gradlew clean build

# Run tests
./gradlew test

# Uninstall from device
./gradlew uninstallDebug

# List all tasks
./gradlew tasks
```

That's it! You're ready to use or modify the app.
