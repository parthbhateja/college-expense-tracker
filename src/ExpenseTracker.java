import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class ExpenseTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> expenses = new ArrayList<>();
        ArrayList<Double> amounts = new ArrayList<>();
        ArrayList<String> categories = new ArrayList<>();
        String choice = "";

        System.out.println("Welcome to College Expense Tracker!");

        while (!choice.equals("4")) {
            System.out.println();
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Spending Totals");
            System.out.println("4. Exit");

            System.out.print("Choose an option (1-4): ");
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
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}