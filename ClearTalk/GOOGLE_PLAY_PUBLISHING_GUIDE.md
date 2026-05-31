# Google Play Store Publishing Guide — ClearTalk

A complete checklist and best practices guide for publishing your Android app on the Google Play Store for the first time.

---

## Table of Contents

1. [Prerequisites & Accounts](#1-prerequisites--accounts)
2. [App Preparation (Technical)](#2-app-preparation-technical)
3. [Store Listing Assets](#3-store-listing-assets)
4. [Content Rating & Compliance](#4-content-rating--compliance)
5. [Pricing & Distribution](#5-pricing--distribution)
6. [Pre-Launch Checklist](#6-pre-launch-checklist)
7. [Publishing Process (Step by Step)](#7-publishing-process-step-by-step)
8. [Post-Launch Best Practices](#8-post-launch-best-practices)
9. [Common Rejection Reasons & How to Avoid Them](#9-common-rejection-reasons--how-to-avoid-them)
10. [ClearTalk-Specific Notes](#10-cleartalk-specific-notes)

---

## 1. Prerequisites & Accounts

### Google Play Developer Account
- **One-time registration fee:** $25 USD
- **Sign up at:** https://play.google.com/console/signup
- **Requires:** A Google account (use a dedicated one for your developer identity)
- **Verification:** Google now requires identity verification (government ID + address proof) — this can take 2-7 days
- **Organization vs Individual:** Choose "Individual" if publishing personally; "Organization" if you have a registered business

### What You Need Ready
- [ ] Google account dedicated to your developer identity
- [ ] $25 for the registration fee
- [ ] Government-issued photo ID (for verification)
- [ ] A valid payment method
- [ ] Physical address (will be shown publicly on your listing if you're an individual)
- [ ] Email address for user support (shown publicly)
- [ ] Privacy policy URL (even for offline apps — Google requires it)

---

## 2. App Preparation (Technical)

### 2.1 Signing Your App

Your app must be signed with a release key before uploading.

**Option A: Let Google manage your signing key (Recommended for new developers)**
- Google Play App Signing manages your key securely
- You upload an "upload key" — Google re-signs with the actual release key
- If you lose your upload key, Google can help you reset it

**Option B: Manage your own key**
- You keep full control but if you lose the key, you can never update the app

**Generate an upload keystore:**
```bash
keytool -genkey -v -keystore cleartalk-upload.jks -keyalg RSA -keysize 2048 -validity 10000 -alias cleartalk
```

**Configure in `app/build.gradle.kts`:**
```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("../cleartalk-upload.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD") ?: ""
            keyAlias = "cleartalk"
            keyPassword = System.getenv("KEY_PASSWORD") ?: ""
        }
    }
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            proguardFiles(...)
        }
    }
}
```

> **IMPORTANT:** Never commit your keystore or passwords to version control. Use environment variables or a local `keystore.properties` file that's in `.gitignore`.

### 2.2 Build the Release APK/AAB

Google Play requires **Android App Bundle (.aab)** format (not APK).

```bash
./gradlew bundleRelease
```

Output: `app/build/outputs/bundle/release/app-release.aab`

### 2.3 Version Code & Version Name

In `app/build.gradle.kts`:
```kotlin
defaultConfig {
    versionCode = 1        // Increment this with EVERY upload (1, 2, 3...)
    versionName = "1.0.0"  // Human-readable version shown to users
}
```

**Rules:**
- `versionCode` must be a unique integer, always increasing
- `versionName` follows semantic versioning: MAJOR.MINOR.PATCH
- You can never re-use a versionCode

### 2.4 ProGuard / R8 (Code Shrinking)

Already configured in ClearTalk. Ensure:
- `isMinifyEnabled = true` in release build type
- `proguard-rules.pro` keeps necessary classes (Room entities, Gson models, Hilt)
- Test the release build thoroughly — R8 can strip code that's needed at runtime

### 2.5 Target SDK Requirements

Google Play enforces minimum target SDK levels:
- **Current requirement (2024+):** targetSdk must be 33 or higher for new apps
- ClearTalk targets SDK 34 — you're good

### 2.6 App Size

- AAB format lets Google optimize delivery per device
- Keep total APK size under 150MB (ClearTalk is well under this — no assets/media)
- Smaller apps get more installs

---

## 3. Store Listing Assets

### 3.1 Required Graphics

| Asset | Dimensions | Format | Notes |
|-------|-----------|--------|-------|
| App Icon | 512 x 512 px | PNG (32-bit, no alpha) | Must match your in-app icon |
| Feature Graphic | 1024 x 500 px | PNG or JPEG | Shown at top of listing |
| Screenshots (phone) | Min 2, max 8 | 16:9 or 9:16, min 320px | At least 2 required |
| Screenshots (tablet) | Optional but recommended | 16:9 or 9:16 | Helps ranking |

### 3.2 Screenshots Best Practices

- Show the app in action — real screens, not mockups
- Add text overlays explaining what the screen does
- Use a consistent frame/background color
- Show the most compelling features first:
  1. Home screen / value proposition
  2. Scenario selection
  3. Generated script (the "wow" moment)
  4. Rehearsal mode
  5. Tone checker results
  6. Score/progress view

**Tools for creating screenshots:**
- Figma (free)
- Screenshots.pro
- AppMockUp
- Or just use Android Studio's emulator screenshot tool + Canva for frames

### 3.3 App Description

**Short description (80 characters max):**
```
Prepare for tough conversations with personalised scripts and rehearsal.
```

**Full description (4000 characters max) — structure it like this:**

```
Dreading a difficult conversation? ClearTalk helps you prepare, script, and mentally rehearse hard talks — so you walk in feeling confident, not anxious.

★ WHAT CLEARTALK DOES

Choose from 7 real-life scenarios:
• Asking for a salary raise
• Giving critical feedback
• Saying no to someone
• Confronting behaviour
• Ending a relationship
• Apologising sincerely
• Asking for help

★ HOW IT WORKS

1. Pick your scenario
2. Answer a few simple questions about your situation
3. Get a personalised conversation script using proven frameworks (BATNA, SBI, COIN)
4. Rehearse with simulated responses
5. Check your tone before the real conversation

★ KEY FEATURES

📝 Script Builder — Generates structured opening, body, and closing based on YOUR details
🎭 Rehearsal Mode — Practice handling defensive, dismissive, emotional, and cooperative responses
🔍 Tone Checker — Flags aggressive or passive language and suggests alternatives
💾 Save & Revisit — Keep all your prepared conversations for review
📊 Preparation Score — Track how ready you are
📤 Export & Share — Send your progress via email

★ PRIVACY FIRST

• 100% offline — no internet required
• No account or login needed
• All data stays on YOUR device
• No ads, no tracking, no data collection

Built with proven communication frameworks used by therapists, coaches, and HR professionals.
```

### 3.4 Privacy Policy

**Required by Google even if your app collects no data.**

Create a simple privacy policy page (free options: GitHub Pages, Notion public page, Google Sites).

Template for ClearTalk:

```
Privacy Policy for ClearTalk

Last updated: [DATE]

ClearTalk does not collect, store, or transmit any personal data to external servers.

Data Storage:
- All data is stored locally on your device only
- No data is sent to any server or third party
- No analytics or tracking tools are used

Permissions:
- ClearTalk requires no special permissions
- No internet access is used

Data Deletion:
- Uninstalling the app removes all stored data
- You can delete individual conversations within the app

Contact:
[Your email address]
```

Host this somewhere publicly accessible and provide the URL during publishing.

---

## 4. Content Rating & Compliance

### 4.1 Content Rating Questionnaire

Google requires you to fill out a content rating questionnaire (IARC). For ClearTalk:
- **Violence:** None
- **Sexual content:** None
- **Language:** None (user-generated content is private)
- **Controlled substances:** None
- **Miscellaneous:** No user interaction, no data sharing

Expected rating: **Everyone** (PEGI 3 / ESRB Everyone)

### 4.2 Data Safety Section

Google requires a Data Safety declaration. For ClearTalk:
- **Does your app collect or share user data?** No
- **Is data encrypted in transit?** N/A (no network calls)
- **Can users request data deletion?** Yes (uninstall or in-app delete)
- **Does your app use third-party libraries that collect data?** No

### 4.3 Ads Declaration
- Declare: "This app does not contain ads"

### 4.4 App Access
- If your app requires login or special access to review, provide test credentials
- ClearTalk has no login — mark as "All functionality is available without special access"

---

## 5. Pricing & Distribution

### 5.1 Free vs Paid
- **Free:** More downloads, can monetize later with in-app purchases
- **Paid:** Upfront revenue, but significantly fewer downloads
- **Note:** You cannot change a free app to paid later (but you can add in-app purchases)

### 5.2 Countries
- Select "All countries" unless you have a reason to restrict
- You can exclude specific countries if needed

### 5.3 Device Compatibility
- ClearTalk supports API 26+ (Android 8.0+) — covers ~95% of active devices
- No special hardware requirements (no camera, GPS, etc.)

---

## 6. Pre-Launch Checklist

### Technical
- [ ] App builds successfully in release mode (`./gradlew bundleRelease`)
- [ ] Tested on at least 2 different screen sizes (phone + tablet or small + large phone)
- [ ] Tested on minimum SDK (API 26) device/emulator
- [ ] No crashes on fresh install
- [ ] ProGuard/R8 doesn't break anything in release build
- [ ] Version code is set correctly (starts at 1)
- [ ] App icon displays correctly at all sizes
- [ ] Dark mode works properly
- [ ] Back button behavior is correct on all screens
- [ ] No placeholder text or debug content left in the app

### Store Listing
- [ ] App icon (512x512) created
- [ ] Feature graphic (1024x500) created
- [ ] At least 2 phone screenshots (recommended: 5-6)
- [ ] Short description written (≤80 chars)
- [ ] Full description written (≤4000 chars)
- [ ] Privacy policy URL is live and accessible
- [ ] Support email address is valid
- [ ] App category selected (Education or Lifestyle)

### Compliance
- [ ] Content rating questionnaire completed
- [ ] Data safety form completed
- [ ] Ads declaration completed
- [ ] Target audience and content declaration completed
- [ ] App does not violate any Google Play policies

---

## 7. Publishing Process (Step by Step)

### Step 1: Create Your App in Play Console
1. Go to https://play.google.com/console
2. Click "Create app"
3. Fill in: App name, Default language, App/Game, Free/Paid
4. Accept the declarations

### Step 2: Set Up Your Store Listing
1. Go to "Main store listing"
2. Upload app icon, feature graphic, screenshots
3. Write short and full descriptions
4. Add privacy policy URL
5. Select app category and tags

### Step 3: Complete Content Rating
1. Go to "Content rating"
2. Start the questionnaire
3. Answer honestly based on your app's content
4. Submit and receive your rating

### Step 4: Complete Data Safety
1. Go to "Data safety"
2. Answer the questions about data collection
3. For ClearTalk: No data collected, no data shared

### Step 5: Set Pricing & Distribution
1. Go to "Countries / regions"
2. Select where to distribute
3. Confirm pricing (free)

### Step 6: Create a Release
1. Go to "Production" → "Create new release"
2. Upload your `.aab` file
3. Add release notes (what's new in this version)
4. Review and confirm

### Step 7: Submit for Review
1. Review all sections — Play Console shows warnings if anything is missing
2. Click "Submit for review"
3. **Review time:** Typically 1-3 days for new apps (can take up to 7 days)

### Step 8: Go Live
- Once approved, your app goes live automatically (or you can set a specific date)
- You'll receive an email notification

---

## 8. Post-Launch Best Practices

### Monitor & Respond
- Check Play Console daily for the first week
- Respond to user reviews within 24 hours
- Monitor crash reports in "Android Vitals"
- Watch your "App quality" metrics

### Update Regularly
- Push updates every 2-4 weeks initially
- Each update should fix bugs OR add a small feature
- Always increment `versionCode`
- Write clear release notes

### ASO (App Store Optimization)
- Use relevant keywords in your title and description
- Respond to all reviews (positive and negative)
- Encourage happy users to leave reviews
- Update screenshots if you add new features
- A/B test your store listing (available in Play Console)

### Metrics to Watch
- **Install rate:** What % of listing visitors install
- **Uninstall rate:** If high, investigate UX issues
- **Crash rate:** Keep below 1%
- **ANR rate:** Keep below 0.5%
- **Rating:** Aim for 4.0+ stars

---

## 9. Common Rejection Reasons & How to Avoid Them

| Reason | How to Avoid |
|--------|-------------|
| Missing privacy policy | Always provide one, even for offline apps |
| Misleading description | Don't claim features you don't have |
| Broken functionality | Test release build thoroughly |
| Intellectual property | Don't use trademarked names/logos |
| Minimum functionality | App must provide real value (ClearTalk does) |
| Repetitive content | Must be meaningfully different from existing apps |
| Metadata manipulation | Don't stuff keywords in title/description |
| Missing data safety | Complete the data safety form fully |
| Deceptive behavior | App must do what it says — no hidden functionality |
| Target audience issues | If content could appeal to children, handle carefully |

### If Rejected:
1. Read the rejection email carefully — it tells you exactly what to fix
2. Fix the issue
3. Resubmit with a note explaining what you changed
4. Typical re-review: 1-3 days

---

## 10. ClearTalk-Specific Notes

### Category
- **Primary:** Education
- **Secondary:** Health & Fitness (or Lifestyle)
- **Tags:** communication, self-improvement, coaching, mental health

### Unique Selling Points for Description
- Offline-first (privacy advantage)
- No AI/API dependency (works without internet)
- Based on real communication frameworks (BATNA, SBI, COIN)
- Interactive rehearsal (not just reading)
- Tone analysis (actionable feedback)

### Potential Policy Concerns (None Expected)
- ClearTalk doesn't provide medical/therapeutic advice — it's a preparation tool
- No user-to-user interaction — no moderation needed
- No data collection — simplifies compliance
- No ads — no ad policy concerns

### Recommended App Category
**Education** → Subcategory: Self-Improvement

### Keywords to Include in Description
- difficult conversations
- communication skills
- conversation coach
- salary negotiation
- giving feedback
- assertiveness
- conflict resolution
- conversation script
- rehearsal
- tone checker

---

## Quick Reference: File Sizes & Limits

| Item | Limit |
|------|-------|
| App Bundle (.aab) | 150 MB |
| App title | 30 characters |
| Short description | 80 characters |
| Full description | 4,000 characters |
| Screenshots | 2 minimum, 8 maximum per device type |
| App icon | 512 x 512 px, PNG, no alpha |
| Feature graphic | 1024 x 500 px |
| Release notes | 500 characters per language |

---

## Timeline Estimate

| Task | Time |
|------|------|
| Developer account setup + verification | 2-7 days |
| Prepare store assets (icon, screenshots, descriptions) | 1-2 days |
| Generate signed release bundle | 30 minutes |
| Fill out Play Console forms | 1-2 hours |
| Google review | 1-7 days (typically 2-3) |
| **Total from start to live:** | **5-12 days** |

---

## Resources

- Google Play Console: https://play.google.com/console
- Play Console Help: https://support.google.com/googleplay/android-developer
- Developer Policy Center: https://play.google.com/about/developer-content-policy/
- App Bundle documentation: https://developer.android.com/guide/app-bundle
- Store listing best practices: https://developer.android.com/distribute/best-practices/launch/store-listing

---

*This guide was created for ClearTalk v1.0. Update it as Google Play policies evolve.*
