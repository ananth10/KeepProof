# Spec Delta

## Purpose

Let users protect their receipts and purchase records with an optional device-authentication lock when they open or return to KeepProof.

## ADDED Requirements

### Requirement: Users can enable an optional app lock

The system SHALL keep app lock off by default and let users turn it on or off in Settings. Turning app lock on or off SHALL require a successful device authentication.

#### Scenario: App lock is off by default
- **WHEN** a user opens KeepProof for the first time
- **THEN** the system opens the app without requesting authentication

#### Scenario: Enable app lock
- **WHEN** a user turns on app lock and authenticates successfully
- **THEN** the system saves app lock as enabled

#### Scenario: Disable app lock
- **WHEN** a user turns off app lock and authenticates successfully
- **THEN** the system saves app lock as disabled

#### Scenario: Authentication fails while changing the setting
- **WHEN** authentication fails or is cancelled while the user is changing app lock
- **THEN** the system keeps the previous app lock setting

### Requirement: Locked app content requires authentication

When app lock is enabled, the system SHALL hide receipts, products, and warranty details until the user authenticates with device biometrics or the device passcode. The system SHALL lock the app again when it returns from the background.

#### Scenario: Open a locked app
- **WHEN** app lock is enabled and a user opens KeepProof
- **THEN** the system shows the lock screen and hides app content until authentication succeeds

#### Scenario: Authenticate with device passcode
- **WHEN** biometric authentication is unavailable or fails and the user enters the device passcode
- **THEN** the system unlocks KeepProof

#### Scenario: Return from the background
- **WHEN** app lock is enabled and KeepProof returns from the background
- **THEN** the system hides app content and requires authentication again

#### Scenario: Open a reminder while locked
- **WHEN** app lock is enabled and a user opens a warranty reminder
- **THEN** the system requires authentication before showing the corresponding product details

### Requirement: App lock requires a secure device

The system SHALL allow users to enable app lock only when the device has biometrics or a device passcode configured. Authentication SHALL stay on the device, and the system SHALL NOT store biometric data.

#### Scenario: Device has no secure lock
- **WHEN** a user tries to enable app lock on a device without biometrics or a device passcode
- **THEN** the system keeps app lock disabled and explains that device security must be set up first

#### Scenario: Device security is removed after enabling
- **WHEN** app lock is enabled and the device no longer has biometrics or a device passcode configured
- **THEN** the system turns app lock off, opens the app, and tells the user that app lock was disabled because device security is no longer set up
