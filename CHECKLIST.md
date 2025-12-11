# Budget Manager - Implementation Progress Checklist

**Current Focus:** ✅ Models Layer COMPLETE - Ready for Views & Controllers
**Last Updated:** December 8, 2025

---

## Phase 1: Complete MonthlyIncome.java ⭐

**File:** `src/models/MonthlyIncome.java`

- [x] Add `private static long idCounter = 1;` field (before line 4)
- [x] Add `private final long id;` field (after idCounter)
- [x] Modify constructor to add: `this.id = idCounter++;` as first line
- [x] Add `getId()` getter method
- [x] Add `getMonth()` getter method
- [x] Add `getAmount()` getter method
- [x] Add `setMonth(String month)` with validation for null/empty
- [x] Add `setAmount(double amount)` with validation for positive numbers
- [x] Add `toString()` method with `@Override` annotation
- [x] OPTIONAL: Modify constructor to call setters instead of direct assignment

**Status:** ✅ COMPLETED
**Completion Date:** December 8, 2025

---

## Phase 2: Add toString() to Category.java

**File:** `src/models/Category.java`

- [x] Add `toString()` method after line 27
- [x] Include `@Override` annotation
- [x] Format output to show: `Category{id=X, name='Y'}`

**Status:** ✅ COMPLETED
**Completion Date:** December 8, 2025

---

## Phase 3: Add toString() to Expense.java

**File:** `src/models/Expense.java`

- [x] Add `toString()` method after line 68
- [x] Include `@Override` annotation
- [x] Include all fields in output (id, amount, date, description, isRecurring, category)
- [x] OPTIONAL: Enhance error message in `setAmount()` on line 33
- [x] OPTIONAL: Add validation to `setDescription()`
- [x] OPTIONAL: Add validation to `setCategory()`
- [x] OPTIONAL: Add validation to `setDate()`

**Status:** ✅ COMPLETED
**Completion Date:** December 8, 2025

---

## Phase 4: Test Your Code

**File:** `src/Main.java`

- [x] Import MonthlyIncome class
- [x] Create 2+ MonthlyIncome objects and print them
- [x] Test MonthlyIncome validation with try-catch block
- [x] Create 2+ Category objects and print them
- [x] Create 1+ Expense objects with Category and print them
- [x] Verify all IDs auto-increment correctly
- [x] Verify all toString() methods show proper output
- [x] Run the program and check console output

**Status:** ✅ COMPLETED
**Completion Date:** December 8, 2025

---

## Overall Progress

**Models Layer Completion:**
- [x] Category.java basic implementation
- [x] Expense.java basic implementation
- [x] MonthlyIncome.java complete implementation
- [x] toString() methods for all models
- [x] Comprehensive testing

**Total Tasks Completed:** 27 / 27 (100%) 🎉

---

## Java Concepts Learned

Track which concepts you've mastered as you complete each phase:

- [x] **Encapsulation** - Private fields with public getters/setters
- [x] **Static Variables** - Class-level variables (idCounter)
- [x] **Instance Variables** - Object-level variables (id, month, amount)
- [x] **Final Keyword** - Immutable fields (final long id)
- [x] **Data Validation** - Input checking before assignment
- [x] **Exception Handling** - Throwing IllegalArgumentException
- [x] **Method Overriding** - toString() from Object class
- [x] **@Override Annotation** - Compiler checking for overrides
- [x] **String Validation** - Null checking and isEmpty()
- [x] **Object Relationships** - Nested objects (Expense → Category)
- [x] **DRY Principle** - Don't Repeat Yourself (constructor calling setters)

---

## Next Steps After Models Complete

Once all above tasks are complete, we'll move on to:

1. **ConsoleView Implementation** - Build the menu system and user interface
2. **BudgetController** - Implement business logic and CRUD operations
3. **DatabaseController** - Set up SQLite database integration
4. **Full Application Flow** - Connect all components in Main.java

---

## Notes & Questions

*Use this section to track any questions or observations as you work:*

-
-
-

---

## Common Mistakes to Watch For

- [x] Did you remember `static` keyword on idCounter?
- [x] Did you use `==` (compare) not `=` (assign) in validation?
- [x] Did you check for null BEFORE calling methods on strings?
- [x] Did you spell toString() correctly (lowercase 't')?
- [x] Did you include `++` when assigning idCounter to id?
- [x] Did you add `@Override` annotation to toString()?

---

## 🎉 MODELS LAYER COMPLETE! 🎉

All phases completed successfully! Your code is ready for the next stage of development.

---
---

# PART 2: CONSOLEVIEW IMPLEMENTATION (User Interface Layer)

**Current Focus:** Building the menu system and user interface
**File:** `src/views/ConsoleView.java`

---

## Phase 5: Complete Main Menu System ⭐

**File:** `src/views/ConsoleView.java`

### Tasks:

- [x] Complete the `menu()` method text block (lines 11-13) to include all menu options:
  - 1. Add Expense
  - 2. View All Expenses
  - 3. Add Category
  - 4. View All Categories
  - 5. Add Monthly Income
  - 6. View Monthly Income
  - 7. Exit
- [x] Add `System.out.println(text);` to display the menu
- [x] Create `displayMainMenu()` method that shows menu and returns user choice
- [x] Add infinite loop with `while(true)` to keep menu running
- [x] Add `int choice = scanner.nextInt();` to read user input
- [x] Add `scanner.nextLine();` after nextInt() to consume newline
- [x] Add switch statement to handle menu choices (1-7)
- [x] Add case for Exit (break out of loop)
- [x] Add default case for invalid input

**Status:** ✅ COMPLETED
**Completion Date:** December 9, 2025

---

## Phase 6: Input Helper Methods

**File:** `src/views/ConsoleView.java`

Create helper methods to get user input with validation:

- [x] Create `public String promptForString(String message)` method
  - Display message to user
  - Read and return string input using `scanner.nextLine()`
- [x] Create `public double promptForDouble(String message)` method
  - Display message to user
  - Read double input with try-catch for InputMismatchException
  - Clear scanner buffer on error with `scanner.nextLine()`
  - Re-prompt user if invalid input
- [x] Create `public int promptForInt(String message)` method
  - Display message to user
  - Read int input with try-catch for InputMismatchException
  - Clear scanner buffer on error
  - Re-prompt user if invalid input
- [x] Create `public boolean promptForBoolean(String message)` method
  - Display message (e.g., "Is this recurring? (y/n): ")
  - Read string and convert to boolean (y/yes = true, n/no = false)
  - Handle case-insensitive input

**Status:** ✅ COMPLETED
**Completion Date:** December 9, 2025

---

## Phase 7: Display Methods for Expenses

**File:** `src/views/ConsoleView.java`

Add methods to display expense information:

- [x] Add `import models.Expense;` at top of file
- [x] Add `import java.util.List;` at top of file
- [x] Create `public void displayExpense(Expense expense)` method
  - Print formatted expense details (ID, amount, date, description, recurring, category)
  - Use printf or formatted strings for alignment
- [x] Create `public void displayExpenses(List<Expense> expenses)` method
  - Check if list is empty and display "No expenses found"
  - Loop through expenses and call `displayExpense()` for each
  - Add header like "=== All Expenses ===" before list
  - BONUS: Professional table formatting with borders
- [x] Create `public void displayMessage(String message)` method
  - Simple wrapper for `System.out.println(message)`
  - Useful for success/error messages

**Status:** ✅ COMPLETED
**Completion Date:** December 9, 2025

---

## Phase 8: Display Methods for Categories and Income

**File:** `src/views/ConsoleView.java`

Add methods to display categories and income:

- [x] Add `import models.Category;` at top of file
- [x] Add `import models.MonthlyIncome;` at top of file
- [x] Create `public void displayCategory(Category category)` method
  - Print formatted category details (ID, name)
- [x] Create `public void displayCategories(List<Category> categories)` method
  - Check if list is empty and display "No categories found"
  - Loop through categories and call `displayCategory()` for each
  - Add header like "=== All Categories ==="
  - BONUS: Professional table formatting
- [x] Create `public void displayIncome(MonthlyIncome income)` method
  - Print formatted income details (ID, month, amount)
- [x] Create `public void displayIncomes(List<MonthlyIncome> incomes)` method
  - Check if list is empty and display "No income records found"
  - Loop through incomes and call `displayIncome()` for each
  - Add header like "=== Monthly Income Records ==="
  - BONUS: Professional table formatting

**Status:** ✅ COMPLETED
**Completion Date:** December 9, 2025

---

## Phase 9: Additional UI Helper Methods

**File:** `src/views/ConsoleView.java`

Add utility methods for better user experience:

- [x] Create `public void clearScreen()` method
  - Print multiple newlines (or use ANSI codes if advanced)
  - Helps keep interface clean
- [x] Create `public void displayHeader(String title)` method
  - Print title with decorative borders
  - Example: "========== ADD EXPENSE =========="
- [x] Create `public void pauseForUser()` method
  - Display "Press Enter to continue..."
  - Wait for user to press Enter using `scanner.nextLine()`
- [x] Create `public void displayError(String error)` method
  - Print error message in a formatted way
  - Example: "ERROR: " + error
- [x] Add `public void close()` method
  - Close the scanner: `scanner.close()`
  - Should be called when program exits

**Status:** ✅ COMPLETED
**Completion Date:** December 9, 2025

---

## Phase 10: Test ConsoleView

**File:** `src/Main.java`

Test all ConsoleView methods to ensure they work:

- [x] Create ConsoleView instance
- [x] Test `displayMainMenu()` - verify menu displays correctly
- [x] Test `promptForString()` - enter various strings (manual testing required)
- [x] Test `promptForInt()` - try valid and invalid inputs (manual testing required)
- [x] Test `promptForDouble()` - try valid and invalid inputs (manual testing required)
- [x] Test `promptForBoolean()` - try y/n/yes/no inputs (manual testing required)
- [x] Test `displayExpense()` with sample Expense object
- [x] Test `displayExpenses()` with List of Expense objects
- [x] Test `displayCategory()` with sample Category object
- [x] Test `displayCategories()` with List of Category objects
- [x] Test `displayIncome()` with sample MonthlyIncome object
- [x] Test all helper methods (displayHeader, displayError, etc.)
- [x] Verify scanner closes properly with `close()` method

**Status:** ✅ COMPLETED
**Completion Date:** December 9, 2025

---

## Overall Progress - ConsoleView Layer

**ConsoleView Completion:**
- [x] Main menu system with navigation
- [x] Input helper methods with validation
- [x] Display methods for expenses
- [x] Display methods for categories and income
- [x] Additional UI helper methods
- [x] Comprehensive testing

**Total Tasks Completed:** 48 / 48 (100%) 🎉

---

## Java Concepts Learned - ConsoleView

Track which concepts you've mastered in this section:

- [x] **Scanner Class** - Reading user input from console
- [x] **Input Validation** - Handling invalid user input gracefully
- [x] **Exception Handling** - Try-catch for InputMismatchException
- [x] **Switch Statements** - Menu option routing
- [x] **Loops (while/for)** - Menu loop and list iteration
- [x] **List Interface** - Working with List<T> collections
- [x] **String Formatting** - printf and formatted output
- [x] **Method Design** - Breaking UI into reusable methods
- [x] **User Experience** - Clear messages and prompts
- [x] **Resource Management** - Closing Scanner properly

---

## Common Mistakes to Watch For - ConsoleView

- [x] Did you call `scanner.nextLine()` after `nextInt()` or `nextDouble()`?
- [x] Did you add try-catch blocks for InputMismatchException?
- [x] Did you check if lists are empty before iterating?
- [x] Did you close the scanner when program exits?
- [x] Did you handle both upper and lowercase input for boolean prompts?
- [x] Did you add clear error messages for invalid input?
- [x] Did you test all menu options?

---

## 🎉 CONSOLEVIEW LAYER COMPLETE! 🎉

All phases completed successfully! Your ConsoleView implementation is excellent with professional formatting and robust error handling.

**Phases 5-10 Status: ✅ COMPLETED**
- Phase 5: Main Menu System ✅
- Phase 6: Input Helper Methods ✅
- Phase 7: Display Methods for Expenses ✅
- Phase 8: Display Methods for Categories & Income ✅
- Phase 9: Additional UI Helper Methods ✅
- Phase 10: Comprehensive Testing ✅

---
---

# PART 3: CONTROLLER LAYER IMPLEMENTATION

**Current Focus:** Building DatabaseController and BudgetController for complete MVC architecture
**Architecture:** Three-Layer (View → BudgetController → DatabaseController → SQLite Database)

---

## Phase 11: DatabaseController Setup & Schema ⭐

**File:** `src/controllers/DatabaseController.java` (NEW FILE TO CREATE)

### Tasks:

- [ ] Create `controllers` package and `DatabaseController.java` file
- [ ] Add package declaration: `package controllers;`
- [ ] Add imports: `java.sql.*`, `java.util.*`, `java.text.SimpleDateFormat`
- [ ] Add import for models: `import models.*;`
- [ ] Add constant field: `private static final String DB_URL = "jdbc:sqlite:budget_manager.db";`
- [ ] Add field: `private Connection connection;`
- [ ] Create constructor `public DatabaseController()` that calls `connect()` and `initializeDatabase()`
- [ ] Implement `private void connect()` method:
  - Use `DriverManager.getConnection(DB_URL)`
  - Wrap in try-catch for SQLException
  - Store in connection field
- [ ] Implement `public void disconnect()` method:
  - Close connection if not null
  - Handle SQLException
- [ ] Implement `private void initializeDatabase()` method to create tables:
  - CREATE TABLE IF NOT EXISTS categories (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL UNIQUE)
  - CREATE TABLE IF NOT EXISTS monthly_income (id INTEGER PRIMARY KEY AUTOINCREMENT, month TEXT NOT NULL UNIQUE, amount REAL NOT NULL)
  - CREATE TABLE IF NOT EXISTS expenses (id INTEGER PRIMARY KEY AUTOINCREMENT, amount REAL NOT NULL, date TEXT NOT NULL, description TEXT, is_recurring INTEGER NOT NULL, category_id INTEGER NOT NULL, FOREIGN KEY (category_id) REFERENCES categories(id))
  - Use Statement.executeUpdate() for each CREATE TABLE
  - Wrap in try-catch for SQLException

**Status:** Not Started
**Estimated Time:** 45-60 minutes

---

## Phase 12: DatabaseController - Category CRUD Operations

**File:** `src/controllers/DatabaseController.java`

### Tasks:

- [ ] **CREATE:** Implement `public long addCategory(String name)`:
  - SQL: INSERT INTO categories (name) VALUES (?)
  - Use PreparedStatement
  - Return generated key using getGeneratedKeys()
  - Handle unique constraint violation (duplicate names)
- [ ] **READ:** Implement `public Category getCategoryById(long id)`:
  - SQL: SELECT id, name FROM categories WHERE id = ?
  - Return Category object or null
- [ ] **READ:** Implement `public List<Category> getAllCategories()`:
  - SQL: SELECT id, name FROM categories
  - Return List of Category objects
  - Return empty list if no categories
- [ ] **UPDATE:** Implement `public void updateCategory(long id, String newName)`:
  - SQL: UPDATE categories SET name = ? WHERE id = ?
  - Use PreparedStatement
  - Handle SQLException
- [ ] **DELETE:** Implement `public boolean deleteCategory(long id)`:
  - SQL: DELETE FROM categories WHERE id = ?
  - Return true if deleted, false if not found
  - Will fail if category has expenses (foreign key constraint)

**Status:** Not Started
**Estimated Time:** 40-50 minutes

---

## Phase 13: DatabaseController - MonthlyIncome CRUD Operations

**File:** `src/controllers/DatabaseController.java`

### Tasks:

- [ ] **CREATE:** Implement `public long addIncome(String month, double amount)`:
  - SQL: INSERT INTO monthly_income (month, amount) VALUES (?, ?)
  - Return generated key
  - Handle unique constraint on month
- [ ] **READ:** Implement `public MonthlyIncome getIncomeById(long id)`:
  - SQL: SELECT id, month, amount FROM monthly_income WHERE id = ?
  - Return MonthlyIncome object or null
- [ ] **READ:** Implement `public List<MonthlyIncome> getAllIncome()`:
  - SQL: SELECT id, month, amount FROM monthly_income
  - Return List of MonthlyIncome objects
- [ ] **READ:** Implement `public MonthlyIncome getIncomeByMonth(String month)`:
  - SQL: SELECT id, month, amount FROM monthly_income WHERE month = ?
  - Return MonthlyIncome object or null
- [ ] **UPDATE:** Implement `public void updateIncome(long id, String month, double amount)`:
  - SQL: UPDATE monthly_income SET month = ?, amount = ? WHERE id = ?
- [ ] **DELETE:** Implement `public boolean deleteIncome(long id)`:
  - SQL: DELETE FROM monthly_income WHERE id = ?
  - Return success/failure

**Status:** Not Started
**Estimated Time:** 40-50 minutes

---

## Phase 14: DatabaseController - Expense CRUD Operations

**File:** `src/controllers/DatabaseController.java`

### Tasks:

- [ ] **CREATE:** Implement `public long addExpense(double amount, String description, boolean isRecurring, long categoryId, Date date)`:
  - SQL: INSERT INTO expenses (amount, date, description, is_recurring, category_id) VALUES (?, ?, ?, ?, ?)
  - Convert Date to String using dateToString() helper
  - Convert boolean to INTEGER (isRecurring ? 1 : 0)
  - Return generated key
- [ ] **READ:** Implement `public Expense getExpenseById(long id)`:
  - SQL: SELECT e.id, e.amount, e.date, e.description, e.is_recurring, c.id, c.name FROM expenses e JOIN categories c ON e.category_id = c.id WHERE e.id = ?
  - Build Category object from results
  - Build Expense object with Category
  - Convert date STRING to Date
  - Convert INTEGER to boolean
- [ ] **READ:** Implement `public List<Expense> getAllExpenses()`:
  - SQL: SELECT e.id, e.amount, e.date, e.description, e.is_recurring, c.id, c.name FROM expenses e JOIN categories c ON e.category_id = c.id
  - Return List of Expense objects
- [ ] **READ:** Implement `public List<Expense> getExpensesByCategory(long categoryId)`:
  - SQL: Similar to getAllExpenses but with WHERE e.category_id = ?
- [ ] **UPDATE:** Implement `public void updateExpense(long id, double amount, String description, boolean isRecurring, long categoryId, Date date)`:
  - SQL: UPDATE expenses SET amount = ?, date = ?, description = ?, is_recurring = ?, category_id = ? WHERE id = ?
  - Convert types appropriately
- [ ] **DELETE:** Implement `public boolean deleteExpense(long id)`:
  - SQL: DELETE FROM expenses WHERE id = ?
  - Return success/failure

**Status:** Not Started
**Estimated Time:** 60-75 minutes

---

## Phase 15: DatabaseController - Helper Methods

**File:** `src/controllers/DatabaseController.java`

### Tasks:

- [ ] Implement `private String dateToString(Date date)`:
  - Use SimpleDateFormat with pattern "yyyy-MM-dd"
  - Convert Java Date to SQL-compatible string
  - Return formatted string
- [ ] Implement `private Date stringToDate(String dateStr)`:
  - Use SimpleDateFormat with pattern "yyyy-MM-dd"
  - Parse string to Date
  - Handle ParseException
  - Return Date object
- [ ] Implement `private Category resultSetToCategory(ResultSet rs)`:
  - Extract id and name from ResultSet
  - Create and return new Category object
  - Handle SQLException
- [ ] Implement `private MonthlyIncome resultSetToIncome(ResultSet rs)`:
  - Extract id, month, amount from ResultSet
  - Create and return new MonthlyIncome object
- [ ] Implement `private Expense resultSetToExpense(ResultSet rs)`:
  - Extract all expense fields AND category fields from ResultSet
  - Create Category object first
  - Create Expense object with Category
  - Convert date and isRecurring appropriately
- [ ] OPTIONAL: Implement `public void clearAllData()`:
  - DELETE FROM expenses
  - DELETE FROM monthly_income
  - DELETE FROM categories
- [ ] OPTIONAL: Implement `public int getExpenseCount()`:
  - SQL: SELECT COUNT(*) FROM expenses
- [ ] OPTIONAL: Implement `public int getCategoryCount()`:
  - SQL: SELECT COUNT(*) FROM categories

**Status:** Not Started
**Estimated Time:** 30-40 minutes

---

## Phase 16: BudgetController Setup

**File:** `src/controllers/BudgetController.java` (NEW FILE TO CREATE)

### Tasks:

- [ ] Create `BudgetController.java` in controllers package
- [ ] Add package declaration: `package controllers;`
- [ ] Add imports for models and java.util.*
- [ ] Add field: `private DatabaseController dbController;`
- [ ] Create constructor `public BudgetController()`:
  - Initialize dbController = new DatabaseController()
  - Handle any exceptions
- [ ] Implement `public void close()`:
  - Call dbController.disconnect()
  - Handle exceptions

**Status:** Not Started
**Estimated Time:** 10-15 minutes

---

## Phase 17: BudgetController - Category Management

**File:** `src/controllers/BudgetController.java`

### Tasks:

- [ ] Implement `public void addCategory(String name)`:
  - Validate name is not null or empty
  - Call dbController.addCategory(name)
  - Catch SQLException and handle duplicates
  - Throw IllegalArgumentException for invalid input
- [ ] Implement `public List<Category> getAllCategories()`:
  - Return dbController.getAllCategories()
  - Handle SQLException
- [ ] Implement `public Category getCategoryById(long id)`:
  - Return dbController.getCategoryById(id)
  - Handle SQLException
- [ ] Implement `public void updateCategory(long id, String newName)`:
  - Validate newName
  - Call dbController.updateCategory(id, newName)
  - Handle SQLException
- [ ] Implement `public boolean deleteCategory(long id)`:
  - Check if category is in use (get expenses by category)
  - If in use, throw exception or return false
  - Call dbController.deleteCategory(id)
  - Return success/failure

**Status:** Not Started
**Estimated Time:** 30-40 minutes

---

## Phase 18: BudgetController - Income Management

**File:** `src/controllers/BudgetController.java`

### Tasks:

- [ ] Implement `public void addMonthlyIncome(String month, double amount)`:
  - Validate month and amount (amount > 0)
  - Call dbController.addIncome(month, amount)
  - Handle SQLException for duplicates
- [ ] Implement `public List<MonthlyIncome> getAllIncome()`:
  - Return dbController.getAllIncome()
- [ ] Implement `public MonthlyIncome getIncomeById(long id)`:
  - Return dbController.getIncomeById(id)
- [ ] Implement `public MonthlyIncome getIncomeByMonth(String month)`:
  - Return dbController.getIncomeByMonth(month)
- [ ] Implement `public void updateIncome(long id, String month, double amount)`:
  - Validate inputs
  - Call dbController.updateIncome(id, month, amount)
- [ ] Implement `public boolean deleteIncome(long id)`:
  - Call dbController.deleteIncome(id)
  - Return success/failure

**Status:** Not Started
**Estimated Time:** 30-40 minutes

---

## Phase 19: BudgetController - Expense Management

**File:** `src/controllers/BudgetController.java`

### Tasks:

- [ ] Implement `public void addExpense(double amount, String description, boolean isRecurring, long categoryId, Date date)`:
  - Validate amount > 0
  - Validate categoryId exists (call dbController.getCategoryById)
  - Validate date is not null
  - Call dbController.addExpense(...)
  - Handle SQLException
- [ ] Implement `public List<Expense> getAllExpenses()`:
  - Return dbController.getAllExpenses()
- [ ] Implement `public Expense getExpenseById(long id)`:
  - Return dbController.getExpenseById(id)
- [ ] Implement `public List<Expense> getExpensesByCategory(long categoryId)`:
  - Return dbController.getExpensesByCategory(categoryId)
- [ ] Implement `public void updateExpense(long id, double amount, String description, boolean isRecurring, long categoryId, Date date)`:
  - Validate inputs
  - Verify category exists
  - Call dbController.updateExpense(...)
- [ ] Implement `public boolean deleteExpense(long id)`:
  - Call dbController.deleteExpense(id)
  - Return success/failure

**Status:** Not Started
**Estimated Time:** 40-50 minutes

---

## Phase 20: BudgetController - Calculations & Reporting

**File:** `src/controllers/BudgetController.java`

### Tasks:

- [ ] Implement `public double getTotalExpenses()`:
  - Get all expenses from database
  - Sum their amounts
  - Return total
- [ ] Implement `public double getTotalIncome()`:
  - Get all income from database
  - Sum their amounts
  - Return total
- [ ] Implement `public double getBalance()`:
  - Calculate: getTotalIncome() - getTotalExpenses()
  - Return balance
- [ ] Implement `public Map<Category, Double> getExpensesByCategory()`:
  - Get all expenses
  - Group by category and sum amounts
  - Return Map of Category to Total Amount
- [ ] Implement `public double getExpensesForCategory(long categoryId)`:
  - Get expenses by category
  - Sum amounts
  - Return total
- [ ] Implement `public String getBudgetStatus()`:
  - Get balance
  - Return "Over Budget" if negative
  - Return "Balanced" if zero
  - Return "Under Budget" if positive
  - Include amounts in message

**Status:** Not Started
**Estimated Time:** 35-45 minutes

---

## Phase 21: BudgetController - Validation (Optional but Recommended)

**File:** `src/controllers/BudgetController.java`

### Tasks:

- [ ] Implement `private boolean isValidAmount(double amount)`:
  - Return true if amount > 0
- [ ] Implement `private boolean isValidName(String name)`:
  - Return true if name is not null and not empty
- [ ] Implement `private boolean isValidMonth(String month)`:
  - Return true if month is not null and not empty
- [ ] Implement `private boolean categoryExists(long id)`:
  - Call dbController.getCategoryById(id)
  - Return true if not null
- [ ] Use validation methods in add/update methods throughout BudgetController

**Status:** Not Started
**Estimated Time:** 20-30 minutes

---

## Phase 22: Integration - Wire Controllers to ConsoleView

**File:** `src/Main.java`

### Tasks:

- [ ] Remove old test code from Main.java
- [ ] Create BudgetController instance: `BudgetController controller = new BudgetController();`
- [ ] Create ConsoleView instance: `ConsoleView view = new ConsoleView();`
- [ ] Move `view.displayMainMenu()` into a proper menu loop
- [ ] **Implement Case 1: Add Expense**
  - Get and display all categories using controller.getAllCategories()
  - Prompt user for category ID
  - Prompt for amount, description, isRecurring, date
  - Call controller.addExpense(...)
  - Display success message or error
- [ ] **Implement Case 2: View All Expenses**
  - Call controller.getAllExpenses()
  - Pass list to view.displayExpensesList()
- [ ] **Implement Case 3: Add Category**
  - Prompt for category name
  - Call controller.addCategory(name)
  - Display success message or error
- [ ] **Implement Case 4: View All Categories**
  - Call controller.getAllCategories()
  - Pass to view.displayCategoryList()
- [ ] **Implement Case 5: Add Monthly Income**
  - Prompt for month and amount
  - Call controller.addMonthlyIncome(month, amount)
  - Display success message or error
- [ ] **Implement Case 6: View Monthly Income**
  - Call controller.getAllIncome()
  - Pass to view.displayIncomeList()
- [ ] **Implement Case 7: Exit**
  - Call controller.close()
  - Call view.close()
  - Display goodbye message
  - System.exit(0)
- [ ] Add try-catch blocks around all controller calls
- [ ] Display errors using view.displayError()
- [ ] Add view.pauseForUser() after operations
- [ ] Redisplay menu after each operation

**Status:** Not Started
**Estimated Time:** 60-90 minutes

---

## Phase 23: Testing Complete Application

**Tasks:**

- [ ] **Test Database Creation**
  - Run program
  - Verify budget_manager.db file created in project root
  - Check file is not empty
- [ ] **Test Category Operations**
  - Add 3-4 categories (Groceries, Utilities, Entertainment, Transportation)
  - View all categories - verify they display
  - Exit and restart program
  - View categories again - verify persistence
- [ ] **Test Income Operations**
  - Add income for January, February, March
  - View all income
  - Exit and restart
  - Verify income persisted
- [ ] **Test Expense Operations**
  - Add expenses with different categories
  - Add both recurring and non-recurring expenses
  - View all expenses
  - Verify category names display correctly
  - Exit and restart
  - Verify expenses persisted with categories
- [ ] **Test Data Relationships**
  - Try to add expense with invalid category ID
  - Verify error handling
  - Try to delete category that has expenses
  - Verify it's prevented
- [ ] **Test Edge Cases**
  - Try adding duplicate category name
  - Try adding duplicate month for income
  - Try negative amounts
  - Try zero amounts
  - Verify all validation works
- [ ] **Test Complete Workflow**
  - Delete budget_manager.db
  - Start fresh
  - Add categories → Add income → Add expenses
  - View all data
  - Exit and restart
  - Verify everything persisted correctly

**Status:** Not Started
**Estimated Time:** 45-60 minutes

---

## Phase 24: Extended Features (Optional)

**File:** `src/Main.java` and controllers

### Optional Tasks to Add:

- [ ] Add menu option: Delete Expense
- [ ] Add menu option: Delete Category (with confirmation)
- [ ] Add menu option: Update Expense
- [ ] Add menu option: View Budget Summary
  - Display total income
  - Display total expenses
  - Display balance
  - Display budget status
- [ ] Add menu option: View Expenses by Category
- [ ] Add menu option: Search Expenses
- [ ] Add helper method: Load sample data for testing
- [ ] Improve date input (use current date as default)
- [ ] Add data export (CSV or text file)

**Status:** Not Started (Optional)

---

## Overall Progress - Controller Layer

**Controller Layer Completion:**
- [ ] DatabaseController - Setup & Schema (Phase 11)
- [ ] DatabaseController - Category CRUD (Phase 12)
- [ ] DatabaseController - Income CRUD (Phase 13)
- [ ] DatabaseController - Expense CRUD (Phase 14)
- [ ] DatabaseController - Helper Methods (Phase 15)
- [ ] BudgetController - Setup (Phase 16)
- [ ] BudgetController - Category Management (Phase 17)
- [ ] BudgetController - Income Management (Phase 18)
- [ ] BudgetController - Expense Management (Phase 19)
- [ ] BudgetController - Calculations (Phase 20)
- [ ] BudgetController - Validation (Phase 21)
- [ ] Integration with ConsoleView (Phase 22)
- [ ] Comprehensive Testing (Phase 23)

**Total Tasks Completed:** 0 / 140+ (0%)

---

## Database Schema Reference

```sql
-- Categories Table
CREATE TABLE IF NOT EXISTS categories (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL UNIQUE
);

-- Monthly Income Table
CREATE TABLE IF NOT EXISTS monthly_income (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    month TEXT NOT NULL UNIQUE,
    amount REAL NOT NULL
);

-- Expenses Table
CREATE TABLE IF NOT EXISTS expenses (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    amount REAL NOT NULL,
    date TEXT NOT NULL,
    description TEXT,
    is_recurring INTEGER NOT NULL,
    category_id INTEGER NOT NULL,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE RESTRICT
);
```

---

## Java Concepts to Learn - Controllers

Track which concepts you'll master in this section:

- [ ] **JDBC** - Java Database Connectivity
- [ ] **SQL** - Structured Query Language (CREATE, INSERT, SELECT, UPDATE, DELETE)
- [ ] **PreparedStatement** - Parameterized queries to prevent SQL injection
- [ ] **ResultSet** - Processing query results
- [ ] **Connection Management** - Opening and closing database connections
- [ ] **Three-Layer Architecture** - View, Business Logic, Data Access separation
- [ ] **Data Persistence** - Saving data permanently
- [ ] **Foreign Keys** - Relational database constraints
- [ ] **Exception Handling** - SQLException, ParseException
- [ ] **Date Formatting** - SimpleDateFormat
- [ ] **Type Conversion** - Java types to SQL types and back

---

## Common Mistakes to Watch For - Controllers

- [ ] Did you close database connections properly?
- [ ] Did you use PreparedStatement (not Statement) to prevent SQL injection?
- [ ] Did you call getGeneratedKeys() to get auto-generated IDs?
- [ ] Did you handle SQLException in all database methods?
- [ ] Did you convert Date to String and back correctly?
- [ ] Did you convert boolean to INTEGER (0/1) for SQLite?
- [ ] Did you JOIN tables when getting expenses to include category data?
- [ ] Did you validate inputs before calling database methods?
- [ ] Did you test data persistence (exit and restart)?
- [ ] Did you handle foreign key constraints properly?

---

**🎯 Your Implementation Goal:** Build a complete, production-ready budget tracking application with persistent storage, business logic, and a clean three-layer architecture!

**When you finish all controller tasks, test thoroughly and you'll have a fully functional application!**
