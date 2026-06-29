// File: ExpenseTrackerApp.java
// Package with multiple classes, interface, inheritance, constructors, methods, custom exception

package expenseTracker;

import java.util.Scanner;

// -------- Custom Exception --------
class InvalidExpenseException extends Exception {
    public InvalidExpenseException(String message) {
        super(message);
    }
}

// -------- Interface for Report Generation --------
interface Report {
    void generateReport();
}

// -------- Base Class --------
class Transaction {
    protected int id;
    protected String category;
    protected double amount;
    protected String date;

    public Transaction(int id, String category, double amount, String date) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public void display() {
        System.out.printf("%-5d %-12s ₹%.2f  %s%n", id, category, amount, date);
    }
}

// -------- Derived Class (Inheritance) --------
class Expense extends Transaction {
    public Expense(int id, String category, double amount, String date) {
        super(id, category, amount, date);
    }
}

// -------- Income Class --------
class Income {
    private double salary;
    private double extraIncome;

    public Income(double salary, double extraIncome) {
        this.salary = salary;
        this.extraIncome = extraIncome;
    }

    public double getTotalIncome() {
        return salary + extraIncome;
    }

    public void displayIncome() {
        System.out.printf("Salary: ₹%.2f, Extra Income: ₹%.2f, Total Income: ₹%.2f%n",
                salary, extraIncome, getTotalIncome());
    }
}

// -------- Manager Class implements Interface --------
class ExpenseManager implements Report {
    private Expense[] expenses;
    private int count;
    private Income income;

    public ExpenseManager(int size, Income income) {
        expenses = new Expense[size];
        count = 0;
        this.income = income;
    }

    // Add expense with custom exception
    public void addExpense(String category, double amount, String date) throws InvalidExpenseException {
        if (amount <= 0) {
            throw new InvalidExpenseException("Amount must be greater than zero!");
        }
        if (!category.equalsIgnoreCase("Food") &&
            !category.equalsIgnoreCase("Transport") &&
            !category.equalsIgnoreCase("Shopping")) {
            throw new InvalidExpenseException("Invalid category! Allowed: Food/Transport/Shopping");
        }
        if (count < expenses.length) {
            expenses[count++] = new Expense(count, category, amount, date);
            System.out.println("✅ Expense added successfully!");
        } else {
            throw new InvalidExpenseException("Expense list is full! Cannot add more.");
        }
    }

    public void viewExpenses() {
        if (count == 0) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("--- Expense List ---");
        System.out.printf("%-5s %-12s %-10s %s%n", "ID", "Category", "Amount", "Date");
        for (int i = 0; i < count; i++) {
            expenses[i].display();
        }
    }

    @Override
    public void generateReport() {
        if (count == 0) {
            System.out.println("No expenses to generate report.");
            return;
        }

        double totalExpense = 0;
        double highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;
        String highCat = "", lowCat = "";

        // Category totals
        double food = 0, transport = 0, shopping = 0;

        for (int i = 0; i < count; i++) {
            double amt = expenses[i].amount;
            totalExpense += amt;

            if (amt > highest) {
                highest = amt;
                highCat = expenses[i].category;
            }
            if (amt < lowest) {
                lowest = amt;
                lowCat = expenses[i].category;
            }

            if (expenses[i].category.equalsIgnoreCase("Food")) food += amt;
            else if (expenses[i].category.equalsIgnoreCase("Transport")) transport += amt;
            else if (expenses[i].category.equalsIgnoreCase("Shopping")) shopping += amt;
        }

        double totalIncome = income.getTotalIncome();
        double savings = totalIncome - totalExpense;
        double budgetLimit = 8000.0;
        double percent = (totalExpense / budgetLimit) * 100;

        System.out.println("=== Income Details ===");
        income.displayIncome();

        System.out.println("\n=== Expense Details ===");
        for (int i = 0; i < count; i++) {
            expenses[i].display();
        }

        System.out.println("\n===== Expense Summary =====");
        System.out.printf("Total Expenses: ₹%.2f%n", totalExpense);
        System.out.printf("Highest Expense: %s – ₹%.2f%n", highCat, highest);
        System.out.printf("Lowest Expense: %s – ₹%.2f%n", lowCat, lowest);
        System.out.printf("Remaining Savings: ₹%.2f%n", savings);
        System.out.printf("Budget Utilized: %.2f%% of ₹%.2f%n", percent, budgetLimit);
        if (totalExpense > budgetLimit) {
            System.out.println("❌ Warning: Overspending detected! Cut down on expenses.");
        }

        System.out.println("============================");

        System.out.println("\n===== Category-wise Report =====");
        System.out.printf("Food: ₹%.2f%n", food);
        System.out.printf("Transport: ₹%.2f%n", transport);
        System.out.printf("Shopping: ₹%.2f%n", shopping);
        System.out.println("=============================");
    }
}

// -------- Main App Class --------
public class ExpenseTrackerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Welcome Message
        System.out.println("🌟 Welcome to Personal Expense Tracker 🌟");

        // Income setup
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter Extra Income: ");
        double extra = sc.nextDouble();
        Income income = new Income(salary, extra);

        ExpenseManager manager = new ExpenseManager(50, income);

        int choice;
        do {
            System.out.println("\n--- Personal Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Generate Report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter category (Food/Transport/Shopping): ");
                        String category = sc.nextLine();
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter date (dd-mm-yyyy): ");
                        String date = sc.nextLine();
                        manager.addExpense(category, amount, date);
                        break;
                    case 2:
                        manager.viewExpenses();
                        break;
                    case 3:
                        manager.generateReport();
                        break;
                    case 4:
                        System.out.println("Thank you for using Personal Expense Tracker. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (InvalidExpenseException e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }

        } while (choice != 4);

        sc.close();
    }
}
