CrashLab: Firebase Crashlytics Demo

## Project overview
A single-screen native Android app that demonstrates fatal and non-fatal
`NullPointerException` reporting with Firebase Crashlytics.

| Action | Behaviour |
|---|---|
| Generate Fatal Crash | Throws an uncaught NPE; the app terminates |
| Generate Non-Fatal Exception | Throws an NPE, catches it, calls `recordException`; the app keeps running |

## Structure
- `MainActivity` - hosts the Compose UI
- `ui/CrashTestScreen` - stateless composable
- `ui/CrashViewModel` - actions, debugging context, status
- `crash/CrashReporter` - interface over the SDK (allows a fake in tests)
- `crash/FirebaseCrashReporter` - Crashlytics implementation
- `crash/CrashScenarios` - the intentionally faulty code

## Debugging information attached
- Custom keys: `screen`, `test_scenario`, `exception_category`, `triggered_at`
- Log messages written before each exception (and on catch for the non-fatal)
- Google Analytics dependency, which enables breadcrumb logs

## Setup and build
1. Clone the repository and open it in a current Android Studio.
2. Create a Firebase project (Google Analytics enabled).
3. Add an Android app with package name `com.sargam.crashlab`.
4. Download `google-services.json` into `app/`. It is intentionally not committed.
5. Enable Crashlytics in the Firebase console.
6. Sync Gradle, then run the app or `./gradlew assembleDebug`.
7. Unit tests: `./gradlew testDebugUnitTest`

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## Reproduce the fatal crash
1. Launch the app on a device with internet access.
2. Tap **Generate Fatal Crash**. The app closes.
3. Reopen the app so the report is uploaded.
4. Open Crashlytics in the Firebase console and filter by Crashes.

## Reproduce the non-fatal exception
1. Tap **Generate Non-Fatal Exception**. A status message confirms recording.
2. Close the app fully and reopen it to send the pending report.
3. In Crashlytics, filter by Non-fatals.

## Libraries and technologies
Kotlin, Jetpack Compose, Material 3, AndroidX ViewModel, Firebase BoM,
Firebase Crashlytics, Firebase Analytics, Google services and Crashlytics
Gradle plugins.

## Assumptions and limitations
- Reports need network access and may take a few minutes to appear.
- Non-fatal reports are queued and normally sent on the next app launch.
- Custom keys persist for the process, so each action overwrites all of them.
- The distributed APK is a debug build; R8/minification is not enabled.
- No dependency injection framework, as the app has one screen.
