# Implementation Plan - Fix White Bars (System Bar Backgrounds)

The user is seeing white bars at the top and bottom of the app. This is typically caused by the default background color of the `Scaffold` or the `MaterialTheme` not matching the app's brand background when using `enableEdgeToEdge`.

## Proposed Changes

### 1. Theme Configuration
- [MODIFY] [Theme.kt](file:///C:/Users/Turkan Xanim/AndroidStudioProjects/Dashly/app/src/main/java/com/alizadeturkan/dashly/core/theme/Theme.kt): Update `DarkColorScheme` and `LightColorScheme` to use `BackgroundColor` for `background` and `surface` properties.

### 2. Root UI Structure
- [MODIFY] [MainAppScreen.kt](file:///C:/Users/Turkan Xanim/AndroidStudioProjects/Dashly/app/src/main/java/com/alizadeturkan/dashly/core/navigation/MainAppScreen.kt): Set the `containerColor` of the `Scaffold` to `MaterialTheme.colorScheme.background`.

### 3. TopBar Component
- [MODIFY] [TopBar.kt](file:///C:/Users/Turkan Xanim/AndroidStudioProjects/Dashly/app/src/main/java/com/alizadeturkan/dashly/core/components/TopBar.kt): Apply `BackgroundColor` to the outermost `Column` that handles `statusBarsPadding`.

## Verification Plan

### Manual Verification
- Deploy the app to a device or emulator.
- Verify that the status bar and navigation bar areas have the correct dark blue background instead of white.
