# Library System Refactoring using Design Patterns

## 1. Overview

This project is a simple library system used to manage books and borrowing operations.
The original code had some design issues, so it was refactored to improve structure and make it easier to extend using basic Design Patterns.

## 2. Problems in the Original Code

* `LibraryService` was implemented incorrectly as a Singleton (private constructor but still used with `new`).
* Book creation was handled directly inside `Main`, which made adding new book types harder.
* There was duplicated logic between `EBook` and `PhysicalBook`.
* Borrowing rules for users were hardcoded using `if-else`, making it difficult to extend.

## 3. Refactoring Approach

### Singleton Fix

`LibraryService` was updated to correctly follow the Singleton pattern using `getInstance()`.
This ensures only one instance is used across the application.

### Factory Usage

A `BookFactory` was introduced to handle object creation.
This removes responsibility from `Main` and makes adding new book types easier.

### Template Method

Common logic such as checking availability was moved to the base `Book` class.
Subclasses now only implement their specific behavior.

### Strategy Pattern

A `BorrowingStrategy` was added to separate borrowing rules.
This allows different user types (e.g. Regular, Premium) to have different borrowing behaviors without modifying existing code.

## 4. Modified Files

* `LibraryService.java`

  * Fixed Singleton implementation
  * Reduced direct dependencies

* `Book.java`

  * Converted to abstract class
  * Added shared logic for borrowing

* `BookFactory.java`

  * Handles creation of different book types

* `User.java`

  * Integrated with Strategy Pattern

* `Main.java`

  * Simplified and removed direct object creation

* Book subclasses (`EBook`, `PhysicalBook`)

  * Removed duplicated logic
  * Focus only on specific behavior

## 5. How to Run

```bash
javac src/*.java -d out
java -cp out Main
```

## 6. Final Notes

The refactoring made the code more organized and easier to extend, especially when adding new book types or user rules.
