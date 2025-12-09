import models.Category;
import models.Expense;
import models.MonthlyIncome;
import views.ConsoleView;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();

        System.out.println("==============================================");
        System.out.println("  CONSOLEVIEW COMPREHENSIVE TEST SUITE");
        System.out.println("==============================================\n");

        // TEST 1: Display Header
        System.out.println("\n--- TEST 1: displayHeader() ---");
        view.displayHeader("WELCOME TO BUDGET MANAGER");

        // TEST 2: Display Message
        System.out.println("\n--- TEST 2: displayMessage() ---");
        view.displayMessage("This is a test message!");
        view.displayMessage("Messages are working correctly.");

        // TEST 3: Display Error
        System.out.println("\n--- TEST 3: displayError() ---");
        view.displayError("This is a test error message");
        view.displayError("Invalid input detected");

        // TEST 4: Display Single Expense
        System.out.println("\n--- TEST 4: displayExpense() ---");
        Category groceries = new Category("Groceries");
        Expense testExpense = new Expense(150.50, "Whole Foods Shopping", false, groceries, new Date());
        System.out.println("Single expense:");
        view.displayExpense(testExpense);

        // TEST 5: Display Expense List
        System.out.println("\n--- TEST 5: displayExpensesList() ---");
        Category utilities = new Category("Utilities");
        Category entertainment = new Category("Entertainment");

        List<Expense> expenses = new ArrayList<>();
        expenses.add(new Expense(150.50, "Whole Foods", false, groceries, new Date()));
        expenses.add(new Expense(75.00, "Electric Bill", true, utilities, new Date()));
        expenses.add(new Expense(25.99, "Netflix", true, entertainment, new Date()));

        view.displayExpensesList(expenses);

        // TEST 6: Display Empty Expense List
        System.out.println("\n--- TEST 6: Empty Expense List ---");
        List<Expense> emptyExpenses = new ArrayList<>();
        view.displayExpensesList(emptyExpenses);

        // TEST 7: Display Single Category
        System.out.println("\n--- TEST 7: displayCategory() ---");
        System.out.println("Single category:");
        view.displayCategory(groceries);

        // TEST 8: Display Category List
        System.out.println("\n--- TEST 8: displayCategoryList() ---");
        List<Category> categories = new ArrayList<>();
        categories.add(groceries);
        categories.add(utilities);
        categories.add(entertainment);
        categories.add(new Category("Transportation"));

        view.displayCategoryList(categories);

        // TEST 9: Display Empty Category List
        System.out.println("\n--- TEST 9: Empty Category List ---");
        List<Category> emptyCategories = new ArrayList<>();
        view.displayCategoryList(emptyCategories);

        // TEST 10: Display Single Income
        System.out.println("\n--- TEST 10: displayIncome() ---");
        MonthlyIncome januaryIncome = new MonthlyIncome("January", 5000.00);
        System.out.println("Single income:");
        view.displayIncome(januaryIncome);

        // TEST 11: Display Income List
        System.out.println("\n--- TEST 11: displayIncomeList() ---");
        List<MonthlyIncome> incomes = new ArrayList<>();
        incomes.add(new MonthlyIncome("January", 5000.00));
        incomes.add(new MonthlyIncome("February", 5500.00));
        incomes.add(new MonthlyIncome("March", 5200.00));

        view.displayIncomeList(incomes);

        // TEST 12: Display Empty Income List
        System.out.println("\n--- TEST 12: Empty Income List ---");
        List<MonthlyIncome> emptyIncomes = new ArrayList<>();
        view.displayIncomeList(emptyIncomes);

        // TEST 13: Clear Screen
        System.out.println("\n--- TEST 13: clearScreen() ---");
        view.displayMessage("About to clear screen in 2 seconds...");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        view.clearScreen();
        view.displayMessage("✅ Screen cleared! (You should see this at the top)");

        // TEST 14: Close Scanner
        System.out.println("\n--- TEST 14: close() ---");
        view.close();
        view.displayMessage("✅ Scanner closed successfully");

        // FINAL SUMMARY
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  ✅ ALL CONSOLEVIEW TESTS COMPLETED!");
        System.out.println("=".repeat(50));

        System.out.println("\n📊 Tests Performed:");
        System.out.println("  ✅ displayHeader()");
        System.out.println("  ✅ displayMessage()");
        System.out.println("  ✅ displayError()");
        System.out.println("  ✅ displayExpense()");
        System.out.println("  ✅ displayExpensesList() - with data");
        System.out.println("  ✅ displayExpensesList() - empty list");
        System.out.println("  ✅ displayCategory()");
        System.out.println("  ✅ displayCategoryList() - with data");
        System.out.println("  ✅ displayCategoryList() - empty list");
        System.out.println("  ✅ displayIncome()");
        System.out.println("  ✅ displayIncomeList() - with data");
        System.out.println("  ✅ displayIncomeList() - empty list");
        System.out.println("  ✅ clearScreen()");
        System.out.println("  ✅ close()");

        System.out.println("\n📝 Note: Interactive methods (promptForString, promptForInt,");
        System.out.println("   promptForDouble, promptForBoolean, pauseForUser, displayMainMenu)");
        System.out.println("   require manual testing with user input.");

        System.out.println("\n🎉 ConsoleView Phase 10 Testing Complete!");
    }
}
