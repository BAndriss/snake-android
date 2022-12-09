# Snake for Android

![Kotlin](https://img.shields.io/badge/Kotlin-1.7-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)

**The classic Snake game as a native Android app in Kotlin**, with three ways to steer: swipe, tap or tilt the phone. The game is drawn on a custom `View`, without a game engine.

Solo project for the course *Informatik: Codierungstheorie & Entwicklung mobiler Applikationen* (Coding Theory & Mobile Application Development) during my Erasmus+ semester at DHBW Mannheim, autumn 2022, by [András Bidló](https://www.linkedin.com/in/andrasbidlo).

| Start | Game | Game over | Leaderboard |
|:---:|:---:|:---:|:---:|
| <img src="docs/images/menu.png" width="190" alt="Start screen with buttons for the game, leaderboard and settings"> | <img src="docs/images/game.png" width="190" alt="Snake with a red head moving towards the blue food on a green field"> | <img src="docs/images/gameover.png" width="190" alt="Game over screen with score and name field"> | <img src="docs/images/leaderboard.png" width="190" alt="Leaderboard sorted by score"> |

## Features

- **Three control modes**, chosen in the settings and remembered between sessions:
  - **Swipe** in the direction you want to go
  - **Tap** the top, bottom, left or right part of the screen
  - **Accelerometer**: tilt the phone to steer
- **Leaderboard** that is stored on the device and sorted by score
- **Three languages**: English, German and Hungarian, following the system language
- **Open edges**: the snake leaves the screen on one side and returns on the other, so the game ends only when it bites itself

## How it works

```mermaid
flowchart LR
    I[Swipe, tap or<br/>accelerometer] --> V[GameView]
    V -->|direction| L[GameLogic<br/>one step every 100 ms]
    L --> S[Snake and Food]
    L -->|redraw| V
    L -->|game over| A[SaveActivity]
    A --> J[(score.json)]
    J --> B[LeaderboardActivity]
```

- **Game loop:** a timer triggers one step every 100 ms. Each step moves the snake, checks for food and collisions, and redraws the view.
- **Drawing:** `GameView` extends `View` and draws the snake and food on a `Canvas`.
- **Input:** `GameView` turns touch events and accelerometer values into a direction, and ignores a turn straight back into the snake.
- **Storage:** scores are saved as JSON and the control setting as text, both in the app's private storage.

## Built with

Kotlin, Android SDK (min. 26, target 33), Canvas API, SensorManager, AppCompat, ConstraintLayout, JUnit and optional Firebase Analytics.

## Getting started

Open the project in Android Studio and run the `app` configuration, or build it from the command line with JDK 11 or 17 and the Android SDK:

```bash
./gradlew assembleDebug        # Windows: gradlew.bat assembleDebug
./gradlew testDebugUnitTest    # unit tests
```

The APK is written to `app/build/outputs/apk/debug/`.

**Firebase Analytics (optional):** the app builds and runs without it. To turn it on, add your own `google-services.json` to `app/`.

## Project structure

```
app/src/main/java/com/example/snake/
├── activity/     Start, settings, save and leaderboard screens
├── gamelogic/    Game loop, snake, food, directions and control modes
├── save/         Reading and writing scores and settings
└── view/         GameView: drawing and input
```

## Possible next steps

- Separate the game rules from the view, so that they can be tested completely
- Add a pause function and increasing speed
- Adapt the snake's size and speed to the screen resolution

---

*The app was written in 2022. This version was tidied up later for publication with the help of Claude AI.*
