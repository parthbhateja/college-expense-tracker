import java.util.Scanner;
import java.util.ArrayList;

public class ExpenseTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> expenses = new ArrayList<>();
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
                    System.out.print("What did you buy? ");
                    String name = scanner.nextLine();

                    System.out.print("How much did it cost? $");
                    String amount = scanner.nextLine();

                    System.out.print("Category (Food, Shopping, etc.): ");
                    String category = scanner.nextLine();

                    expenses.add(name + " - $" + amount + " (" + category + ")");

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
                    System.out.println("View Spending Totals selected.");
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