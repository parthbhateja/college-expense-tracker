import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ExpenseTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> expenses = new ArrayList<>();
        ArrayList<String> expenseNames = new ArrayList<>();
        ArrayList<Double> amounts = new ArrayList<>();
        ArrayList<String> categories = new ArrayList<>();
        loadExpenses(expenseNames, amounts, categories, expenses);
        String choice = "";

        System.out.println("Welcome to College Expense Tracker!");

        while (!choice.equals("4")) {
            System.out.println();
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Spending Totals");
            System.out.println("4. Exit");
            System.out.println("5. Delete Expense");

            System.out.print("Choose an option (1-5): ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    String name;

                    while (true) {
                        System.out.print("What did you buy? ");
                        name = scanner.nextLine().trim();

                        if (!name.isEmpty()) {
                            break;
                        }

                        System.out.println("Purchase name cannot be empty. Try again.");
                    }

                    String amount;

                    while (true) {
                        System.out.print("How much did it cost? $");
                        amount = scanner.nextLine().trim();

                        try {
                            double price = Double.parseDouble(amount);

                            if (Double.isFinite(price) && price > 0) {
                                break;
                            }

                            System.out.println("Please enter an amount greater than 0.");
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid amount. Please enter a number.");
                        }
                    }
                    
                    
                    String category;

                    while (true) {
                        System.out.print("Category (Food, Shopping, etc.): ");
                        category = scanner.nextLine().trim();

                        if (!category.isEmpty()) {
                            break;
                        }

                        System.out.println("Category cannot be empty. Try again.");
                    }


                    expenses.add(name + " - $" + amount + " (" + category + ")");
                    expenseNames.add(name);
                    amounts.add(Double.parseDouble(amount));
                    categories.add(category);

                    System.out.println("Expense entered: " + name
                            + " - $" + amount + " (" + category + ")");
                    break;
                case "2":
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded yet.");
                    } else {
                        System.out.println("Your Expenses:");

                        for (String expense : expenses) {
                            System.out.println("- " + expense);
                        }
                    }
                    break;
                case "3":
                    double total = 0;
                    LinkedHashMap<String, Double> categoryTotals = new LinkedHashMap<>();

                    for (int i = 0; i < amounts.size(); i++) {
                        double price = amounts.get(i);
                        String type = categories.get(i);

                        total += price;
                        categoryTotals.put(type, categoryTotals.getOrDefault(type, 0.0) + price);
                    }

                    System.out.printf("Total Spending: $%.2f%n", total);

                    System.out.println("Spending by Category:");
                    for (String type : categoryTotals.keySet()) {
                        System.out.printf("%s: $%.2f%n", type, categoryTotals.get(type));
                    }
                    break;
                case "4":
                    saveExpenses(expenseNames, amounts, categories);
                    System.out.println("Goodbye!");
                    break;
                case "5":
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses to delete.");
                    } else {
                        System.out.println("Select an expense to delete:");

                        for (int i = 0; i < expenses.size(); i++) {
                            System.out.println((i + 1) + ". " + expenses.get(i));
                        }

                        System.out.print("Enter expense number to delete: ");
                        String selection = scanner.nextLine().trim();

                        try {
                            int index = Integer.parseInt(selection) - 1;

                            if (index >= 0 && index < expenses.size()) {
                                String deleted = expenses.remove(index);
                                expenseNames.remove(index);
                                amounts.remove(index);
                                categories.remove(index);

                                System.out.println("Deleted: " + deleted);
                            } else {
                                System.out.println("Invalid expense number.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                        }   
                    }
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static void loadExpenses(ArrayList<String> expenseNames,
                                     ArrayList<Double> amounts,
                                     ArrayList<String> categories,
                                     ArrayList<String> expenses) {

        File file = new File("expenses.csv");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            reader.readLine();

            String line;
            Pattern pattern = Pattern.compile(
                    "^\"((?:[^\"]|\"\")*)\",([^,]+),\"((?:[^\"]|\"\")*)\"$");

            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);

                if (!matcher.matches()) {
                    continue;
                }

                String name = matcher.group(1).replace("\"\"", "\"");
                String category = matcher.group(3).replace("\"\"", "\"");

                try {
                    double amount = Double.parseDouble(matcher.group(2));

                    if (name.isBlank() || category.isBlank()
                            || !Double.isFinite(amount) || amount <= 0) {
                        continue;
                    }

                    expenseNames.add(name);
                    amounts.add(amount);
                    categories.add(category);
                    expenses.add(name + " - $" + String.format("%.2f", amount)
                            + " (" + category + ")");

                } catch (NumberFormatException e) {
                    System.out.println("Skipping an invalid expense amount.");
                }
            }

            System.out.println("Saved expenses loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }

    private static void saveExpenses(ArrayList<String> expenseNames,
                                     ArrayList<Double> amounts,
                                     ArrayList<String> categories) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("expenses.csv"))) {
            writer.println("Name,Amount,Category");

            for (int i = 0; i < expenseNames.size(); i++) {
                String name = expenseNames.get(i).replace("\"", "\"\"");
                String category = categories.get(i).replace("\"", "\"\"");

                writer.println("\"" + name + "\"," + amounts.get(i)
                        + ",\"" + category + "\"");
            }

            System.out.println("Expenses saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }
}
