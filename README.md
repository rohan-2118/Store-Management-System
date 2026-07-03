# Store Management System (Java Swing)

A desktop GUI application for managing two types of stores — **Departments** and **Retailers** — built with core Java and Swing. It demonstrates object-oriented principles (inheritance, encapsulation, polymorphism) through a small store hierarchy, wrapped in an interactive UI.

## Features

- **Welcome screen** with an option to choose between managing a Department store or a Retailer store.
- **Department management**
  - Add a department with store details and product info (name, marked price).
  - Automatically calculate the selling price and discount based on tiered pricing rules:
    - 20% off items marked ≥ 5000
    - 10% off items marked ≥ 3000
    - 5% off items marked ≥ 1000
    - No discount below 1000
  - Display full department details in a popup.
  - Remove a department from the list.
  - Clear the form fields.
- **Retailer management**
  - Add a retailer with store details, VAT-inclusive price, online payment status, and purchase year.
  - Calculate loyalty points (1% of VAT-inclusive price) for online payments.
  - Remove a retailer's product (only allowed if no loyalty points were earned and the purchase year is 2020 or 2022).
  - Display full retailer details in a popup.
  - Clear the form fields.
- Input validation with user-friendly error dialogs for missing or malformed input.

## Project Structure

```
├── Store.java       # Base class: common store attributes and behavior
├── Department.java  # Extends Store: product pricing and discount logic
├── Retailer.java     # Extends Store: VAT pricing and loyalty point logic
└── StoreGUI.java     # Swing GUI that ties everything together (entry point)
```

### Class Overview

| Class | Responsibility |
|---|---|
| `Store` | Holds shared fields (`storeId`, `storeName`, `storeLocation`, `openingHour`, `totalSales`, `totalDiscount`) and a base `displayDetails()` method. |
| `Department` | Extends `Store`; adds product name, marked price, selling price, and sale status; computes discounts via `calculateDiscount()`. |
| `Retailer` | Extends `Store`; adds VAT-inclusive price, loyalty points, online payment flag, and purchase year; computes loyalty points and handles product removal. |
| `StoreGUI` | Builds all Swing windows, forms, and buttons, and wires up the logic for adding, calculating, displaying, removing, and clearing store records. |

## Requirements

- Java Development Kit (JDK) 8 or later
- No external dependencies — uses only the standard Java Swing/AWT libraries

## Getting Started

### Compile

```bash
javac *.java
```

### Run

```bash
java StoreGUI
```

This launches the main application window with the welcome screen. From there, choose **Add Department** or **Add Retailer** to open the corresponding management panel.

## Usage

1. Launch the app and click **Welcome to Our Store**.
2. Choose whether to manage a **Department** or a **Retailer**.
3. Fill in the required fields for the store/product.
4. Use the panel's buttons to:
   - **Add** a new record
   - **Calculate Discount / Loyalty Points**
   - **Display** the record's details
   - **Remove** a record
   - **Clear** the form

## License

This project is provided as-is for educational purposes. Add a license of your choice (e.g. MIT) if you plan to distribute it.
