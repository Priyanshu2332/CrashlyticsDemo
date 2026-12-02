# CrashlyticsDemo

## Project Overview

CrashlyticsDemo is a native Android application developed using Kotlin and Jetpack Compose. It demonstrates Firebase Crashlytics integration with fatal crash and non-fatal exception reporting.

## Features

- Generate Fatal Crash using NullPointerException.
- Generate Non-Fatal Exception using NullPointerException.
- Report exceptions to Firebase Crashlytics.
- Add custom debugging information using Crashlytics keys and logs.
- View crash reports and stack traces in the Firebase Console.

## Technologies Used

- Kotlin
- Native Android
- Jetpack Compose
- MVVM Architecture
- Firebase Crashlytics
- Firebase BoM
- Gradle Kotlin DSL

## Project Setup

1. Clone this repository:

   ```bash
   git clone https://github.com/Priyanshu2332/CrashlyticsDemo.git
   ```

2. Open the project in Android Studio.
3. Add your Firebase configuration file (`google-services.json`) inside the `app/` directory.
4. Sync the project with Gradle.
5. Connect an Android device or start an emulator.
6. Run the application.

## Firebase Crashlytics Configuration

1. Create a Firebase project in the Firebase Console.
2. Register the Android application using its package name.
3. Download `google-services.json` and place it inside the `app/` directory.
4. Configure the Google Services and Firebase Crashlytics Gradle plugins.
5. Add the Firebase Crashlytics dependency.
6. Build and run the application.

## How to Test

### 1. Fatal Crash

1. Launch the application.
2. Tap **Generate Fatal Crash**.
3. The application intentionally generates a NullPointerException.
4. The application terminates.
5. Relaunch the application to allow Crashlytics to upload the crash report.
6. Open Firebase Console → Crashlytics.
7. Verify the fatal issue and its stack trace.

### 2. Non-Fatal Exception

1. Launch the application.
2. Tap **Generate Non-Fatal Exception**.
3. The application generates and catches a NullPointerException.
4. The exception is reported to Firebase Crashlytics.
5. The application continues running.
6. Open Firebase Console → Crashlytics.
7. Verify the non-fatal issue and its stack trace.

## Debugging Information

The application uses Crashlytics custom keys and logs to provide additional context, including:

- `exception_source`
- `screen_name`
- `test_type`

These details help identify the source and type of the reported exception.

## Evidence

Crashlytics screenshots are available in the `app/src/main/java/com/example/crashlyticsdemo/evidence/` directory.

They demonstrate:
- Fatal crash report
- Non-fatal exception report
- Custom Crashlytics keys
- Logs and breadcrumbs
- Relevant stack traces

## Assumptions and Limitations

- Internet connectivity is required to upload reports to Firebase.
- Crash reports may take some time to appear in the Firebase Console.
- Fatal crashes are intentionally generated for testing purposes.
- This project is a demonstration of Crashlytics integration and is not intended for production use.
