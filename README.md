# FF TURBO V1.3 — Galaxy F23 Edition

This is an Android Studio Kotlin project, not an APK.

## Build the APK
The included GitHub Actions workflow builds a debug APK automatically when pushed to the `main` or `master` branch, and can also be started manually from Actions → Build FF TURBO APK → Run workflow.

After a successful build, open the workflow run and download the artifact named `FF-TURBO-V1.3-APK`.

## App features
- Launches installed Free Fire / Free Fire MAX (package names may vary by region).
- Shows Android-reported RAM estimate, battery temperature when available, display refresh rate, and network transport.
- Shortcuts to Android display and battery settings.

## Important limitations
This app does not overclock the phone, alter Free Fire files, bypass game FPS limits, or promise lag-free gameplay. Ordinary Android apps cannot reliably read another game's true FPS/GPU frame-time. Display refresh rate is not the same as game FPS.

## Version
App version: 1.3 (versionCode 3)
