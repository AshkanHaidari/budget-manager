# Personal Budget Manager - Quick Reference Guide

Quick lookup for key concepts, code patterns, and troubleshooting tips.

---

## MVC Architecture Quick Reference

### What Goes Where

**Models** (`models/` package)
```
✓ Private fields (data)
✓ Constructors
✓ Getters and setters
✓ toString() method
✓ Simple validation in setters

✗ System.out.println()
✗ Scanner or user input
✗ Database operations
✗ Business logic
```

**Views** (`views/` package)
```
✓ Scanner for input
✓ System.out.println() for output
✓ Menu displays
✓ Input prompts
✓ Format validation (is it a number?)

✗ Business logic
✗ Database operations
✗ Business rule validation (is amount positive?)
✗ Calculations
```

**Controllers** (`controllers/` package)
```
✓ Business logic
✓ Input validation (business rules)
✓ Database operations
✓ Calculations
✓ Coordinating View and Model

✗ Direct user input/output (use View)
✗ Data structure definitions (use Model)
```

---

## Scanner - The Complete Guide

### The Scanner Bug and Fix

**THE BUG:**
```java
int num = scanner.nextInt();        // User types: 5[ENTER]
String text = scanner.nextLine();   // Gets empty string!
```

**THE FIX:**
```java
int num = scanner.nextInt();
scanner.nextLine();                 // Consume leftover newline
String text = scanner.nextLine();   // Now works!
```

### Scanner Best Practices

```java
// Create ONCE in constructor
public class ConsoleView {
    private Scanner scanner;

    public ConsoleView() {
        scanner = new Scanner(System.in);
    }

    // Use throughout the class
    // Close only when program ends
}
```

### Input Validation Pattern

```java
public int getUserMenuChoice() {
    int choice = -1;
    boolean valid = false;

    while (!valid) {
        System.out.print("Enter choice (1-11): ");

        if (scanner.hasNextInt()) {
            choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline!

            if (choice >= 1 && choice <= 11) {
                valid = true;
            } else {
                System.out.println("Must be 1-11");
            }
        } else {
            System.out.println("Must be a number");
            scanner.nextLine();  // Clear invalid input
        }
    }
    return choice;
}
```

---

## JDBC & Database Quick Reference

### Connection Pattern

```java
// Instance variable
private Connection conn;

// Connect method
public void connect() {
    try {
        String url = "jdbc:sqlite:budget.db";
        conn = DriverManager.getConnection(url);
    } catch (SQLException e) {
        System.err.println("Connection failed: " + e.getMessage());
    }
}
```

### Creating Tables

```sql
CREATE TABLE IF NOT EXISTS expenses (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    amount REAL NOT NULL,
    category TEXT NOT NULL,
    date TEXT NOT NULL,
    description TEXT
);
```

**SQLite Data Types:**
- `INTEGER` → Java int/long
- `REAL` → Java double
- `TEXT` → Java String
- `BLOB` → Java byte[]

### INSERT with Auto-Generated ID

```java
public void insertExpense(Expense expense) throws SQLException {
    String sql = "INSERT INTO expenses (amount, category, date, description) VALUES (?, ?, ?, ?)";

    try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        pstmt.setDouble(1, expense.getAmount());      // Parameters start at 1!
        pstmt.setString(2, expense.getCategory());
        pstmt.setString(3, expense.getDate());
        pstmt.setString(4, expense.getDescription());

        pstmt.executeUpdate();

        // Get generated ID
        ResultSet keys = pstmt.getGeneratedKeys();
        if (keys.next()) {
            int id = keys.getInt(1);
            expense.setId(id);
        }
    }
}
```

### SELECT and Read Results

```java
public List<Expense> getAllExpenses() throws SQLException {
    List<Expense> expenses = new ArrayList<>();
    String sql = "SELECT * FROM expenses";

    try (Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            int id = rs.getInt("id");
            double amount = rs.getDouble("amount");
            String category = rs.getString("category");
            String date = rs.getString("date");
            String description = rs.getString("description");

            Expense e = new Expense(id, amount, category, date, description);
            expenses.add(e);
        }
    }

    return expenses;
}
```

### UPDATE

```java
public void updateExpense(Expense expense) throws SQLException {
    String sql = "UPDATE expenses SET amount=?, category=?, date=?, description=? WHERE id=?";

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setDouble(1, expense.getAmount());
        pstmt.setString(2, expense.getCategory());
        pstmt.setString(3, expense.getDate());
        pstmt.setString(4, expense.getDescription());
        pstmt.setInt(5, expense.getId());          // WHERE id

        pstmt.executeUpdate();
    }
}
```

### DELETE

```java
public void deleteExpense(int id) throws SQLException {
    String sql = "DELETE FROM expenses WHERE id = ?";

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
    }
}
```

### Why PreparedStatement?
- Prevents SQL injection attacks
- Handles data type conversion automatically
- Clearer code with ? placeholders
- More efficient for repeated queries

---

## Formatting Output

### Formatted Console Output

```java
// Printf format specifiers
System.out.printf("%-5d $%-10.2f %-15s %-12s %s%n",
    id, amount, category, date, description);
```

**Format Specifiers:**
- `%d` - integer
- `%f` - float/double
- `%.2f` - decimal with 2 places (money!)
- `%s` - string
- `%-10s` - left-aligned string, width 10
- `%10s` - right-aligned string, width 10
- `%n` - newline (platform-independent)

### Money Formatting

```java
// Always 2 decimal places for money
String formatted = String.format("$%.2f", amount);
// Example: $45.50

// In printf
System.out.printf("Total: $%.2f%n", total);
```

---

## Validation Patterns

### Date Validation (YYYY-MM-DD)

```java
private boolean isValidDate(String date) {
    // Format check with regex
    if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
        return false;
    }

    // Parse components
    String[] parts = date.split("-");
    int year = Integer.parseInt(parts[0]);
    int month = Integer.parseInt(parts[1]);
    int day = Integer.parseInt(parts[2]);

    // Range checks
    if (year < 1900 || year > 2100) return false;
    if (month < 1 || month > 12) return false;
    if (day < 1 || day > 31) return false;

    // Month-specific days
    if (month == 2 && day > 29) return false;  // February
    if ((month == 4 || month == 6 || month == 9 || month == 11) && day > 30) {
        return false;  // 30-day months
    }

    // Leap year check for Feb 29
    if (month == 2 && day == 29) {
        boolean leapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (!leapYear) return false;
    }

    return true;
}
```

### Amount Validation

```java
private boolean isValidAmount(double amount) {
    if (amount <= 0) {
        return false;  // Must be positive
    }
    if (amount > 1000000) {
        return false;  // Reasonable upper limit
    }
    return true;
}
```

---

## Collections & Sorting

### ArrayList Basics

```java
// Create
List<Expense> expenses = new ArrayList<>();

// Add
expenses.add(expense);

// Get
Expense e = expenses.get(0);  // First element

// Size
int count = expenses.size();

// Check if empty
if (expenses.isEmpty()) { }

// Loop through
for (Expense e : expenses) {
    System.out.println(e);
}
```

### Sorting with Comparator

```java
// Sort by date (newest first)
Collections.sort(expenses, new Comparator<Expense>() {
    public int compare(Expense e1, Expense e2) {
        return e2.getDate().compareTo(e1.getDate());  // Reverse order
    }
});

// Lambda version (Java 8+)
Collections.sort(expenses, (e1, e2) -> e2.getDate().compareTo(e1.getDate()));

// Sort by amount (highest first)
Collections.sort(expenses, (e1, e2) -> Double.compare(e2.getAmount(), e1.getAmount()));

// Sort by category (alphabetical)
Collections.sort(expenses, (e1, e2) -> e1.getCategory().compareTo(e2.getCategory()));
```

---

## Common Java Pitfalls

### String Comparison

```java
// WRONG
if (category == "Food") { }

// CORRECT
if (category.equals("Food")) { }

// BETTER (case-insensitive)
if (category.equalsIgnoreCase("Food")) { }

// SAFE (null-safe)
if ("Food".equals(category)) { }  // Won't throw NPE if category is null
```

### Null Checks

```java
// WRONG (NullPointerException risk)
if (expense.getCategory().equals("Food")) { }

// CORRECT
if (expense != null && expense.getCategory() != null &&
    expense.getCategory().equals("Food")) { }

// BETTER (null-safe comparison)
if (expense != null && "Food".equals(expense.getCategory())) { }
```

### List Initialization

```java
// WRONG (List is an interface!)
List<Expense> expenses = new List<>();

// CORRECT
List<Expense> expenses = new ArrayList<>();
```

---

## Error Handling

### Try-Catch Pattern

```java
try {
    // Risky operation
    db.insertExpense(expense);
    view.displaySuccessMessage("Expense added!");
} catch (SQLException e) {
    view.displayError("Database error: " + e.getMessage());
    e.printStackTrace();  // For debugging
}
```

### Try-With-Resources (Auto-Close)

```java
// Old way (manual close)
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery(sql);
// ... use rs ...
rs.close();
stmt.close();

// Better way (auto-close)
try (Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery(sql)) {
    // ... use rs ...
}  // Automatically closed, even if exception!
```

---

## Controller Patterns

### Main Application Loop

```java
public void run() {
    boolean running = true;

    while (running) {
        view.displayMainMenu();
        int choice = view.getUserMenuChoice();

        switch (choice) {
            case 1: addExpense(); break;
            case 2: editExpense(); break;
            // ... more cases ...
            case 11:
                running = false;
                view.displayMessage("Goodbye!");
                break;
        }
    }

    db.disconnect();
}
```

### Standard Feature Method Pattern

```java
public void addExpense() {
    // 1. Get input from View
    Expense expense = view.getExpenseDetails();

    // 2. Validate (Controller's job)
    if (!isValidAmount(expense.getAmount())) {
        view.displayError("Amount must be positive");
        return;
    }

    if (!isValidDate(expense.getDate())) {
        view.displayError("Invalid date format");
        return;
    }

    // 3. Database operation with error handling
    try {
        db.insertExpense(expense);
        view.displaySuccessMessage("Expense added! ID: " + expense.getId());
    } catch (SQLException e) {
        view.displayError("Failed to save: " + e.getMessage());
    }
}
```

---

## Troubleshooting Guide

### "Class not found" Error
- Check package declaration matches folder structure
- Verify import statements
- Rebuild project (Build > Rebuild Project)

### Scanner Skipping Input
- Did you forget `scanner.nextLine()` after `nextInt()`?
- Are you creating multiple Scanner objects? (Only create ONE)

### NullPointerException
- Check for null before accessing object methods
- Verify database returned data (ResultSet.next() returned true?)
- Check object was initialized in constructor

### SQL Syntax Error
- Check commas between column names
- Verify data types (INTEGER, REAL, TEXT - not int, double, String)
- Count your ? placeholders vs pstmt.setXxx() calls

### Data Not Persisting
- Is disconnect() being called? (Should be at end of program)
- Are you using executeUpdate() for INSERT/UPDATE/DELETE?
- Check for SQL errors in catch block

### PreparedStatement Index Out of Bounds
- Parameters start at 1, not 0
- Count: Do you have 4 placeholders but only 3 setXxx() calls?

---

## IntelliJ Tips

### Keyboard Shortcuts
- `Ctrl + Space` - Auto-complete
- `Ctrl + /` - Comment/uncomment line
- `Shift + F10` - Run
- `Shift + F9` - Debug
- `Ctrl + Alt + L` - Reformat code

### Debugging
1. Click left margin to set breakpoint (red dot)
2. Run in Debug mode (Shift + F9)
3. F8 - Step over
4. F7 - Step into
5. Hover over variables to see values

---

## Testing Checklist

### What to Test
- ✓ Valid input (normal use case)
- ✓ Invalid input (wrong type, out of range)
- ✓ Empty data (empty database, no expenses)
- ✓ Edge cases (Feb 29, negative numbers)
- ✓ Boundary values (day 31, month 12)
- ✓ Persistence (close and reopen app)

### How to Test Database
1. Download DB Browser for SQLite
2. Open budget.db file
3. Browse Data tab
4. Verify your inserts/updates/deletes

---

## Quick Command Reference

### Package Declaration
```java
package models;  // First line of file
```

### Import Statements
```java
import java.util.*;
import java.sql.*;
import models.Expense;
```

### Constants
```java
private static final double MAX_AMOUNT = 1000000.0;
private static final int MIN_YEAR = 1900;
```

---

**Remember**: This is a learning project. Understanding WHY is more important than just making it work. Take time to experiment, make mistakes, and learn from them!
