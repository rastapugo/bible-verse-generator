# Bible Verse Generator

Android app for rotating uplifting King James Version Bible verses onto a phone lock screen every 10 minutes.

This project was copied from the Daily Quotes / Stoic Wallpaper app and edited here, leaving the original folder untouched.

## What is included

- Native Kotlin Android project
- Built-in rotating KJV Bible verse list with over 150 references
- Warm gold, white, and sky-blue app styling
- Wallpaper rendering that draws each verse onto a generated lock-screen image
- Background refresh every 10 minutes with WorkManager
- Manual "Apply a new verse" action
- No account, sign-in, analytics, ads, or internet permission
- Compose-based single-screen UI

## Important Android behavior

This app requests the Android lock-screen wallpaper target. Some phone makers may still apply wallpaper changes differently depending on Android version and device settings.

The current build generates a still lock-screen image. Animated lock-screen wallpaper would require a separate live wallpaper service and different Android behavior, so it is not included in this first copied build.

## Before you run it

1. Install Android Studio with a Java 17 compatible toolchain.
2. Open this folder as a project.
3. Let Android Studio sync the Gradle files.

## Package

- Application ID: `com.dailyquotes.bibleversesgen`
- Kotlin namespace: `com.dailyquotes.bibleversesgen`

## Privacy

The app is designed as a local-only utility. It does not require an account, does not include analytics or ads, and does not request internet access.

Google Play still requires a privacy policy URL and a Data Safety form. The policy can state that the app does not collect, share, or transmit user data.

Privacy policy URL: https://sites.google.com/view/bible-verse-generator-privacy/home

## Main files

- [MainActivity.kt](</Users/thekakaoguy/Documents/Christian quotes generator/app/src/main/java/com/dailyquotes/bibleversesgen/MainActivity.kt>)
- [QuoteRepository.kt](</Users/thekakaoguy/Documents/Christian quotes generator/app/src/main/java/com/dailyquotes/bibleversesgen/QuoteRepository.kt>)
- [WallpaperUpdateManager.kt](</Users/thekakaoguy/Documents/Christian quotes generator/app/src/main/java/com/dailyquotes/bibleversesgen/WallpaperUpdateManager.kt>)
- [WallpaperQuoteRenderer.kt](</Users/thekakaoguy/Documents/Christian quotes generator/app/src/main/java/com/dailyquotes/bibleversesgen/WallpaperQuoteRenderer.kt>)
