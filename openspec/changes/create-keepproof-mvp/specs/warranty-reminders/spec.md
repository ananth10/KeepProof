# Spec Delta

## Purpose

Help users understand which individually tracked products are covered by a warranty and receive timely local reminders before coverage expires.

## ADDED Requirements

### Requirement: Warranty expiry can be calculated or entered

The system SHALL let a user set a positive whole-number warranty duration in months, an explicit warranty expiry date on or after the product's purchase date, or both. When a duration is set without an explicit expiry date, the system SHALL calculate expiry by adding the duration to the purchase date, clamping to the last valid day when the target month is shorter. An explicit expiry date SHALL take precedence over a calculated date.

#### Scenario: Calculate warranty expiry from duration
- **WHEN** a product has a purchase date and the user saves a warranty duration without an explicit expiry date
- **THEN** the system calculates and displays the expiry date from the purchase date and duration

#### Scenario: Clamp a calculated expiry to the target month
- **WHEN** adding the warranty duration would produce a day number that does not exist in the target month
- **THEN** the system uses the target month's final calendar day as the expiry date

#### Scenario: Use an explicit expiry date
- **WHEN** a user enters an explicit expiry date and a warranty duration for the same product
- **THEN** the system uses the explicit date for warranty status and reminders

#### Scenario: Clear an explicit expiry date
- **WHEN** a user clears an explicit expiry date while a warranty duration remains
- **THEN** the system recalculates expiry from the purchase date and duration

#### Scenario: Reject an invalid warranty period
- **WHEN** a user enters a zero or negative duration, or an expiry date earlier than the purchase date
- **THEN** the system rejects the invalid warranty details and explains the correction required

### Requirement: Warranty status reflects the expiry date

The system SHALL show a product's warranty as expired after its expiry date and show the remaining whole calendar days while its warranty has not expired.

#### Scenario: Warranty is still active
- **WHEN** the current local calendar date is on or before a product's expiry date
- **THEN** the system shows the warranty as active and displays the number of calendar days until expiry

#### Scenario: Warranty has expired
- **WHEN** the current local calendar date is after a product's expiry date
- **THEN** the system shows the warranty as expired

#### Scenario: Product has no expiry date
- **WHEN** a product has neither a warranty duration nor an explicit expiry date
- **THEN** the system shows no warranty expiry and schedules no warranty reminders

### Requirement: Users can review upcoming and expired warranties

The system SHALL provide an overview of products with warranty expiry dates, ordering unexpired warranties by earliest expiry and identifying expired products separately.

#### Scenario: Review upcoming expirations
- **WHEN** a user opens the warranty overview with products that have future expiry dates
- **THEN** the system lists those products from earliest to latest expiry

#### Scenario: Review expired warranties
- **WHEN** a user opens the warranty overview with products whose expiry dates have passed
- **THEN** the system identifies those products as expired separately from upcoming expirations

### Requirement: Upcoming warranties have local reminders

The system SHALL schedule on-device notifications for a product with an upcoming expiry at 30, 7, and 1 calendar day before expiry, at 9:00 AM local time. Each reminder SHALL identify the product and its expiry date. The system SHALL NOT send reminder data to a remote service.

#### Scenario: Schedule an upcoming warranty
- **WHEN** a user saves a future warranty expiry date
- **THEN** the system schedules any remaining 30-day, 7-day, and 1-day reminders for that date

#### Scenario: Open a warranty reminder
- **WHEN** a user opens a warranty reminder
- **THEN** the system opens the corresponding product's details

#### Scenario: Expiry is less than a reminder interval away
- **WHEN** a user saves a warranty whose expiry is closer than one or more reminder intervals
- **THEN** the system schedules only reminder times that are still in the future

### Requirement: Reminder schedules follow product changes and permission

The system SHALL update or cancel a product's pending warranty reminders when its expiry changes or the product is deleted. If notification permission is unavailable, the system SHALL preserve the product and expiry and show their status in the app.

#### Scenario: Change a warranty expiry
- **WHEN** a user changes a product's warranty expiry
- **THEN** the system cancels reminders for the old expiry and schedules future reminders for the new expiry

#### Scenario: Delete a product with scheduled reminders
- **WHEN** a user deletes a product with scheduled warranty reminders
- **THEN** the system cancels that product's reminders

#### Scenario: Notifications are not permitted
- **WHEN** notification permission is denied or unavailable
- **THEN** the system retains the warranty details and continues to display warranty status in the app without claiming that a notification was scheduled
