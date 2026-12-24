# Proposal

## Why

Receipts are easy to lose, and people can miss warranty deadlines because purchase details and proof of purchase are scattered. KeepProof will provide one offline-first place to capture receipts, track individual products and their warranty coverage, and retrieve the supporting document when needed.

## What Changes

- Create an Android and iOS app using Kotlin Multiplatform and shared Compose UI.
- Let users capture or import a receipt, extract merchant, date, and total on-device, review and correct the results, and save the receipt locally.
- Track multiple products from one receipt as separate purchases, with individual purchase details and warranty coverage.
- Calculate a warranty expiry from a user-entered duration, while allowing an explicit expiry date to override the calculation.
- Show products and upcoming warranty expirations, schedule local reminders, and make the associated receipt available from a product.
- Offer an optional app lock that uses device biometrics or the device passcode, off by default.
- Keep receipt images and purchase data on the device for the MVP. Defer accounts, cloud sync, subscriptions, family sharing, and return-window tracking.

## Capabilities

### New Capabilities
- `receipt-library`: Capture or import, recognize, review, store, and retrieve receipts locally, including linking one receipt to multiple products.
- `purchase-inventory`: Create and manage individually tracked products with purchase details and an optional receipt.
- `warranty-reminders`: Record warranty coverage, calculate or override expiry dates, and notify users before expiration.
- `app-lock`: Optionally require device biometrics or passcode before showing app content.

### Modified Capabilities
- None.

## Impact

- New Android and iOS Kotlin Multiplatform application and shared Compose UI.
- Local persistence and receipt-image storage; on-device OCR and camera/photo-picker integrations; platform-specific local notifications and biometric authentication.
- No backend, account system, network API, or cloud storage in the MVP.
