# Tasks

## 1. Project foundation

- [ ] 1.1 Initialize Git, review `.gitignore`, create the GitHub repository with `main` as the default branch, and push the scaffold, including `openspec/`; verify that the repository contains no `local.properties`, build output, or IDE-local files.
- [x] 1.2 Remove the `server` module, its Ktor dependencies and plugin, and the `jvm()` target in `core`; confirm the Android (`app:androidApp`, `app:shared`, `core`) and iOS (`iosArm64`, `iosSimulatorArm64`) targets and Compose Multiplatform setup; verify Gradle sync, an Android debug build, and an iOS simulator build from Xcode.
- [x] 1.3 Add the KeepProof Material 3 design system in `app:shared` (light/dark color schemes, typography, spacing and shape tokens, shared components) and replace the sample UI; verify previews and a UI test render the theme in light and dark mode.
- [x] 1.4 Add Navigation 3 (JetBrains multiplatform artifacts and Kotlin serialization) with serializable `NavKey` destinations, explicitly registered key serializers, a `NavDisplay` host, a bottom navigation bar with per-tab back stacks for Products, Warranties, Receipts, and Settings placeholder screens, and a lock-gate placeholder in front of `NavDisplay`; verify UI tests for top-level navigation, per-tab back-stack retention, and back behavior on Android host and iOS simulator.
- [x] 1.5 Add Koin with `core`, `app:shared`, and platform modules, started from the Android `Application` and iOS `MainViewController`, and set up `kotlin-test`, Compose UI tests, and Koin test utilities; verify a common test that the Koin graph resolves and that tests pass on Android host and iOS simulator.
- [ ] 1.6 Add GitHub Actions workflows: Android build, common/Android host tests, and lint on Linux for pull requests and `main`; iOS build and simulator tests on macOS for `main` and manual dispatch; with Gradle caching; protect `main` to require the Linux checks; verify both workflows pass.
- [ ] 1.7 Add the README with Android/iOS setup, build, test, and CI commands; verify that a new contributor can follow the documented commands.

## 2. Domain model and local storage

- [ ] 2.1 Implement receipt, individually tracked product, currency-bearing amount, and warranty domain models and use cases; verify common tests for validation, month-end expiry calculation, and explicit-expiry precedence.
- [ ] 2.2 Add the versioned SQLDelight schema and repositories for local product and receipt records; verify tests for persistence across app restarts, one receipt linked to multiple products, and product/receipt deletion behavior.
- [ ] 2.3 Store receipt images in app-private files, handle metadata and file-write failures, and configure platform backups to match the no-cloud decision; verify failure-cleanup tests and Android/iOS privacy configuration, and document local-only storage and its recovery limitation.

## 3. Receipt capture and library

- [ ] 3.1 Implement camera capture and device-image import through platform interfaces; verify cancellation creates no receipt and cover permission denial on both platforms.
- [ ] 3.2 Implement on-device receipt-field extraction using Android ML Kit and iOS Apple Vision; verify merchant/date/total parsing, incomplete results, and manual-entry fallback without remote processing.
- [ ] 3.3 Build the shared receipt review flow with editable recognition suggestions; verify UI tests for correction, confirmation, and recognition failure.
- [ ] 3.4 Build receipt-library browsing, receipt viewing, and receipt-to-product linking; verify that one receipt opens from multiple products and that deleting a linked receipt preserves its products.
- [ ] 3.5 Document supported OCR fields and the manual-correction flow; verify the README matches the implemented behavior.

## 4. Product inventory

- [ ] 4.1 Build the product create, edit, and delete flows with required name and purchase date and optional purchase details; verify UI and repository tests for valid and invalid input.
- [ ] 4.2 Build the product inventory and detail screens, including navigation to an associated receipt; verify list/detail UI tests and that deleting a product preserves its receipt and other linked products.
- [ ] 4.3 Document the purchase fields, per-product tracking, and shared-receipt behavior; verify the documentation matches the app and data model.

## 5. Warranty tracking and reminders

- [ ] 5.1 Implement warranty-duration calculation, explicit expiry overrides, validation, and status; verify common tests for leap years, shorter target months, expiry-day status, and invalid dates.
- [ ] 5.2 Build the warranty overview with upcoming expirations in date order and expired products shown separately; verify UI tests with upcoming, expired, and warranty-free products.
- [ ] 5.3 Implement Android and iOS local reminders at 30, 7, and 1 day before expiry, including permission handling, timezone changes, update/delete rescheduling, and 9:00 AM local scheduling; verify platform tests for each scheduling path and unavailable notification permission.
- [ ] 5.4 Document reminder timing, OS permission behavior, and the lack of remote delivery; verify the README accurately describes in-app status when notifications are unavailable.

## 6. App lock

- [ ] 6.1 Implement the shared app-lock setting, lock state, and relock-on-background rules behind a platform authentication interface; verify common tests for default-off, setting changes, failed or cancelled authentication, and relock.
- [ ] 6.2 Implement Android `BiometricPrompt` and iOS `LocalAuthentication` with device-passcode fallback and secure-device detection; verify platform tests for success, failure, passcode fallback, no device security, and device security removed after enabling.
- [ ] 6.3 Build the Settings toggle and lock screen, including locked notification deep links and hiding content from the app switcher where supported; verify UI tests that no receipt or product content is visible while locked.
- [ ] 6.4 Document app lock, its device-security requirement, and that biometric data never leaves the OS; verify the README matches the implemented behavior.

## 7. Cross-platform integration

- [ ] 7.1 Verify the capture-to-product-to-warranty journey on Android and iOS, including one receipt linked to multiple products, offline retrieval, local reminders, and app lock.
- [ ] 7.2 Run the documented Android and iOS builds and test suites; resolve failures and record the passing commands and platform results in the change summary.
