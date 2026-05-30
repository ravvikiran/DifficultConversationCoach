# ClearTalk - Difficult Conversation Coach

A complete Android app that helps users prepare for, script, and mentally rehearse difficult conversations in real life. Fully offline, no login required, no AI/API integration — all logic is rule-based and local.

## Features

### 1. Scenario Selection
Choose from 7 conversation types:
- Salary Negotiation
- Giving Feedback
- Saying No
- Confronting Behaviour
- Ending a Relationship
- Apologising
- Asking for Help

### 2. Context Input
Fill in 4-5 simple fields specific to your scenario to personalise your script.

### 3. Script Builder
Generates structured conversation scripts using proven communication frameworks:
- **BATNA** for negotiation scenarios
- **SBI** (Situation-Behaviour-Impact) for feedback
- **COIN** (Context-Observation-Impact-Next steps) for workplace conflict
- **I feel / I need / I request** for personal relationships

### 4. Rehearsal Mode
Practice handling different responses:
- Defensive reactions
- Dismissive reactions
- Emotional reactions
- Cooperative reactions

Each with specific tips for handling that type of pushback.

### 5. Tone Checker
Paste or type what you plan to say and get flagged for:
- Aggressive language (e.g., "you always", "you never")
- Passive/weak language (e.g., "I'm sorry but", "maybe")
- Suggested neutral alternatives

### 6. Save & Revisit
Save any prepared conversation locally, name it, and come back to review or edit.

### 7. Quick Tips Library
Browsable guides on:
- Staying calm when they get defensive
- Recovering from freezing mid-conversation
- Body language basics
- Ending conversations cleanly
- Managing emotions before a hard talk
- Active listening during conflict

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM with Hilt DI
- **Database:** Room (local SQLite)
- **Navigation:** Navigation Compose
- **Async:** Kotlin Coroutines + Flow
- **Min SDK:** 26 (Android 8.0)
- **Target SDK:** 34 (Android 14)

## Building & Running

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK 34

### Steps
1. Open the `ClearTalk` folder in Android Studio
2. Let Gradle sync complete
3. Run on an emulator or physical device (API 26+)

### Command Line Build
```bash
cd ClearTalk
./gradlew assembleDebug
```

The APK will be at `app/build/outputs/apk/debug/app-debug.apk`

## Project Structure

```
app/src/main/java/com/cleartalk/app/
├── ClearTalkApp.kt          # Application class (@HiltAndroidApp)
├── MainActivity.kt           # Single activity with Compose
├── data/
│   ├── local/               # Room database, DAO, entities
│   └── repository/          # Repository pattern
├── di/                      # Hilt dependency injection modules
├── engine/
│   ├── ScriptEngine.kt     # Generates scripts per framework
│   ├── ToneChecker.kt      # Rule-based tone analysis
│   └── RehearsalEngine.kt  # Pre-written rehearsal responses
├── model/                   # Data classes and enums
├── ui/
│   ├── components/          # Reusable Compose components
│   ├── home/                # Home screen
│   ├── navigation/          # Nav graph and bottom bar
│   ├── prepare/             # Scenario → Context → Script flow
│   ├── rehearse/            # Rehearsal practice screen
│   ├── saved/               # Saved conversations list
│   ├── theme/               # Material 3 theme (light + dark)
│   ├── tips/                # Tips library
│   └── tonechecker/         # Tone analysis screen
└── util/                    # Utility functions
```

## Design Philosophy

- **Calm, reassuring UI** — teal/blue-green palette, clean typography
- **Dark mode support** — follows system preference
- **Offline-first** — zero network calls, all data on device
- **No login** — start using immediately
- **Modular code** — clean separation of concerns with MVVM + DI

## License

MIT
