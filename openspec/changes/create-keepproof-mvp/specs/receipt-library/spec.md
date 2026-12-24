# Spec Delta

## Purpose

Give users a private, dependable place to capture proof of purchase, correct recognized receipt details, and retrieve a receipt from the products it supports.

## ADDED Requirements

### Requirement: Users can add receipt images

The system SHALL let users capture a receipt with the device camera or import an image from the device. Users SHALL be able to cancel before saving without creating a receipt.

#### Scenario: Capture a receipt
- **WHEN** a user captures a receipt and saves it
- **THEN** the system stores the image and creates a receipt record

#### Scenario: Import a receipt image
- **WHEN** a user selects an existing image and saves it
- **THEN** the system stores the image and creates a receipt record

#### Scenario: Cancel receipt capture
- **WHEN** a user cancels before saving a captured or imported image
- **THEN** the system creates no receipt record

### Requirement: On-device recognition is reviewed before saving

The system SHALL extract the merchant, purchase date, and total amount from a receipt image on-device and present extracted values for user review and correction before saving them as receipt details. Users SHALL be able to save a receipt when recognition fails or returns incomplete values by entering or leaving its details manually.

#### Scenario: Confirm recognized receipt details
- **WHEN** on-device recognition returns receipt details
- **THEN** the system presents those details for review and saves them only after the user confirms

#### Scenario: Correct recognized receipt details
- **WHEN** a user edits a recognized detail before confirming
- **THEN** the system saves the user's corrected value

#### Scenario: Recognition is incomplete or fails
- **WHEN** recognition returns incomplete details or no details
- **THEN** the user can enter available details and save the receipt without successful recognition

### Requirement: Receipts can be retrieved and linked to products

The system SHALL store each receipt with zero or more individually tracked products and let users open a linked receipt from a product. A product SHALL be linked to no more than one receipt.

#### Scenario: Link one receipt to multiple products
- **WHEN** a user links multiple products to the same receipt
- **THEN** each product opens the shared receipt image and receipt details

#### Scenario: Open a product's receipt
- **WHEN** a user opens the receipt linked to a product
- **THEN** the system displays the stored image and available receipt details

#### Scenario: Receipt has no linked products
- **WHEN** a user saves a receipt without linking a product
- **THEN** the receipt remains available in the receipt library

### Requirement: Receipt data remains local and under user control

The system SHALL store receipt images and details in app-private device storage and SHALL NOT transmit them to a remote service. When a user deletes a receipt, the system SHALL remove its image and details and clear links to it without deleting linked product records.

#### Scenario: Retrieve a receipt while offline
- **WHEN** a user opens a saved receipt without network connectivity
- **THEN** the system displays its locally stored image and details

#### Scenario: Delete a linked receipt
- **WHEN** a user confirms deletion of a receipt linked to products
- **THEN** the system deletes the receipt image and details, clears those product links, and preserves the products
