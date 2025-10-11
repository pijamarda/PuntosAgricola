# Publishing Guide

Your app is now ready to republish! Here's what you need to do:

## Pre-Publishing Checklist

### 1. Update App Information ✓
- [x] Version updated to 0.7 (build 7)
- [x] Targets Android 14 (API 34)
- [x] Minimum Android 5.0 (API 21)

### 2. AdMob Configuration
⚠️ **IMPORTANT**: Update your AdMob IDs before publishing

**In `app/src/main/AndroidManifest.xml`:**
```xml
<meta-data
    android:name="com.google.android.gms.ads.APPLICATION_ID"
    android:value="YOUR-ACTUAL-ADMOB-APP-ID"/>
```

**In `app/src/main/res/layout/main.xml`:**
```xml
<com.google.android.gms.ads.AdView
    ads:adUnitId="YOUR-ACTUAL-AD-UNIT-ID"
    .../>
```

Replace with your real AdMob IDs from https://admob.google.com/

### 3. Create Release Build

**Generate a signing key (first time only):**
```bash
keytool -genkey -v -keystore puntos-agricola.keystore \
  -alias puntos-agricola \
  -keyalg RSA -keysize 2048 -validity 10000
```

⚠️ **Save this keystore file safely!** You'll need it for all future updates.

**Option A: Using Android Studio (Recommended)**

1. Build → Generate Signed Bundle / APK
2. Choose "Android App Bundle" (required for Play Store)
3. Create new keystore or use existing
4. Select "release" build variant
5. File will be generated in `app/release/`

**Option B: Command Line**

1. Create `keystore.properties` in project root:
```properties
storePassword=YOUR_KEYSTORE_PASSWORD
keyPassword=YOUR_KEY_PASSWORD
keyAlias=puntos-agricola
storeFile=/path/to/puntos-agricola.keystore
```

2. Add to `.gitignore`:
```
keystore.properties
*.keystore
```

3. Build release:
```bash
./gradlew bundleRelease
```

4. Find AAB at: `app/build/outputs/bundle/release/app-release.aab`

### 4. Test the Release Build

Before uploading to Play Store:
```bash
# Install release build on test device
./gradlew installRelease

# Test all features:
# - Score calculation
# - Card bonuses
# - Save/load rankings
# - Ads display correctly
# - Both languages work
# - Rotation doesn't crash
```

### 5. Google Play Console Setup

1. **Go to**: https://play.google.com/console
2. **Upload AAB**: Upload `app-release.aab`
3. **Update Store Listing**:
   - **Title**: Agricola Puntos
   - **Short description**: Score calculator for Agricola board game
   - **Full description**: See below
   - **Screenshots**: Take 2-8 screenshots from app
   - **Category**: Board Games
   - **Content rating**: Everyone
   - **Privacy policy**: Required (see below)

### 6. Store Listing Text

**Short Description (80 chars max):**
```
Calculate and track scores for the Agricola board game. Supports all categories.
```

**Full Description:**
```
Agricola Puntos is a comprehensive score calculator for the popular Agricola board game.

Features:
• Calculate scores for all game categories
• Animals: sheep, boars, cows
• Crops: grain, vegetables
• Spaces: fields, pastures, empty spaces
• Buildings: rooms, stables
• People and beggars
• Improvement cards with bonus calculations
• Save and track player rankings
• Bilingual: Spanish and English
• Clean, simple interface

Perfect for:
- Ending game score calculation
- Comparing multiple games
- Tracking player progress

Note: This is a score calculator tool, not the actual game. The physical board game is required to play.
```

### 7. Privacy Policy

You MUST provide a privacy policy URL. Here's a minimal template:

```
Privacy Policy for Agricola Puntos

Data Collection:
- This app does not collect personal information
- Score data is stored locally on your device only
- AdMob displays ads and may collect anonymous usage data per Google's AdMob privacy policy

Third-party Services:
- Google AdMob: https://policies.google.com/privacy

Contact: [YOUR-EMAIL@example.com]

Last updated: [DATE]
```

Host this on:
- GitHub Pages (free)
- Your own website
- Google Sites (free)

### 8. Required Assets for Play Store

**App Icon:**
- 512x512 PNG (already have at `res/drawable-*/icon.png`)
- May need to create high-res version

**Feature Graphic:**
- 1024x500 PNG (required)
- Create a banner with app name and game theme

**Screenshots:**
- Minimum 2, maximum 8
- Phone: at least 320px on shortest side
- Tablet: optional but recommended
- Take screenshots of:
  1. Main scoring screen
  2. Card calculator
  3. Rankings list
  4. Score summary

### 9. Content Rating Questionnaire

Answer these in Play Console:
- Contains violence: No
- Sexual content: No
- Bad language: No
- Controlled substances: No
- Gambling: No
- User interaction: No (no chat/social features)
- Shares location: No
- Personal information: No

**Result**: Should be rated "Everyone"

### 10. App Signing

Google Play App Signing is required:
- Play Console will manage your signing key
- You upload keystore once
- Google handles signing for distribution

### 11. Release Track

Choose your release strategy:

**Internal Testing** (recommended first):
- Test with up to 100 testers
- Immediate distribution
- Perfect for final testing

**Closed Testing**:
- Larger group testing
- Get feedback before public release

**Production**:
- Public release on Play Store
- Can do staged rollout (10%, 25%, 50%, 100%)

### 12. After Publishing

**Monitor**:
- Crash reports in Play Console
- User reviews and ratings
- AdMob revenue and stats

**Updates**:
- Fix bugs if reported
- Keep targetSdk updated yearly
- Google requires targeting recent API levels

## Estimated Timeline

- **Key generation**: 5 minutes
- **Release build**: 2-5 minutes
- **Play Console setup**: 30-60 minutes
- **Review by Google**: 1-7 days typically
- **Total**: Plan for about 1 week

## Cost

- **Google Play Developer Account**: $25 one-time fee (if not registered)
- **App publishing**: Free after developer account
- **Updates**: Free forever

## Tips for Success

✅ Test thoroughly before submitting
✅ Use high-quality screenshots
✅ Write clear, accurate description
✅ Respond to user reviews
✅ Monitor crash reports
✅ Keep app updated

## Common Rejection Reasons to Avoid

❌ Missing privacy policy
❌ AdMob test IDs in production
❌ Crashes on startup
❌ Not targeting recent API level
❌ Misleading description/screenshots
❌ Poor quality app icon

## Need Help?

- Play Console Help: https://support.google.com/googleplay/android-developer
- AdMob Help: https://support.google.com/admob
- Android Developer Guide: https://developer.android.com/distribute

Good luck with your re-launch! 🚀
