# Java Financial Tracker

## Overview

The Java Financial Tracker is a desktop application designed to help users manage their personal expenses, track spending habits, and stay within a monthly budget.

The application provides both a graphical user interface (GUI) built using Java Swing and a command-line interface (CLI). It allows users to add and remove expenses, organize spending by category, monitor their remaining budget, and undo or redo previous expense operations.

This project was developed to apply object-oriented programming, data structures, event-driven programming, and software development principles to a practical application.

## Features

- **Graphical User Interface:** Interactive desktop interface developed using Java Swing.
- **Command-Line Interface:** An alternative terminal-based version of the application.
- **Expense Management:** Add, remove, and view individual expenses.
- **Budget Management:** Set a monthly budget and monitor remaining funds.
- **Expense Categorization:** Group expenses by category and calculate spending totals.
- **Undo and Redo:** Reverse and restore expense operations using stack data structures.
- **Input Validation:** Validate user inputs and handle invalid entries.
- **Dynamic Updates:** Automatically update spending totals and budget information when expenses are modified.
- **Visual Budget Indicator:** A color-coded progress bar that displays budget usage.

## Application Preview

### Graphical User Interface

![Financial Tracker Dashboard](screenshots/image2.png)

The graphical interface allows users to manage expenses, monitor their budget, and interact with the application's features without using the command line.

### Input Validation

![Input Validation](screenshots/image.png)

The application provides error messages when invalid information is entered, helping prevent incorrect expense entries.

### Undo and Redo Demonstration

![Undo and Redo Demonstration](screenshots/2026-12-1005-30-03-ezgif.com-optimize.gif)

Users can reverse previous expense operations and restore undone operations. This functionality is implemented using two independent stacks.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Graphical user interface |
| Java AWT | Interface layout and event handling |
| ArrayList | Dynamic expense storage |
| HashMap | Expense categorization and spending calculations |
| Stack | Undo and redo functionality |
| Java Date/Time API | Date parsing and validation |
| Git and GitHub | Version control and source code management |

## Project Structure

```text
Java-Financial-Tracker/
├── src/
│   ├── Action.java
│   ├── App.java
│   ├── AppGUI.java
│   ├── Expense.java
│   └── ExpenseManager.java
├── screenshots/
│   ├── dashboard.png
│   ├── input-validation.png
│   └── undo-redo.gif
├── .gitignore
└── README.md
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| App.java | Handles the command-line interface and input validation methods. |
| AppGUI.java | Manages the graphical interface, event listeners, and visual updates. |
| Expense.java | Represents an individual expense containing a category, amount, and date. |
| ExpenseManager.java | Handles expense management, budget calculations, categorization, and undo/redo operations. |
| Action.java | Represents expense operations stored within the undo and redo stacks. |

## Undo and Redo Implementation

One of the main technical features of this project is its implementation of undo and redo functionality using two stack data structures.

The application maintains:

- An undo stack that stores completed expense operations.
- A redo stack that stores previously undone operations.

When an expense is added or removed, the operation is recorded in the undo stack. When the user selects undo, the application reverses the operation and transfers it to the redo stack.

Selecting redo restores the operation and transfers it back to the undo stack.

Performing a new expense operation clears the redo stack because the previous sequence of operations is no longer applicable.

This implementation demonstrates the practical use of the Last-In, First-Out (LIFO) principle.

## Budget Monitoring

The application calculates total spending and compares it against the user's established budget.

The graphical interface includes a color-coded progress indicator:

- **Green:** Less than approximately 80% of the budget used.
- **Orange:** Approaching the budget limit.
- **Red:** Budget limit reached or exceeded.

The total amount spent, remaining budget, and progress indicator are automatically updated when expenses are added, removed, undone, or redone.

## Installation and Usage

### Requirements

- Java Development Kit (JDK 17 or newer recommended)
- Git (optional, for cloning the repository)
- A terminal or Java-compatible IDE such as Visual Studio Code or IntelliJ IDEA

No external Java libraries are required.

### Clone the Repository

```bash
git clone https://github.com/bryanHFlores/Java-Financial-Tracker.git
cd Java-Financial-Tracker
```

### Compile the Application

From the root project directory, run:

```bash
javac -d bin src/Action.java src/App.java src/AppGUI.java src/Expense.java src/ExpenseManager.java
```

### Run the Graphical User Interface

```bash
java -cp bin AppGUI
```

### Run the Command-Line Interface

```bash
java -cp bin App
```

Alternatively, open the project in a Java-compatible IDE and run either `AppGUI.java` or `App.java`.

## Example Usage

1. Launch the application.
2. Enter a monthly budget.
3. Enter an expense category, amount, and date.
4. Add the expense to the tracker.
5. Monitor the total spending and remaining budget.
6. Remove unnecessary or incorrect expense entries.
7. Use the undo and redo buttons to reverse or restore previous operations.
8. Generate a spending summary organized by category.

## Programming Concepts Applied

- Object-oriented programming
- Encapsulation
- Separation of responsibilities
- Event-driven programming
- Stack data structures
- Hash maps
- Dynamic arrays
- Enumerations
- Exception handling
- Input validation
- Graphical user interface development
- Version control

## Team Development

This project was developed collaboratively as a team project, providing experience in coordinating development tasks, communicating technical decisions, debugging, and integrating different components into a working application.

The project also provided an opportunity to apply software development practices beyond individual programming exercises.

## Known Limitations

- Expenses and budgets are currently stored in memory and are not retained after the application closes.
- Category summaries are currently displayed in the console.
- Date and numerical input validation can be improved further.
- Undoing a removed expense restores the expense but may change its original position in the list.
- Financial calculations currently use the `double` data type, which may introduce floating-point precision limitations.
- Expenses are not automatically filtered or reset by month.

## Future Improvements

- Implement persistent expense storage.
- Integrate a database for long-term financial tracking.
- Add spending charts and graphical category summaries.
- Implement expense editing functionality.
- Improve input validation and error handling.
- Replace floating-point financial calculations with `BigDecimal`.
- Add monthly expense filtering and historical spending reports.
- Implement dark mode.
- Add automated unit tests.
- Improve the graphical interface and overall user experience.

## Project Purpose

The purpose of this project was to strengthen practical software development skills by building an application that addresses a real-world problem.

Developing the financial tracker provided hands-on experience with Java, graphical interfaces, data structures, application logic, and collaborative software development.

The project serves as a foundation for developing more advanced financial management applications in the future.
