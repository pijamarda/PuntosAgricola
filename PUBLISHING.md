# Publishing Guide

Your app is now ready to republish! Here's what you need to do:

## Pre-Publishing Checklist

### 1. Update App Information ✓
- [x] Version updated to 0.7 (build 7)
- [x] Targets Android 14 (API 34)
- [x] Minimum Android 5.0 (API 21)
- [x] No ads - clean, ad-free experience

### 2. Create Release Build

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

### 3. Test the Release Build

Before uploading to Play Store:
```bash
# Install release build on test device
./gradlew installRelease

# Test all features:
# - Score calculation
# - Card bonuses
# - Save/load rankings
# - Rankings display and scrolling
# - Points summary table
# - Reset functionality
# - Both languages work
# - Rotation doesn't crash
```

### 4. Google Play Console Setup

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
   - **Pricing**: Free

### 5. Store Listing Text

**Short Description (80 chars max):**
```
Calculate and track scores for the Agricola board game. Ad-free experience.
```

**Full Description:**
```
Agricola Puntos is a comprehensive score calculator for the popular Agricola board game.

Features:
• Calculate scores for all game categories
• Animals: sheep, boars, cows
• Crops: grain, vegetables
• Spaces: fields, pastures, empty spaces
• Buildings: rooms (wood/adobe/stone), stables
• People and beggars
• Improvement cards with bonus calculations
• Save and track player rankings with detailed breakdowns
• Compare top 5 scores side-by-side
• Modern dark theme interface
• Reset functionality to clear all data
• Bilingual: Spanish and English
• Ad-free experience
• All data stored locally on your device

Perfect for:
- Ending game score calculation
- Comparing multiple games
- Tracking player progress
- Tournament score management

Note: This is a score calculator tool, not the actual game. The physical board game is required to play.
```

### 6. Privacy Policy

⚠️ **REQUIRED**: You MUST provide a privacy policy URL for Google Play Store.

#### Recommended Approach: GitHub Repository

1. Create `PRIVACY_POLICY.md` in your repository root
2. Enable GitHub Pages in repository settings
3. Use the public URL: `https://[your-username].github.io/PuntosAgricola/PRIVACY_POLICY.html`

OR use the raw file URL:
`https://raw.githubusercontent.com/[your-username]/PuntosAgricola/master/PRIVACY_POLICY.md`

#### Privacy Policy Template

Create `PRIVACY_POLICY.md` in your repository with this content:

```markdown
# Privacy Policy for Agricola Puntos

**Last updated**: [Current Date]

## Overview
Agricola Puntos is a score calculator for the Agricola board game. Your privacy is important to us.

## Data Collection
This app does NOT collect, store, or transmit any personal information.

## Local Data Storage
- Game scores are stored locally on your device only
- No data is sent to external servers
- No analytics or tracking
- No advertisements
- No third-party services

## Data You Control
- All saved scores are stored in your device's internal storage
- You can delete all data using the "RESET" button in the Rankings screen
- Uninstalling the app removes all stored data

## Children's Privacy
This app does not collect any information from anyone, including children under 13.

## Changes to This Policy
We may update this privacy policy from time to time. Check this page for updates.

## Contact
If you have questions about this privacy policy, contact: [YOUR-EMAIL@example.com]

## Permissions
This app does not require any special Android permissions.
```

#### Optional: In-App Privacy Policy

If you want to add a privacy policy screen in the app:
- Add a button in the main menu or settings
- Create a new Activity with a TextView/WebView displaying the policy
- This is user-friendly but NOT required (the public URL is what Google requires)

### 7. Required Assets for Play Store

**App Icon:**
- 512x512 PNG (already have at `res/drawable-*/icon.png`)
- May need to create high-res version

**Feature Graphic:**
- 1024x500 PNG (required)
- Create a banner with app name and Agricola theme
- Suggestion: Use game elements like wheat, sheep, wooden buildings

**Screenshots:**
- Minimum 2, maximum 8
- Phone: at least 320px on shortest side
- Tablet: optional but recommended
- Recommended screenshots:
  1. Main scoring screen (with some scores filled in)
  2. Card calculator screen
  3. Rankings list with modern dark theme
  4. Score summary comparison table
  5. (Optional) Both language versions

### 8. Content Rating Questionnaire

Answer these in Play Console:
- Contains violence: No
- Sexual content: No
- Bad language: No
- Controlled substances: No
- Gambling: No
- User interaction: No (no chat/social features)
- Shares location: No
- Personal information: No
- Advertising: No

**Result**: Should be rated "Everyone"

### 9. App Signing

Google Play App Signing is required:
- Play Console will manage your signing key
- You upload keystore once
- Google handles signing for distribution
- Keep your upload key safe for future updates

### 10. Release Track

Choose your release strategy:

**Internal Testing** (recommended first):
- Test with up to 100 testers
- Immediate distribution
- Perfect for final testing
- No review process

**Closed Testing**:
- Larger group testing
- Get feedback before public release
- Faster review than production

**Production**:
- Public release on Play Store
- Can do staged rollout (10%, 25%, 50%, 100%)
- Full review process (1-7 days typically)

### 11. After Publishing

**Monitor**:
- Crash reports in Play Console
- User reviews and ratings
- Installation statistics
- Device compatibility reports

**Updates**:
- Fix bugs if reported
- Keep targetSdk updated yearly
- Google requires targeting recent API levels
- Respond to user reviews

## Estimated Timeline

- **Key generation**: 5 minutes
- **Release build**: 2-5 minutes
- **Privacy policy setup**: 10 minutes
- **Play Console setup**: 30-60 minutes
- **Review by Google**: 1-7 days typically
- **Total**: Plan for about 1 week

## Cost

- **Google Play Developer Account**: $25 one-time fee (if not registered)
- **App publishing**: Free after developer account
- **Updates**: Free forever
- **Hosting privacy policy**: Free (GitHub)

## Tips for Success

✅ Test thoroughly before submitting
✅ Use high-quality screenshots showing actual app usage
✅ Write clear, accurate description
✅ Include both English and Spanish in description if targeting both markets
✅ Respond to user reviews promptly
✅ Monitor crash reports
✅ Keep app updated with latest Android requirements
✅ Mention "ad-free" in description - users appreciate it!

## Common Rejection Reasons to Avoid

❌ Missing privacy policy URL
❌ Privacy policy not publicly accessible
❌ Crashes on startup
❌ Not targeting recent API level (must target API 33+ as of 2024)
❌ Misleading description/screenshots
❌ Poor quality app icon
❌ Copyright issues (ensure you have rights to use "Agricola" name - it's generally okay for calculator apps)

## Pre-Launch Checklist

Before hitting "Publish":
- [ ] Test on multiple devices/screen sizes
- [ ] Test both Spanish and English
- [ ] Verify all buttons work (especially SAVE, RANK, RESET)
- [ ] Test score persistence (save, close app, reopen)
- [ ] Test RESET functionality with confirmation
- [ ] Verify Points Summary table scrolls and displays correctly
- [ ] Check app icon looks good in launcher
- [ ] Privacy policy URL is working and publicly accessible
- [ ] Screenshots show the app clearly
- [ ] Description accurately describes current features
- [ ] Version code incremented from previous version

## Need Help?

- Play Console Help: https://support.google.com/googleplay/android-developer
- Android Developer Guide: https://developer.android.com/distribute
- GitHub Pages Setup: https://pages.github.com/

## What's New in Version 0.7

Highlight these improvements in your Play Store update notes:
- Fixed save/load functionality - scores now persist correctly
- New modern dark theme for rankings
- Scrollable detailed score comparison table
- Reset button to clear all data
- Improved UI with better contrast and readability
- Bug fixes for score calculation and storage

Good luck with your re-launch! 🚀
