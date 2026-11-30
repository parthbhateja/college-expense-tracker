import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

/** A command-line college expense tracker with CSV storage and monthly budgets. */
public class ExpenseTracker {
    private static final String EXPENSE_FILE = "expenses.csv";
    private static final String BUDGET_FILE = "monthly-budget.txt";

    /** Groups all fields for a single purchase into one object. */
    private static class Expense {
        String name;
        double amount;
        String category;
        LocalDate date; // null means the old CSV did not record a date

        Expense(String name, double amount, String category, LocalDate date) {
            this.name = name;
            this.amount = amount;
            this.category = category;
            this.date = date;
        }

        String display() {
            String dateText = (date == null) ? "date unknown" : date.toString();
            return String.format("%s - $%.2f (%s) [%s]", name, amount, category, dateText);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Expense> expenses = loadExpenses();
        double monthlyBudget = loadBudget();

        System.out.println("Welcome to College Expense Tracker!");

        while (true) {
            System.out.println();
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Spending Totals");
            System.out.println("4. Exit");
            System.out.println("5. Delete Expense");
            System.out.println("6. Set Monthly Budget");
            System.out.println("7. View Monthly Budget");
            System.out.print("Choose an option (1-7): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addExpense(scanner, expenses);
                    if (monthlyBudget > 0) {
                        showMonthlyBudget(expenses, monthlyBudget);
                    }
                    break;
                case "2":
                    viewExpenses(expenses);
                    break;
                case "3":
                    viewSpendingTotals(expenses);
                    break;
                case "4":
                    saveExpenses(expenses);
                    saveBudget(monthlyBudget);
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                case "5":
                    deleteExpense(scanner, expenses);
                    break;
                case "6":
                    monthlyBudget = setMonthlyBudget(scanner);
                    showMonthlyBudget(expenses, monthlyBudget);
                    break;
                case "7":
                    showMonthlyBudget(expenses, monthlyBudget);
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    /** Adds a purchase with today's date. */
    private static void addExpense(Scanner scanner, ArrayList<Expense> expenses) {
        String name = readRequiredText(scanner, "What did you buy? ", "Purchase name");
        double amount = readPositiveAmount(scanner, "How much did it cost? $");
        String category = readRequiredText(scanner, "Category (Food, Shopping, etc.): ", "Category");
        Expense expense = new Expense(name, amount, category, LocalDate.now());
        expenses.add(expense);
        System.out.println("Expense entered: " + expense.display());
    }

    private static String readRequiredText(Scanner scanner, String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println(fieldName + " cannot be empty. Try again.");
        }
    }

    private static double readPositiveAmount(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
                System.out.println("Please enter an amount greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }

    private static void viewExpenses(ArrayList<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("Your Expenses:");
        for (Expense expense : expenses) {
            System.out.println("- " + expense.display());
        }
    }

    /** Recalculates totals after additions or deletions. */
    private static void viewSpendingTotals(ArrayList<Expense> expenses) {
        double total = 0;
        LinkedHashMap<String, Double> categoryTotals = new LinkedHashMap<>();
        for (Expense expense : expenses) {
            total += expense.amount;
            categoryTotals.put(expense.category,
                    categoryTotals.getOrDefault(expense.category, 0.0) + expense.amount);
        }
        System.out.printf("Total Spending: $%.2f%n", total);
        System.out.println("Spending by Category:");
        if (categoryTotals.isEmpty()) {
            System.out.println("No spending recorded yet.");
        }
        for (String category : categoryTotals.keySet()) {
            System.out.printf("%s: $%.2f%n", category, categoryTotals.get(category));
        }
    }

    private static void deleteExpense(Scanner scanner, ArrayList<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to delete.");
            return;
        }
        System.out.println("Select an expense to delete:");
        for (int i = 0; i < expenses.size(); i++) {
            System.out.println((i + 1) + ". " + expenses.get(i).display());
        }
        System.out.print("Enter expense number to delete: ");
        try {
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (index >= 0 && index < expenses.size()) {
                Expense removed = expenses.remove(index);
                System.out.println("Deleted: " + removed.display());
            } else {
                System.out.println("Invalid expense number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    /** A single budget limit applies to each month, resetting the spending total monthly. */
    private static double setMonthlyBudget(Scanner scanner) {
        while (true) {
            System.out.print("Enter monthly budget ($0 to turn off): $");
            String input = scanner.nextLine().trim();
            try {
                double budget = Double.parseDouble(input);
                if (Double.isFinite(budget) && budget >= 0) {
                    System.out.printf("Monthly budget %s%n",
                            budget == 0 ? "turned off." : String.format("set to $%.2f.", budget));
                    return budget;
                }
                System.out.println("Budget must be zero or greater.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid budget. Please enter a number.");
            }
        }
    }

    private static void showMonthlyBudget(ArrayList<Expense> expenses, double monthlyBudget) {
        YearMonth currentMonth = YearMonth.now();
        double spentThisMonth = 0;
        int undatedExpenses = 0;
        for (Expense expense : expenses) {
            if (expense.date == null) {
                undatedExpenses++;
            } else if (YearMonth.from(expense.date).equals(currentMonth)) {
                spentThisMonth += expense.amount;
            }
        }

        System.out.println("Monthly Budget Summary - " + currentMonth);
        System.out.printf("Spent This Month: $%.2f%n", spentThisMonth);
        if (monthlyBudget <= 0) {
            System.out.println("No monthly budget set. Choose option 6 to set one.");
        } else {
            System.out.printf("Monthly Spending Limit: $%.2f%n", monthlyBudget);
            double remaining = monthlyBudget - spentThisMonth;
            if (remaining >= 0) {
                System.out.printf("Remaining Budget: $%.2f%n", remaining);
            } else {
                System.out.printf("WARNING: You are $%.2f over your budget!%n", -remaining);
            }
        }
        if (undatedExpenses > 0) {
            System.out.println("Note: " + undatedExpenses
                    + " older expense(s) have unknown dates and are excluded from monthly totals.");
        }
    }

    /** Reads previous CSV data; old 3-column records keep an unknown date. */
    private static ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();
        File file = new File(EXPENSE_FILE);
        if (!file.exists()) {
            return expenses;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            reader.readLine(); // skip CSV header
            String line;
            while ((line = reader.readLine()) != null) {
                ArrayList<String> fields = parseCsvFields(line);
                if (fields == null || (fields.size() != 3 && fields.size() != 4)) {
                    System.out.println("Skipping invalid CSV row.");
                    continue;
                }
                try {
                    String name = fields.get(0);
                    double amount = Double.parseDouble(fields.get(1).trim());
                    String category = fields.get(2);
                    String dateText = fields.size() == 4 ? fields.get(3).trim() : "";
                    LocalDate date = dateText.isEmpty() ? null : LocalDate.parse(dateText);
                    if (!name.isBlank() && !category.isBlank()
                            && Double.isFinite(amount) && amount > 0) {
                        expenses.add(new Expense(name, amount, category, date));
                    } else {
                        System.out.println("Skipping invalid CSV row.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid CSV row.");
                }
            }
            System.out.println("Saved expenses loaded successfully!");
        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }

    /** Splits a CSV line, including names/categories containing quoted commas or quotes. */
    private static ArrayList<String> parseCsvFields(String line) {
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (c == ',' && !quoted) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(c);
            }
        }
        if (quoted) {
            return null;
        }
        fields.add(field.toString());
        return fields;
    }

    private static void saveExpenses(ArrayList<Expense> expenses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EXPENSE_FILE))) {
            writer.println("Name,Amount,Category,Date");
            for (Expense expense : expenses) {
                String name = expense.name.replace("\"", "\"\"");
                String category = expense.category.replace("\"", "\"\"");
                String dateText = (expense.date == null) ? "" : expense.date.toString();
                writer.println("\"" + name + "\"," + expense.amount + ",\""
                        + category + "\"," + dateText);
            }
            if (writer.checkError()) {
                System.out.println("Error saving expenses.");
            } else {
                System.out.println("Expenses saved successfully!");
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    private static double loadBudget() {
        File file = new File(BUDGET_FILE);
        if (!file.exists()) {
            return 0;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            double budget = Double.parseDouble(reader.readLine());
            return Double.isFinite(budget) && budget >= 0 ? budget : 0;
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not load saved budget; starting without a limit.");
            return 0;
        }
    }

    private static void saveBudget(double budget) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BUDGET_FILE))) {
            writer.println(budget);
            if (writer.checkError()) {
                System.out.println("Error saving monthly budget.");
            }
        } catch (IOException e) {
            System.out.println("Error saving monthly budget: " + e.getMessage());
        }
    }
}
