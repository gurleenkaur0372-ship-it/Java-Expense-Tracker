# Java Expense Tracker

A desktop-based Expense Tracker application built using Java Swing. It allows users to manage daily expenses through a graphical user interface and stores expense records using Java object serialization.

## Features

- **Add Expenses:** Record expenses with amount, description, category, and date.
- **View Expenses:** Display all recorded expenses in a table.
- **Edit Expenses:** Update existing expense details.
- **Delete Expenses:** Remove unwanted expense records.
- **Category-wise Summary:** Calculate total spending for each category.
- **Data Persistence:** Save and load expense records using file serialization.
- **Input Validation:** Validate expense details before adding or updating records.

## Technologies Used

- Java
- Java Swing (GUI)
- Java Collections Framework (`ArrayList`, `HashMap`)
- Java Object Serialization
- Git and GitHub

## Project Structure

```text
Java-Expense-Tracker/
│
├── Expense.java
├── ExpenseManager.java
├── ExpensetrackerGUI.java
├── .gitignore
└── README.md
```

## How to Run

### Prerequisites

- Java Development Kit (JDK) installed.
- A Java-supported IDE or terminal.

### Steps

1. Clone the repository:

```bash
git clone https://github.com/gurleenkaur0372-ship-it/Java-Expense-Tracker.git
```

2. Open the project folder in your terminal.

3. Compile the Java files:

```bash
javac -d . *.java
```

4. Run the application:

```bash
java java_expense_tracker.ExpensetrackerGUI
```

## Data Storage

The application uses Java Object Serialization to store expense records in `expenses.ser`.

The expense data is saved locally when changes are made and loaded when the application starts.

## Learning Outcomes

Through this project, I practised:

- Object-Oriented Programming in Java.
- Working with Java Collections.
- Building graphical interfaces using Swing.
- Event handling and user interactions.
- File handling and object serialization.
- Version control using Git and GitHub.

## Author

**Gurleen Kaur**

GitHub: [gurleenkaur0372-ship-it](https://github.com/gurleenkaur0372-ship-it)