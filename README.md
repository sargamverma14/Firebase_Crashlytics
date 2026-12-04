# Crashlytics Sample App

A native Android app that demonstrates **fatal** and **non-fatal** `NullPointerException` reporting with Firebase Crashlytics.

## Quick Access

| Item | Link |
|---|---|
| APK | [**Download app-debug.apk**](installable%20apk/app-debug.apk?raw=true) |
| Screenshots | [View below](#crashlytics-evidence) |
| Fatal stack trace | [fatal_stack_trace.txt](screenshot/fatal_stack_trace.txt) |
| Non-fatal stack trace | [non_fatal_stack_trace.txt](screenshot/non_fatal_stack_trace.txt) |

## Crashlytics Evidence

### Overview
| Issues list | App screen |
|---|---|
| <img src="screenshot/01_issues_list.png" width="550" alt="Issues list"> | <img src="screenshot/08_app_screen.png" width="220" alt="App screen"> |

### Fatal crash
| Stack trace | Custom keys | Logs |
|---|---|---|
| <a href="screenshot/02_fatal_stacktrace.png"><img src="screenshot/02_fatal_stacktrace.png" width="280" alt="Fatal stack trace"></a> | <a href="screenshot/03_fatal_keys.png"><img src="screenshot/03_fatal_keys.png" width="280" alt="Fatal keys"></a> | <a href="screenshot/04_fatal_logs.png"><img src="screenshot/04_fatal_logs.png" width="280" alt="Fatal logs"></a> |

### Non-fatal exception
| Stack trace | Custom keys | Logs |
|---|---|---|
| <a href="screenshot/05_nonfatal_stacktrace.png"><img src="screenshot/05_nonfatal_stacktrace.png" width="280" alt="Non-fatal stack trace"></a> | <a href="screenshot/06_nonfatal_keys.png"><img src="screenshot/06_nonfatal_keys.png" width="280" alt="Non-fatal keys"></a> | <a href="screenshot/07_nonfatal_logs.png"><img src="screenshot/07_nonfatal_logs.png" width="280" alt="Non-fatal logs"></a> |

Click any screenshot to view it full size.

## Project Overview

| Action | Behaviour |
|---|---|
| Generate Fatal Crash | Throws an uncaught `NullPointerException`; the app terminates |
| Generate Non-Fatal Exception | Catches a `NullPointerException` and records it; the app keeps running |

## Project Structure
- `MainActivity` - hosts the Compose UI
- `CrashTestScreen` - buttons and status message
- `CrashViewModel` - handles the actions and adds debugging context
- `CrashReporter` - interface for crash reporting
- `FirebaseCrashReporter` - Crashlytics implementation
- `CrashScenarios` - intentionally faulty test code
## Debugging Information
- Custom keys: `screen`, `test_scenario`, `exception_category`, `triggered_time` (24-hour format with timezone)
- Log messages written before each exception, and on catch for the non-fatal
- Status message with the count of recorded non-fatals
## Setup and Build
1. Clone the repository and open it in Android Studio.
2. Sync Gradle after completing the Firebase setup below.
3. Run the app, or build the APK with `./gradlew assembleDebug`.
## Firebase Crashlytics Setup
1. Create a project in the Firebase console with Google Analytics enabled.
2. Add an Android app with package name `com.sargam.crashlyticssample`.
3. Download `google-services.json` into the `app/` folder. It is intentionally not committed.
4. Enable Crashlytics in the Firebase console.
## Reproduce the Fatal Crash
1. Open the app with an internet connection.
2. Tap **Generate Fatal Crash**. The app closes.
3. Reopen the app to upload the report.
4. In Crashlytics, filter by **Crashes**.
## Reproduce the Non-Fatal Exception
1. Tap **Generate Non-Fatal Exception**. A status message appears.
2. Close the app completely and reopen it to send the report.
3. In Crashlytics, filter by **Non-fatals**.
## Libraries and Technologies
Kotlin, Jetpack Compose, Material 3, AndroidX ViewModel, Firebase BoM, Firebase Crashlytics, Firebase Analytics, Google services and Crashlytics Gradle plugins

## Assumptions and Limitations
- Internet access is required to upload reports.
- Reports may take a few minutes to appear.
- Non-fatal reports are usually sent on the next app launch.
- Crashlytics groups similar exceptions into one issue with multiple events.
- The provided APK is a debug build.
 