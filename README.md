# Boogle Play

A game catalog interface built with Kotlin and Jetpack Compose. Categories and game cards use local sample data.

## Code walkthrough

Start with `BoogleView()` in `MainActivity.kt`. Follow `CategoryDataSource` and `GameDataSource` through their models to `CategoriesButton` and `GameCard`. Change a sample game title to see which part of the card updates.

## Run in Android Studio

Open the repository root, sync Gradle and select the `app` configuration. Run it on a device or emulator with Android API 24 or higher.
