# Design

## Context

KeepProof currently has product and architecture material in `design_scope/`, but no app behavior. A Kotlin Multiplatform wizard scaffold exists with `app:androidApp`, `app:shared`, `app:iosApp`, a single `core` module (Android, iOS, and JVM targets), and a sample Ktor `server` module. It is not yet under version control and has no navigation, design system, dependency injection, or CI. See `proposal.md` for the motivation and the capability specs for user-visible requirements.

## Goals / Non-Goals

**Goals:**
- Keep receipt, inventory, and warranty behavior available without an account or network.
- Share business rules and most of the UI between Android and iOS while using native APIs at platform boundaries.
- Keep receipt images and metadata private, retrievable, and consistent when users delete or edit records.

**Non-Goals:**
- Define a backend or a sync protocol in anticipation of a possible later release.
- Build a module for every feature before the code has a real module boundary.
- Add receipt line-item OCR, warranty-provider integrations, or user accounts.

## Decisions

### Kotlin Multiplatform with shared Compose UI

Share the domain, data, and most UI code through Kotlin Multiplatform and Compose Multiplatform. Put camera/photo selection, OCR, notification scheduling, and biometric authentication behind small shared interfaces with native Android and iOS implementations. This exercises real KMP platform boundaries instead of forcing each platform capability into shared code; separate native apps would duplicate the product and domain behavior.

Keep the existing scaffold layout: `app:androidApp` (Android entry point), `app:iosApp` (Xcode entry point), `app:shared` (shared Compose UI, navigation, design system, and view models), and a single `core` module (domain, data, and database). Remove the `server` module and the `jvm()` target in `core`, because the MVP has no backend and needs no JVM target. Keep platform implementations in their platform-specific source sets initially; split `core` into domain, data, and database modules, or extract camera, OCR, notification, or biometric modules, only when a clear build or ownership boundary justifies it. This replaces the supplied outline's `composeApp`/`core:*` module set with the smaller structure that already exists.

### Navigation and design system

Use Navigation 3 through its JetBrains Compose Multiplatform artifacts, so the same navigation code runs on Android and iOS. Model destinations as serializable `NavKey` types, keep the back stack as app-owned state, and render it with `NavDisplay` and an entry provider in `app:shared`. Register the key serializers explicitly for back-stack saving, because iOS cannot discover them by reflection. Chosen over the Navigation 2 port because the back stack is plain state that shared code and tests can read and change directly, and because it is the current recommended direction for new Compose apps.

Provide top-level destinations for Products, Warranties, Receipts, and Settings, each with its own back stack behind a bottom navigation bar. Put a lock-screen gate in front of `NavDisplay` as conditional navigation, so app lock can cover all content. Notification deep links are translated into navigation keys by each platform entry point and applied only after the gate unlocks; the Android-only deep-link matchers are not used in shared code.

Build a small KeepProof design system on Material 3 in `app:shared`: a theme with light and dark color schemes, typography, spacing and shape tokens, and a few shared components (top app bar, list item, empty state, primary/secondary buttons, date and amount fields). Feature screens use these tokens and components instead of raw values, so visual changes stay in one place.

### Koin dependency injection

Use Koin for dependency injection because it supports Kotlin Multiplatform without code generation. Declare `core` bindings in Koin modules in `core`, UI and view-model bindings in `app:shared`, and platform services (camera, OCR, notifications, biometrics, file storage) in platform-specific modules provided through `expect`/`actual`. Start Koin once per platform entry point: the Android `Application` and the iOS `MainViewController`. A common test verifies that the Koin module graph resolves.

### Testing

Use `kotlin-test` for common unit tests in `core` and `app:shared`, Compose Multiplatform UI tests (`runComposeUiTest`) for shared screens, Koin test utilities for graph verification, and platform tests for native integrations. Use fakes behind the shared interfaces instead of mocking frameworks, so the same tests run on Android and iOS.

### Source control and CI

Host the project in a GitHub repository with `main` as the protected default branch, merged through pull requests that require CI to pass. Commit the `openspec/` directory with the code so planning artifacts stay versioned with the app.

Use GitHub Actions. On every pull request and push to `main`, run Android build, common and Android host tests, and lint on a Linux runner. Run the iOS framework build and iOS simulator tests on a macOS runner only for pushes to `main` and manual dispatch, because macOS runner minutes cost considerably more. Cache Gradle dependencies and use the Gradle wrapper so CI and local builds use the same versions.

### Local database plus app-private receipt files

Use SQLDelight/SQLite for structured metadata and store receipt images as files in app-private storage, referenced by receipt IDs rather than storing image blobs in database rows. Model each individually tracked product as its own record; a receipt may reference multiple products, while each product has at most one receipt. Keep optional warranty duration and explicit-expiry fields with the product for the single-coverage MVP.

Write images through temporary files and finalize the corresponding metadata as one repository operation. Surface storage errors rather than showing a successful save, and clean up an image if its metadata save fails. On receipt deletion, remove its file and metadata and clear product references; on product deletion, remove that product and its pending reminders without deleting shared receipt data.

Use calendar dates for purchase and expiry dates. Calculate a duration in months by advancing the purchase date and clamping to the last valid day of the target month. Store amounts with their currency code and do not convert currencies; values from OCR remain suggestions for user confirmation. Manual product details remain necessary because line-item recognition is not part of this release.

### Native on-device OCR

Expose only the receipt-image and recognition result contract to shared code. Use on-device OCR on Android (ML Kit) and Apple Vision on iOS, extracting merchant, purchase date, and total amount. Prefer an Android bundled/offline model over an on-demand cloud recognizer so a first-run network connection is not required. Keep text recognition separate from receipt-field interpretation, and show results as editable suggestions rather than facts. Manual entry remains available for unreadable receipts.

### Native local notifications

Keep reminder dates and rules in shared domain logic; schedule notifications with platform-native implementations. Schedule the agreed 30-, 7-, and 1-day reminders at 9:00 AM local time, use stable per-product/per-date notification identifiers, and reschedule after expiry changes and device restarts where the platform requires it. Respect OS notification permissions and delivery constraints; the in-app expiry state remains authoritative when notifications cannot be delivered.

### Native biometric app lock

Keep the lock state, setting, and relock-on-background rules in shared code; delegate authentication to native implementations: `BiometricPrompt` with device-credential fallback on Android and `LocalAuthentication` with device-passcode policy on iOS. The shared contract reports availability and the authentication result only; KeepProof never receives or stores biometric data. Cover app content with a lock screen while locked, including notification deep links, and hide content from the app switcher where the platform allows it.

If device security is removed after app lock is enabled, turn app lock off and tell the user instead of permanently blocking access to local-only data that has no account recovery.

### No app-managed network or cloud backup

Do not add account, networking, upload, or sync dependencies in this release. Store app data locally and exclude it from automatic cloud/device backup where the platform permits, matching the no-cloud MVP decision. This avoids silently making receipts available to a remote service, at the cost of making device migration and recovery unavailable.

## Risks / Trade-offs

- **OCR misreads receipt totals or dates** → Require review and editing before accepting recognized details; permit manual entry.
- **Local-only data is lost with a lost device or app removal** → Explain that this MVP has no backup or recovery; revisit export or backup only as a separate user-approved capability.
- **OS notification permissions or power policies delay or block reminders** → Show warranty status in the app regardless of permission and reschedule outstanding reminders when the app returns to the foreground.
- **Receipt images may contain personal or payment information** → Keep files in app-private storage, do not request remote processing, avoid extracting unnecessary receipt fields, and exclude app data from platform backups where supported.
- **Turning app lock off when device security is removed weakens protection** → Accept this because the device itself is then unprotected and local-only data has no other recovery path; inform the user when it happens.
- **Image and database writes can fail independently** → Report the failure, clean up incomplete files, and verify that a saved receipt remains readable after app restart.
- **A large module graph slows the initial project setup** → Start with the small module set above and extract platform modules only when useful.
- **Navigation 3 multiplatform support is newer than the Navigation 2 port, and Google's guidance and samples are Android-only** → Keep navigation code behind a small set of keys and one `NavDisplay` host in `app:shared`, verify the artifact versions against the Compose Multiplatform version in task 1.4, and cover top-level navigation and back behavior with UI tests on both platforms.
- **iOS regressions reach `main` because iOS CI runs only after merge** → Run iOS tests locally for iOS-affecting changes and use manual dispatch on a pull request when needed; move iOS CI to pull requests if regressions recur.

## Migration Plan

This is a greenfield application, so there is no existing user data or deployed backend to migrate. Create the initial local SQLDelight schema alongside the application; version future schema changes and migrations with the app. There is no server rollout or server rollback. Removing the app removes its local data, and updates must preserve saved records through database migrations.
