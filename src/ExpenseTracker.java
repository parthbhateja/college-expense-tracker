import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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
                    System.out.println("Add Expense selected.");
                    break;
                case "2":
                    System.out.println("View Expenses selected.");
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