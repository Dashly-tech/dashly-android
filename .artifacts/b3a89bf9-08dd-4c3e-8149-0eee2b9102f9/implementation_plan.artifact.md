# Implementation Plan - Fix Navigation Crash

The application is crashing with `java.lang.IllegalArgumentException: navigation destination auth is not a direct child of this NavGraph`. This is caused by a mismatch between string-based navigation calls and type-safe navigation definitions using Kotlin Serialization.

## Proposed Changes

### [Navigation]

#### [MODIFY] [AuthRoutes.kt](file:///C:/Users/Turkan Xanim/AndroidStudioProjects/Dashly/app/src/main/java/com/alizadeturkan/dashly/presentation/auth/navigation/AuthRoutes.kt)
- Add `@Serializable object HomeRoute` to define the home destination type-safely.

#### [MODIFY] [AppNavHost.kt](file:///C:/Users/Turkan Xanim/AndroidStudioProjects/Dashly/app/src/main/java/com/alizadeturkan/dashly/navigation/AppNavHost.kt)
- Update `startDestination` to use `HomeRoute` or `AuthGraph` objects instead of `"home"` or `"auth"` strings.
- Define the `HomeRoute` destination in the `NavHost` builder using `composable<HomeRoute>`.
- Use `CategoryScreen` as the UI for `HomeRoute`.
- Update the success navigation callback to use `HomeRoute` object.

## Verification Plan

### Manual Verification
- Run the app and ensure it doesn't crash on startup.
- Verify that it starts on the Login screen (since `isUserLoggedIn` defaults to `false`).
- (If possible) Verify navigation to the Home screen after successful login.
