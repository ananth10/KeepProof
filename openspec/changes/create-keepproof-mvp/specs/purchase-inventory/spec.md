# Spec Delta

## Purpose

Let users keep a reliable inventory of individual purchased products and their purchase details, even when several products share a receipt.

## ADDED Requirements

### Requirement: Users can track products individually

The system SHALL let a user create a separate record for each product they want to track. Each record SHALL include a product name and purchase date and MAY include a category, merchant, price, currency, model, serial number, and notes.

#### Scenario: Add a product with required details
- **WHEN** a user saves a product with a name and purchase date
- **THEN** the system creates an individually tracked product record

#### Scenario: Add products from one transaction
- **WHEN** a user wants to track multiple products purchased in one transaction
- **THEN** the system lets the user create a separate product record for each one

### Requirement: Products can optionally reference receipts

The system SHALL let a product reference at most one saved receipt or remain unlinked to a receipt. A receipt MAY be referenced by multiple product records.

#### Scenario: Create a product without a receipt
- **WHEN** a user saves a product without selecting a receipt
- **THEN** the system saves the product with no receipt reference

#### Scenario: Attach a receipt already used by another product
- **WHEN** a user selects a receipt that is linked to another product
- **THEN** the system links the same receipt to the new product without changing the existing product

### Requirement: Users can browse products and their details

The system SHALL list saved products and let users open a product to view its saved purchase details and any linked receipt.

#### Scenario: Browse saved products
- **WHEN** a user opens the product inventory
- **THEN** the system lists the user's saved product records

#### Scenario: Open a product's details
- **WHEN** a user selects a product
- **THEN** the system displays its available purchase details and lets the user open its linked receipt if one exists

### Requirement: Product records can be changed or removed

The system SHALL let users edit and delete product records. Deleting a product SHALL NOT delete an associated receipt.

#### Scenario: Update product details
- **WHEN** a user saves changes to a product
- **THEN** the system displays and retains the updated details

#### Scenario: Delete a product linked to a receipt
- **WHEN** a user confirms deletion of a linked product
- **THEN** the system removes that product without removing the receipt or any other products linked to it

### Requirement: Product inventory is available offline

The system SHALL persist product details in app-private device storage, make saved products available without network connectivity, and SHALL NOT transmit product data to a remote service.

#### Scenario: Reopen inventory offline
- **WHEN** a user opens the product inventory without network connectivity
- **THEN** the system displays previously saved product records and their available details
