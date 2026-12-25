# Library Lending System

A console-based Java application for managing a small library. It keeps track of books, magazines, DVDs and members, and handles borrowing and returning items.

## Features
- Add books, magazines and DVDs
- Register members with a borrowing limit
- Borrow and return items
- List all items and whether they are available
- View a report
- Show clear error messages, such as when an item is already borrowed

## OOP Concepts Used
- **Inheritance:** `Book`, `Magazine` and `DVD` extend `LibraryItem`
- **Polymorphism:** `displayInfo()` behaves differently for each item type
- **Encapsulation:** data is accessed through methods
- **Exception handling:** custom `LibraryException`

## How to Run
1. Open the project in IntelliJ IDEA.
2. Make sure the `OOPAssignment` folder is inside the source folder (`src`).
3. Run `Main.java`.

## Usage
Choose an option from the menu. Item IDs are generated automatically (for example, `ITEM-1`), so use that ID when borrowing or returning.
