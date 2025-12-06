`# CISP 401 – Object-Oriented Programming with Java
## Final Project Proposal

**Student Name:** [Your Name]
**Project Title:** Personal Budget Manager
**Date:** [Current Date]

---

## 1. Project Overview

This project will develop a **Personal Budget Manager** application using Java. The application enables users to track their personal expenses, organize spending by category, monitor monthly budgets, and compare their spending against their income. The system will provide a complete financial tracking solution through an interactive console-based interface.

The application will implement a strict **Model-View-Controller (MVC)** architecture to ensure clean separation of concerns, maintainability, and adherence to object-oriented design principles. All data will persist in an SQLite database, ensuring that user information is saved across multiple sessions.

---

## 2. Application Features

The Personal Budget Manager will provide users with the following functionality through an interactive menu system:

### 2.1 Main Menu
Upon launching the application, users will be presented with a main menu offering the following core options:

1. Add a new expense
2. Edit an existing expense
3. Delete an expense
4. View all expenses
5. View expenses by category
6. Search expenses by date range
7. Sort and view expenses
8. View monthly summary
9. Set or update monthly income
10. Check if monthly spending aligns with income
11. Exit the program

### 2.2 Feature Descriptions

#### **Add a New Expense**
This feature allows users to record a new expense by collecting the following information:
- **Amount**: The monetary value of the expense (validated to ensure positive numeric input)
- **Category**: Classification of the expense (e.g., Food, Rent, Gas, Entertainment, Other, etc.)
- **Date**: The date when the expense occurred (format: YYYY-MM-DD)
- **Description**: An optional text description providing additional context

The application will validate all user inputs to prevent invalid data entry and will save the expense record to the SQLite database for permanent storage.

#### **Edit an Existing Expense**
This feature enables users to modify previously recorded expenses. The functionality includes:
- Displaying all expenses or searching for a specific expense to edit
- Prompting the user to select which expense to modify (by ID or selection number)
- Allowing updates to any field: amount, category, date, or description
- Validating all modified data before saving
- Updating the expense record in the database
- Confirming the successful update to the user

This prevents the need to delete and re-enter expenses when corrections are needed.

#### **Delete an Expense**
This feature allows users to remove unwanted or erroneous expense entries. The process includes:
- Displaying expenses and prompting the user to select one for deletion
- Showing the details of the selected expense
- Requesting confirmation before deletion to prevent accidental removal
- Permanently removing the expense from the database
- Confirming successful deletion to the user

This provides complete CRUD (Create, Read, Update, Delete) functionality for expense management.

#### **View All Expenses**
This feature retrieves and displays all expense records from the database in a clean, tabular format. Each expense will show its amount, category, date, and description. If no expenses have been recorded, the system will display a user-friendly message indicating that the expense list is empty.

#### **View Expenses by Category**
Users can filter their expenses by selecting a specific category. The application will:
- Prompt the user to enter or select a category
- Retrieve and display only the expenses matching that category
- Calculate and display the total amount spent in that category
- Show a helpful message if no expenses exist for the selected category

#### **Search Expenses by Date Range**
This feature allows users to view expenses within a custom time period. The functionality includes:
- Prompting the user for a start date and end date
- Validating that both dates are in the correct format
- Retrieving all expenses that fall within the specified range (inclusive)
- Displaying the results in a tabular format
- Calculating and showing the total amount spent during that period
- Handling cases where no expenses exist in the given range

This is useful for analyzing spending over custom periods such as quarters, weeks, or specific event timeframes.

#### **Sort and View Expenses**
This feature provides flexible organization of expense data. Users can sort expenses by:
- **Date**: Chronologically (newest first or oldest first)
- **Amount**: By value (highest to lowest or lowest to highest)
- **Category**: Alphabetically

After selecting a sort option, the system displays all expenses in the chosen order. This helps users quickly identify their largest expenses, find recent transactions, or organize data by category for easier review.

#### **View Monthly Summary**
This feature provides an overview of spending for a specific month by:
- Prompting the user for a month and year
- Calculating the total expenses incurred during that period
- Optionally displaying a breakdown showing spending per category
- Presenting the information in an organized, easy-to-read format

#### **Set or Update Monthly Income**
Users can establish or modify their expected monthly income by:
- Entering a specific month and year
- Providing the income amount for that period
- Validating the input to ensure it is a positive numeric value
- Saving or updating the income record in the database

This feature allows users to maintain accurate income records for budget comparison purposes.

#### **Check Income Alignment (Budget Check)**
This feature helps users understand their financial health by:
- Prompting for a month and year
- Retrieving the monthly income for that period
- Calculating total expenses for the same period
- Comparing income versus spending
- Displaying one of three possible outcomes:
  - **Under Budget**: Spending is less than income (positive balance)
  - **Over Budget**: Spending exceeds income (deficit)
  - **No Income Set**: No income has been recorded for that period

This provides users with immediate feedback on their financial management.

---

## 3. Optional Features (Time Permitting)

If development time allows, the following additional features may be implemented to further enhance the application's functionality and demonstrate advanced programming concepts:

### 3.1 Enhanced Budget Management Features

#### **Set Category Budget Limits**
- Allow users to define monthly spending limits for specific categories
- Display warnings when spending approaches the limit (e.g., at 80% and 100%)
- Show which categories have exceeded their budgets
- Store category limits in the database for persistence across sessions

#### **Savings Goals**
- Enable users to set monthly or total savings targets
- Track progress toward savings goals based on income minus expenses
- Calculate and display how much needs to be saved to reach the goal
- Provide motivational feedback on savings progress

#### **Recurring Expenses**
- Mark certain expenses as recurring (subscriptions, rent, insurance)
- Distinguish between one-time and recurring expenses in reports
- Automatically factor recurring expenses into budget projections
- View all recurring expenses in a dedicated list

### 3.2 Advanced Search and Reporting

#### **Custom Categories Management**
- Allow users to create their own expense categories beyond the defaults
- Edit existing category names
- Delete unused categories (with validation to prevent deleting categories in use)
- Provides flexibility for personalized expense tracking

#### **Year-to-Date Summary**
- Display total spending for the entire current year
- Compare spending across different months
- Identify highest and lowest spending months
- Show spending trends over time

#### **Top Spending Categories Report**
- Rank all categories by total amount spent
- Display each category as a percentage of total spending
- Show top 5 or top 10 categories by expenditure
- Helps identify primary spending areas

#### **Export Data to File**
- Generate CSV or text file reports of expenses
- Allow users to select which data to export (all expenses, by date range, by category)
- Useful for external analysis in spreadsheet applications or for backup purposes
- Include headers and proper formatting in exported files

### 3.3 User Experience Enhancements

#### **Expense Statistics Dashboard**
- Display quick statistics upon startup or via menu option
- Show metrics such as:
  - Total expenses this month
  - Average daily spending
  - Comparison to previous month
  - Days remaining in current month
  - Projected end-of-month total based on current spending rate

#### **Clear Old Data**
- Provide option to delete expenses older than a specified date
- Archive or remove data from previous years
- Helps maintain database performance and organization
- Include confirmation prompts to prevent accidental data loss

---

## 4. Technical Architecture

### 4.1 Model-View-Controller (MVC) Design

The application will strictly follow the MVC architectural pattern:

**Models**
- Responsible solely for representing data structures
- Will include classes such as `Expense` and `MonthlyIncome`
- Store attributes like amount, category, date, and description
- Contain no business logic or user interface code

**Views**
- Handle all user interaction through console input/output
- Display menus, prompts, tables, and messages
- Format data for presentation to the user
- Contain no business logic or data processing

**Controllers**
- Manage application logic and workflow
- Process user input and coordinate between Models and Views
- Handle database operations (create, read, update)
- Perform calculations (totals, comparisons, validations)
- Implement error handling and input validation

### 4.2 Database Design

The application will use SQLite for data persistence with the following structure:

**Database Name:** `budget.db`

**Tables:**

1. **expenses**
   - Stores individual expense records
   - Fields: expense ID, amount, category, date, description

2. **monthly_income**
   - Stores income information by month
   - Fields: record ID, month, year, income amount

All database interactions will be handled through the Controller layer to maintain proper separation of concerns.

---

## 5. Additional Requirements and Quality Standards

### 5.1 Code Quality
- Follow Java naming conventions (camelCase for methods/variables, PascalCase for classes)
- Organize code into logical packages reflecting MVC structure
- Use meaningful variable and method names
- Maintain clean, readable code with appropriate comments where necessary

### 5.2 Error Handling
- Implement comprehensive input validation for all user entries
- Handle invalid data types (e.g., text where numbers are expected)
- Manage database connection errors gracefully
- Ensure the application never crashes due to invalid user input
- Provide clear, helpful error messages to guide users

### 5.3 Robustness
- The application must handle edge cases (empty databases, invalid dates, negative numbers)
- All features must work reliably without runtime errors
- The system must maintain data integrity across all operations

### 5.4 External Data Storage
- All data must persist in the SQLite database
- Data must remain available across multiple application sessions
- Database must be created automatically if it does not exist

### 5.5 Academic Integrity
- All code will be written manually without AI-generated assistance
- The project will demonstrate original understanding of Java and OOP principles
- Design decisions will reflect course concepts and best practices

---

## 6. Expected Outcomes

Upon completion, this project will deliver a fully functional Personal Budget Manager that:
- Helps users track and categorize their spending
- Provides meaningful financial insights through summaries and comparisons
- Demonstrates mastery of object-oriented programming principles
- Showcases proper MVC architecture implementation
- Utilizes database integration for real-world data persistence
- Exhibits professional-grade error handling and user experience

This application will serve as a practical tool for personal financial management while demonstrating comprehensive understanding of Java programming concepts covered in CISP 401.
