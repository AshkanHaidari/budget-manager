# Personal Budget Manager - Implementation Checklist

Track your progress through each phase of the project. Check off items as you complete them!

---

## PHASE 0: Project Foundation & Structure
**Estimated Time**: 1 hour

### Setup Tasks
- [ ] Create `controllers` package in src
- [ ] Create `views` package in src
- [ ] Create `models` package (already exists, verify it)
- [ ] Create BudgetController.java in controllers package
- [ ] Create DatabaseController.java in controllers package
- [ ] Create ConsoleView.java in views package
- [ ] Create MonthlyIncome.java in models package

### Testing
- [ ] Created "Hello World" test method in ConsoleView
- [ ] Called ConsoleView method from BudgetController
- [ ] Called BudgetController from Main
- [ ] Verified message displays correctly
- [ ] All package declarations are correct

**Phase 0 Complete!** ✓

---

## PHASE 1: Model Layer - Data Structures
**Estimated Time**: 1-2 hours

### Expense.java
- [ ] Added private field: id (int)
- [ ] Added private field: amount (double)
- [ ] Added private field: category (String)
- [ ] Added private field: date (String)
- [ ] Added private field: description (String)
- [ ] Created constructor WITHOUT id (for new expenses)
- [ ] Created constructor WITH id (for database-loaded expenses)
- [ ] Created getter for each field
- [ ] Created setter for each field
- [ ] Created toString() method
- [ ] Added validation in setAmount() (reject negatives)

### MonthlyIncome.java
- [ ] Added private field: id (int)
- [ ] Added private field: month (int)
- [ ] Added private field: year (int)
- [ ] Added private field: amount (double)
- [ ] Created constructor WITHOUT id
- [ ] Created constructor WITH id
- [ ] Created getter for each field
- [ ] Created setter for each field
- [ ] Created toString() method
- [ ] Added validation in setters (month 1-12, positive amount)

### Testing
- [ ] Created Expense object in Main (without ID)
- [ ] Printed Expense using toString() - verified format
- [ ] Used setters to modify Expense
- [ ] Printed again - verified changes worked
- [ ] Created MonthlyIncome object
- [ ] Tested MonthlyIncome getters/setters
- [ ] Verified all fields are private (encapsulation)

**Phase 1 Complete!** ✓

---

## PHASE 2: View Layer - User Interface
**Estimated Time**: 2-3 hours

### ConsoleView.java Setup
- [ ] Created Scanner instance variable
- [ ] Initialized Scanner in constructor
- [ ] Ensured Scanner is NOT closed except at program end

### Display Methods
- [ ] displayMainMenu() - shows 11 menu options
- [ ] displayExpense(Expense e) - shows one expense formatted
- [ ] displayExpenseList(List<Expense> expenses) - shows table
- [ ] displayMessage(String message) - generic message
- [ ] displayError(String error) - error message
- [ ] displaySuccessMessage(String message) - success message

### Input Methods
- [ ] getUserMenuChoice() - returns validated int (1-11)
- [ ] getExpenseDetails() - returns Expense with user input
- [ ] getCategory() - returns String
- [ ] getDateRange() - returns two dates (start, end)
- [ ] getMonthAndYear() - returns month and year
- [ ] getConfirmation(String prompt) - returns boolean

### Input Validation
- [ ] getUserMenuChoice() validates input is 1-11
- [ ] getUserMenuChoice() uses hasNextInt() check
- [ ] getUserMenuChoice() calls nextLine() after nextInt()
- [ ] All input methods handle invalid input gracefully

### Formatting
- [ ] Used System.out.printf() for aligned columns
- [ ] Money displays with 2 decimal places (%.2f)
- [ ] Table headers align with data

### Testing
- [ ] displayMainMenu() shows all 11 options
- [ ] Tested getUserMenuChoice() with valid input (5)
- [ ] Tested getUserMenuChoice() with invalid input ("abc")
- [ ] Tested getUserMenuChoice() with out-of-range (15)
- [ ] getExpenseDetails() returns correct Expense object
- [ ] displayExpenseList() shows aligned table
- [ ] No Scanner newline bugs

**Phase 2 Complete!** ✓

---

## PHASE 3: Database Setup & Connection
**Estimated Time**: 2-3 hours

### SQLite JDBC Setup
- [ ] Downloaded sqlite-jdbc JAR file
- [ ] Created `lib` folder in project root
- [ ] Copied JAR to lib folder
- [ ] Added JAR to project libraries in IntelliJ
- [ ] Verified can import java.sql.*

### DatabaseController.java - Connection
- [ ] Created Connection instance variable
- [ ] Implemented connect() method
- [ ] Connection string: "jdbc:sqlite:budget.db"
- [ ] Implemented disconnect() method
- [ ] Added SQLException handling

### DatabaseController.java - Table Creation
- [ ] Implemented createTables() method
- [ ] Created expenses table SQL
- [ ] Created monthly_income table SQL
- [ ] Used "IF NOT EXISTS" in CREATE statements
- [ ] Correct data types (INTEGER, REAL, TEXT)

### DatabaseController.java - Expense Operations
- [ ] insertExpense(Expense e) implemented
- [ ] Uses PreparedStatement with placeholders (?)
- [ ] Returns generated ID and sets it on Expense object
- [ ] getAllExpenses() returns List<Expense>
- [ ] Creates Expense objects using constructor WITH id
- [ ] updateExpense(Expense e) implemented
- [ ] deleteExpense(int id) implemented

### DatabaseController.java - Income Operations
- [ ] insertOrUpdateIncome(MonthlyIncome income) implemented
- [ ] getIncome(int month, int year) implemented

### Resource Management
- [ ] All database methods use try-with-resources
- [ ] ResultSet closed properly
- [ ] PreparedStatement closed properly
- [ ] All SQLException caught and handled

### Testing
- [ ] Called connect() and createTables() from Main
- [ ] Verified budget.db created in project root
- [ ] Opened budget.db in DB Browser for SQLite
- [ ] Verified expenses table exists with correct columns
- [ ] Verified monthly_income table exists
- [ ] Tested insertExpense() - data appears in database
- [ ] Tested getAllExpenses() - retrieves inserted data
- [ ] Tested updateExpense() - changes persist
- [ ] Tested deleteExpense() - record removed

**Phase 3 Complete!** ✓

---

## PHASE 4: Controller Layer - Core CRUD Operations
**Estimated Time**: 3-4 hours

### BudgetController.java Setup
- [ ] Created ConsoleView instance variable
- [ ] Created DatabaseController instance variable
- [ ] Constructor initializes view
- [ ] Constructor initializes and connects database
- [ ] Constructor calls createTables()

### Main Application Loop
- [ ] Implemented run() method
- [ ] Loop displays menu until user exits
- [ ] Uses switch statement for menu choices
- [ ] Calls appropriate method for each choice
- [ ] Calls db.disconnect() when exiting

### Feature 1: Add Expense
- [ ] addExpense() method implemented
- [ ] Gets expense details from view
- [ ] Validates amount (positive, not too large)
- [ ] Validates date format (YYYY-MM-DD)
- [ ] Validates category (not empty)
- [ ] Inserts to database with try-catch
- [ ] Shows success or error message

### Feature 2: Edit Expense
- [ ] editExpense() method implemented
- [ ] Shows all expenses first
- [ ] Checks if list is empty
- [ ] Gets expense ID from user
- [ ] Validates ID exists
- [ ] Shows current expense details
- [ ] Gets updated values from view
- [ ] Keeps same ID
- [ ] Updates database
- [ ] Shows confirmation

### Feature 3: Delete Expense
- [ ] deleteExpense() method implemented
- [ ] Shows all expenses
- [ ] Gets expense ID
- [ ] Finds and displays expense to delete
- [ ] Asks for confirmation
- [ ] Only deletes if confirmed
- [ ] Shows success or cancellation message

### Feature 4: View All Expenses
- [ ] viewAllExpenses() method implemented
- [ ] Retrieves all expenses from database
- [ ] Handles empty list gracefully
- [ ] Displays using view.displayExpenseList()

### Feature 5: View by Category
- [ ] viewExpensesByCategory() method implemented
- [ ] Gets category from user
- [ ] Retrieves all expenses
- [ ] Filters by category (case-insensitive)
- [ ] Displays filtered list
- [ ] Calculates and shows total for category
- [ ] Handles case when no expenses in category

### Feature 6: Search by Date Range
- [ ] searchExpensesByDateRange() implemented
- [ ] Gets start and end dates
- [ ] Validates both dates
- [ ] Checks start is before end
- [ ] Filters expenses by date range
- [ ] Uses string comparison (works with YYYY-MM-DD)
- [ ] Displays results and total

### Feature 7: Sort Expenses
- [ ] sortAndViewExpenses() implemented
- [ ] Asks user for sort option (date/amount/category)
- [ ] Uses Collections.sort() with Comparator
- [ ] Sort by date (newest first)
- [ ] Sort by amount (highest first)
- [ ] Sort by category (alphabetical)
- [ ] Displays sorted list

### Feature 8: Monthly Summary
- [ ] viewMonthlySummary() implemented
- [ ] Gets month and year from user
- [ ] Filters expenses for that month/year
- [ ] Parses date strings to extract month/year
- [ ] Calculates total
- [ ] Displays expense list and total
- [ ] Optional: Shows breakdown by category

### Feature 9: Set Monthly Income
- [ ] setMonthlyIncome() implemented
- [ ] Gets month, year, and amount from user
- [ ] Validates amount is positive
- [ ] Creates or updates MonthlyIncome object
- [ ] Saves to database
- [ ] Shows confirmation

### Feature 10: Check Budget Alignment
- [ ] checkBudgetAlignment() implemented
- [ ] Gets month and year from user
- [ ] Retrieves income for that month
- [ ] Handles case when no income set
- [ ] Calculates total expenses for same month
- [ ] Compares income vs expenses
- [ ] Displays whether under/over budget
- [ ] Shows difference amount

### Validation Helper Methods
- [ ] isValidDate(String date) method created
- [ ] Checks format matches YYYY-MM-DD
- [ ] Validates month 1-12
- [ ] Validates day 1-31
- [ ] Validates year range (1900-2100)
- [ ] isValidAmount(double amount) method
- [ ] Other validation helpers as needed

### Testing
- [ ] Add expense works end-to-end
- [ ] Edit expense modifies and persists
- [ ] Delete expense removes from database
- [ ] View all displays correctly
- [ ] View by category filters properly
- [ ] Date range search works
- [ ] All three sort options work
- [ ] Monthly summary calculates correctly
- [ ] Set income saves to database
- [ ] Budget check calculates income - expenses correctly

**Phase 4 Complete!** ✓

---

## PHASE 5: Integration & Main Class
**Estimated Time**: 1 hour

### Main.java
- [ ] Updated Main.java
- [ ] Creates BudgetController instance
- [ ] Calls controller.run()
- [ ] Main method is 3-5 lines (simple!)
- [ ] Optional: Added welcome message

### End-to-End Testing
- [ ] Test: Add expense → view it → edit it → view again
- [ ] Test: Add multiple expenses → filter by category
- [ ] Test: Add expenses → sort by amount
- [ ] Test: Set income → add expenses → check budget
- [ ] Test: Delete expense → verify gone from all views
- [ ] Test: Close and reopen app → data persists

**Phase 5 Complete!** ✓

---

## PHASE 6: Refinement & Error Handling
**Estimated Time**: 2-3 hours

### Enhanced Date Validation
- [ ] Check month-specific days (Feb max 29, Apr/Jun/Sep/Nov max 30)
- [ ] Leap year check for Feb 29
- [ ] Leap year formula: (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)

### Enhanced Amount Validation
- [ ] Check max 2 decimal places
- [ ] Reasonable upper limit check

### Enhanced Category Validation
- [ ] Check not empty after trim
- [ ] Max length check (e.g., 50 characters)

### Error Handling - Database
- [ ] All database operations wrapped in try-catch
- [ ] SQLExceptions caught and user-friendly messages shown
- [ ] Connection failure handled gracefully

### Error Handling - Empty Data
- [ ] Edit with no expenses shows helpful message
- [ ] Delete with no expenses handled
- [ ] View by category with no matches shows message
- [ ] Income not set handled in budget check

### Error Handling - Invalid IDs
- [ ] Edit validates expense ID exists
- [ ] Delete validates expense ID exists
- [ ] Helpful error when ID not found

### User Experience Improvements
- [ ] Success messages are specific ("Expense added! ID: 5")
- [ ] Error messages are helpful ("Invalid date. Use YYYY-MM-DD")
- [ ] Prompts include examples
- [ ] Destructive actions require confirmation

### Code Quality
- [ ] Added JavaDoc to all public methods
- [ ] Added class-level JavaDoc comments
- [ ] Added inline comments for complex logic
- [ ] Extracted magic numbers to constants
- [ ] Created helper methods for repeated code
- [ ] Removed all debug System.out.println()

### Testing Error Scenarios
- [ ] Tested invalid input types (text for number)
- [ ] Tested empty database operations
- [ ] Tested edge dates (Feb 30, month 13)
- [ ] Tested invalid IDs
- [ ] Tested negative amounts
- [ ] Tested very large amounts
- [ ] Tested empty categories
- [ ] Tested very long text inputs

**Phase 6 Complete!** ✓

---

## PHASE 7: Testing, Documentation & Final Polish
**Estimated Time**: 2-3 hours

### Test Plan Document
- [ ] Created test plan document
- [ ] Documented test case for each feature
- [ ] Included expected vs actual results
- [ ] Marked pass/fail status
- [ ] Documented edge cases tested

### README.md
- [ ] Created README.md in project root
- [ ] Project description
- [ ] Features list (all 11 menu options)
- [ ] Technical details (Java, SQLite, MVC)
- [ ] Project structure diagram
- [ ] How to run instructions
- [ ] SQLite JDBC dependency info
- [ ] Usage examples

### User Guide
- [ ] Documented what each menu option does
- [ ] Provided usage examples for each feature
- [ ] Included common mistakes to avoid
- [ ] Added tips for best practices

### Code Documentation
- [ ] All classes have JavaDoc
- [ ] All public methods have JavaDoc
- [ ] Complex algorithms have inline comments
- [ ] No TODO or FIXME comments remaining

### Comprehensive Testing
- [ ] Unit tests: Each feature works alone
- [ ] Integration tests: Features work together
- [ ] Edge case tests: All edge cases handled
- [ ] Persistence tests: Data survives app restart
- [ ] Stress test: Added 50+ expenses, verified performance

### Final Checks
- [ ] All 11 menu options work without errors
- [ ] Data persists across app restarts
- [ ] Input validation prevents bad data
- [ ] Application never crashes from user input
- [ ] Clear MVC separation maintained (no business logic in View, no UI in Model)
- [ ] PreparedStatement used for all user input (SQL injection prevention)
- [ ] All resources closed properly (no memory leaks)
- [ ] Java naming conventions followed
- [ ] Code is readable and well-formatted
- [ ] No debug output in final version

**Phase 7 Complete!** ✓

---

## PROJECT COMPLETE! 🎉

### Final Submission Checklist
- [ ] All source code files present and compile
- [ ] README.md complete
- [ ] User guide/documentation complete
- [ ] Test plan documented
- [ ] SQLite JDBC driver included (or instructions provided)
- [ ] All required features implemented
- [ ] No crashes or unhandled exceptions
- [ ] MVC architecture properly implemented
- [ ] Database operations work correctly
- [ ] Code is well-commented and documented

---

## Learning Outcomes Achieved

By completing this project, you have:
- ✓ Mastered MVC architecture implementation
- ✓ Gained hands-on JDBC and database experience
- ✓ Applied OOP principles (encapsulation, inheritance, polymorphism)
- ✓ Developed comprehensive error handling skills
- ✓ Practiced input validation and data integrity
- ✓ Built a real-world application from scratch
- ✓ Learned professional code documentation practices
- ✓ Experienced the full software development lifecycle

**Congratulations on completing your Personal Budget Manager!**
