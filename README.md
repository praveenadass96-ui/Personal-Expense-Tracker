# Personal Expense Tracker
A console-based Java application to track personal expenses and generate financial reports.
## Features:
-  Set Salary and Extra Income at startup
-  Add expenses under 3 categories: Food, Transport, Shopping
-  View all recorded expenses in a formatted table
-  Generate detailed financial report:
    * Total income vs total expenses
    * Highest and lowest expense
    * Category-wise spending breakdown
    * Savings calculation
    * Budget alert if spending exceeds ₹8000
    * Custom error handling for invalid inputs.
## Java Concepts Used
- Classes and Objects
- Inheritance — `Transaction` is parent of `Expense`
- Interface — `Report` implemented by `ExpenseManager`
- Custom Exception — `InvalidExpenseException`
- Encapsulation with constructors and methods
- Arrays and Scanner for input.
## Project Structure
- expenseTracker/
└── ExpenseTrackerApp.java
## How to Run
1. javac ExpenseTrackerApp.java
2. java expenseTracker.ExpenseTrackerApp
##  Sample Output
 Welcome to Personal Expense Tracker 
 Enter Salary: 10000

Enter Extra Income: 2000
--- Personal Expense Tracker ---

1. Add Expense
2. View Expenses
3. Generate Report
4. Exit
## OOP Structure
Class/Interface         | Role                              |
|------------------------|-----------------------------------|
| Transaction            | Base class with common fields     |
| Expense                | Inherits from Transaction         |
| Income                 | Stores salary and extra income    |
| ExpenseManager         | Manages all expense operations    |
| Report (Interface)     | Forces generateReport() method    |
| InvaidExpenseException| Handles invalid expense input     |
## Note 
This project was built as part of learning Core Java and Object-Oriented Programming concepts.
## AUTHOR 
Praveena Dass
