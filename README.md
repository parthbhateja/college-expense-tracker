# College Expense Tracker

A Java program I built to track college expenses and help students stay within a monthly budget.

## Project Goal

As a college student, I sometimes lose track of how much money I'm spending, especially on food and random purchases. A few small purchases here and there might not seem like much but they add up pretty quickly.

I wanted to make a simple expense tracker where I could record what I'm buying, see how much I'm spending in different categories and set a monthly budget. That way, instead of realizing I've spent too much at the end of the month, I can check how much I have left and know when I'm going over my limit.

## Features

- **Add Expenses:** Enter a purchase name, amount and category. New purchases are automatically saved with the current date
- **View Expenses:** See all previously recorded purchases
- **Spending Totals:** Check total spending and see a breakdown by category
- **Delete Expenses:** Remove a purchase if it was entered by mistake
- **Save and Load:** Expenses are saved to a CSV file, so they're still there when the program is reopened
- **Set Monthly Budget:** Choose how much you want to spend each month
- **Budget Tracking:** See how much you've spent during the current month and how much of your budget is left
- **Spending Warnings:** Get a warning when you've gone over your monthly limit
- **Input Validation:** The program checks for invalid amounts, empty entries and incorrect menu choices.okay

## How It Works

The program runs in the terminal using a simple menu. You can add expenses, look at previous purchases, check your totals, delete something or set a budget.

Each new expense is saved with its date, amount and category. The program uses that information to calculate how much you've spent during the current month.

If you set a monthly budget, it compares your spending to that limit and shows whether you're under or over it.

Expenses and budget settings are stored locally, so you don't have to start over every time you open the program.

## Tech Stack

- **Language:** Java
- **Libraries:** Scanner, ArrayList, LinkedHashMap, LocalDate and Java file I/O
- **Data Storage:** CSV file for expenses and a local text file for the monthly budget
- **Tools:** VS Code, Git and GitHub

## How to Run

You'll need Java installed on your computer. I used JDK 21 while building the project.

**1. Clone the repository:**

```bash
git clone https://github.com/parthbhateja/college-expense-tracker.git
```

**2. Open the project folder:**

```bash
cd college-expense-tracker
```

**3. Compile the program:**

```bash
javac src/ExpenseTracker.java
```

**4. Run it:**

```bash
java -cp src ExpenseTracker
```

Once it starts, you'll see this menu:

```text
Welcome to College Expense Tracker!

1. Add Expense
2. View Expenses
3. View Spending Totals
4. Exit
5. Delete Expense
6. Set Monthly Budget
7. View Monthly Budget
```

Enter a number from 1 to 7 to select an option.

## Example: Monthly Budget

Let's say I set my monthly budget to $200.

If I've spent $175, the program tells me I have $25 left. But if I spend another $50, I'll be over my budget and get a warning like this:

```text
Monthly Budget Summary
Spent This Month: $225.00
Monthly Spending Limit: $200.00
WARNING: You are $25.00 over your budget!
```

This is one of the main features I wanted to include because it makes the tracker useful for more than just recording purchases.

## System Diagram

I made this diagram during the planning stage to map out how the expense tracker would work.

![Initial System Diagram](System-Diagram.png)

## How I Built It

I started by creating the GitHub repository and setting up the Java project in VS Code.

The first thing I worked on was the menu. From there, I added the ability to enter purchases, store them in ArrayLists and display them later.

After that, I worked on calculating total spending and breaking it down by category. I also added input checks so the program wouldn't crash if someone entered something incorrectly.

One of the bigger additions was saving everything to a CSV file. Before that, all the expenses disappeared when the program closed. Once I got saving and loading working, I tested it by restarting the program multiple times.

I then added the Delete Expense feature on a separate Git branch, tested it and merged it into the main project.

Finally, I added dates and monthly budgets. This was important because I wanted the program to tell me when I was spending too much, not just how much I had already spent.

I used Git commits throughout the project to keep track of the changes I made.

## Things I'd Like to Add Later

There are still a few things I would like to improve:

- Let users set separate budgets for categories like Food, Shopping and Entertainment
- Add summaries for previous months instead of only the current month
- Allow users to edit a purchase without having to delete and re-enter it
- Add graphs to show spending over time
- Eventually make a version with a graphical interface instead of just the terminal

One limitation right now is that purchases saved before I added date tracking don't have dates attached to them. Those purchases still appear in the expense list and overall totals but they aren't counted toward a specific month's budget

## Demo Video

Demo video: https://youtu.be/NI9G3zWZKZw
