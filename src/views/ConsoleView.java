package views;

import models.Category;
import models.Expense;
import models.MonthlyIncome;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private Scanner scanner;
    public ConsoleView() {
        scanner = new Scanner(System.in);
    }
    public void menu(){
        String text = """
                1. Add Expenses
                2. View All Expenses
                3. Add Category
                4. View All Categories
                5. Add Monthly Income
                6. View Monthly Income
                7. Exit
                """;
        System.out.println(text);
    }
    public void displayMainMenu(){
        menu();
        while(true){
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1 -> System.out.println("Add Expenses");
                case 2 -> {
                    System.out.println("View All Expenses");
                    pauseForUser();
                }
                case 3 -> System.out.println("Add Category");
                case 4 -> System.out.println("View All Categories");
                case 5 -> System.out.println("Add Monthly Income");
                case 6 -> System.out.println("View Monthly Income");
                case 7 -> System.exit(0);
                default -> System.out.println("Invalid choice");
            }
            menu();
        }
    }

    public String promptForString(String prompt){
        System.out.print(prompt);
        return scanner.nextLine();
    }
    public double promptForDouble(String prompt){
        System.out.println(prompt);
        do{
            try{
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch(InputMismatchException e){
                System.out.println("Invalid Input Please Enter:" + prompt);
                scanner.nextLine();
            }
        }while(true);
    }

    public int promptForInt(String prompt){
        System.out.println(prompt);
        do{
            try{
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch(InputMismatchException e){
                System.out.println("Invalid Input Please Enter:" + prompt);
                scanner.nextLine();
            }
        }
        while(true);
    }

    public boolean promptForBoolean(String prompt){
        System.out.println(prompt + ": y/n?");
        while (true){
            String input = scanner.nextLine().trim().toLowerCase();
            if(input.equals("y") || input.equals("yes")){
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            }else {
                System.out.println("Invalid input. Please enter y or n:");
            }
        }
    }
    public void displayExpense(Expense expense){
        System.out.printf("| %-4d | $%-8.2f | %-20s | %-12s | %-10s | %-16s |%n",
                expense.getId(),
                expense.getAmount(),
                expense.getDescription(),
                expense.getDate().toString().substring(0, 10),
                expense.getRecurring() ? "Yes" : "No",
                expense.getCategory().getName()
        );
    }
    public void displayExpensesList(List<Expense> expenseList){
        if(expenseList.isEmpty()){
            System.out.println("Expenses List is Empty");
        } else {
            displayHeader("ALL EXPENSES");

            // Print table header
            System.out.println("+" + "-".repeat(88) + "+");
            System.out.printf("| %-4s | %-9s | %-20s | %-12s | %-10s | %-16s |%n",
                    "ID", "AMOUNT", "DESCRIPTION", "DATE", "RECURRING", "CATEGORY");
            System.out.println("+" + "-".repeat(88) + "+");

            // Print each expense
            int count = 0;
            for(Expense expense : expenseList){
                displayExpense(expense);
                count ++;
            }

            // Print footer
            System.out.println("+" + "-".repeat(88) + "+");
            System.out.printf("| COUNT: %-79d |%n", count);
            System.out.println("+" + "-".repeat(88) + "+\n");
        }
    }
    public void displayMessage(String message){
        System.out.println(message);
    }

    public void displayCategory(Category category){
        System.out.printf("| %-4d | %-21s |%n", category.getId(), category.getName());
    }
    public void displayCategoryList(List<Category> categoryList){
        if(categoryList.isEmpty()){
            System.out.println("Categories List is Empty");
        }else {
            displayHeader("ALL CATEGORIES");
            // Print table header
            System.out.println("+" + "-".repeat(30) + "+");
            System.out.printf("| %-4s | %-21s |%n", "ID", "NAME");
            System.out.println("+" + "-".repeat(30) + "+");

            int count = 0;
            for(Category category : categoryList){
                displayCategory(category);
                count++;
            }
            //Print Table Footer
            System.out.println("+" + "-".repeat(30) + "+");
            System.out.printf("| COUNT: %-21d |%n", count);
            System.out.println("+" + "-".repeat(30) + "+\n");
        }

    }
    public void displayIncome(MonthlyIncome income){
        System.out.printf("| %-4d | %-8s | $%-8.2f |%n", income.getId(), income.getMonth(), income.getAmount());
    }

    public void displayIncomeList(List<MonthlyIncome> incomeList){
        if(incomeList.isEmpty()){
            System.out.println("Income List is Empty");
        }
        else {
            //HEADER
            displayHeader("ALL INCOMES");
            System.out.println("+" + "-".repeat(29) + "+");
            System.out.printf("| %-4s | %-8s | %-9s |%n","ID", "MONTH", "AMOUNT");
            System.out.println("+" + "-".repeat(29) + "+");

            int count = 0;
            for(MonthlyIncome income : incomeList){
                displayIncome(income);
                count++;
            }

            // FOOTER
            System.out.println("+" + "-".repeat(29) + "+");
            System.out.printf("| COUNT: %-20d |%n", count);
            System.out.println("+" + "-".repeat(29) + "+\n");
        }

    }
    public void clearScreen(){
        for (int i = 0; i < 50; i++) {
            System.out.print("\n");
        }
    }

    public void displayHeader(String title){
        System.out.println("\n" + "===".repeat(40));
        System.out.println(title);
        System.out.println("===".repeat(40));
    }

    public void pauseForUser(){
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    public void displayError(String error){
        System.out.println("\n❌ ERROR: " + error);
    }

    public void close(){
        scanner.close();
    }
}
