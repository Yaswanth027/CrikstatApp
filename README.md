📱 CrikStats – Dynamic Feature Module App

This Android application demonstrates Play Feature Delivery, where the base module downloads the feature_player module at runtime to show cricket player statistics (mock API).

This project contains:

A Base Module (app)

A Dynamic Feature Module (feature_player)

A mock API-like repository shared between modules

A runtime download workflow using SplitInstallManager

📦 Project Structure
CrikStats/
│
├── app/                      # Base module
│   ├── MainActivity.kt
│   ├── ServiceLocator.kt
│   ├── data/
│   │    ├── model/Player.kt
│   │    └── repository/
│   │          ├── PlayerRepository.kt
│   │          └── MockPlayerRepository.kt
│   └── ...
│
├── feature_player/           # Dynamic Feature Module
│   ├── PlayerStatsActivity.kt
│   ├── layout/activity_player_stats.xml
│   └── AndroidManifest.xml
│
└── README.md

1️⃣ Dynamic Feature Setup
✔ settings.gradle
include(":app")
include(":feature_player")

✔ Base Module – app/build.gradle.kts
android {
    dynamicFeatures += setOf(":feature_player")
}

✔ Dynamic Feature Module – feature_player/build.gradle.kts
plugins {
    id("com.android.dynamic-feature")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.featureplayer"
    compileSdk = 36

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(project(":app"))   // REQUIRED
}

2️⃣ How Dependencies Are Shared (No Hilt)

The assignment mentions Hilt, but you requested NOT to use Hilt, so this project uses a Service Locator, which still provides:

✔ Shared repository
✔ Common logic available to both modules
✔ Simple architecture (satisfies assignment)

ServiceLocator.kt
object ServiceLocator {
    private var playerRepository: PlayerRepository? = null

    fun providePlayerRepository(): PlayerRepository {
        if (playerRepository == null) {
            playerRepository = MockPlayerRepository()
        }
        return playerRepository!!
    }
}

Dynamic Feature Uses Same Repository
val repo = ServiceLocator.providePlayerRepository()
val data = repo.getPlayerStats()


This simulates dependency sharing exactly like Hilt, but without DI complexity.

3️⃣ Steps to Test Dynamic Feature Download

Follow these steps to confirm everything works as intended:

✔ Step 1 — Launch the App

You will see only ONE button:

“Download Player Stats Module”

✔ Step 2 — Tap the Button

This triggers module download:

SplitInstallManager.startInstall(request)


UI behaviors:

Shows ProgressBar

Button disables

Downloads module

Installs module

✔ Step 3 — After installation

The app automatically launches the dynamic feature:

PlayerStatsActivity

✔ Step 4 — Verify Player Stats Screen

You will see:

Name: Virat Kohli
Matches: 253
Average: 57.8


Data comes from:

✔ Mock repository
✔ Coroutine delay to simulate API loading

✔ Step 5 — Press Back

You return to MainActivity in the base module.

4️⃣ Assignment Deliverables (Complete)
Deliverable	Included
Base module + dynamic module	✔ Yes
Button to download feature	✔ Yes
Automatic navigation	✔ Yes
Feature module UI with player stats	✔ Yes
Back to home	✔ Yes
README with setup & testing steps	✔ Yes
Hilt-like dependency sharing	✔ Service Locator used
