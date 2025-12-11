package controllers;

import models.Category;

import java.sql.*;

public class DatabaseController {
    private final String DB_URL = "jdbc:sqlite:budget_manager.db";
    private Connection connection;

    public static final String CREATE_TABLE_CATEGORIES =
            "CREATE TABLE IF NOT EXISTS categories (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL UNIQUE" +
                    ");";

    public static final String CREATE_TABLE_MONTHLY_INCOME =
            "CREATE TABLE IF NOT EXISTS monthly_income (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "month TEXT NOT NULL UNIQUE, " +
                    "amount REAL NOT NULL" +
                    ");";

    public static final String CREATE_TABLE_EXPENSES =
            "CREATE TABLE IF NOT EXISTS expenses (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "amount REAL NOT NULL, " +
                    "date TEXT NOT NULL, " +
                    "description TEXT, " +
                    "is_recurring INTEGER NOT NULL, " +
                    "category_id INTEGER NOT NULL, " +
                    "FOREIGN KEY (category_id) REFERENCES categories(id)" +
                    ");";

    public  DatabaseController(){
        connect();
        initializeDatabase();
    }
    public void connect(){
        try {
            this.connection = DriverManager.getConnection(DB_URL);
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }
    public void disconnect(){
        try {
            if(connection != null && !connection.isClosed()){
                connection.close();
            }
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    private void initializeDatabase(){
        if (connection == null) {
            throw new IllegalStateException("Database connection is not initialized. Call connect() first.");
        }
        try(Statement statement = connection.createStatement()){
            statement.executeUpdate(CREATE_TABLE_CATEGORIES);
            statement.executeUpdate(CREATE_TABLE_MONTHLY_INCOME);
            statement.executeUpdate(CREATE_TABLE_EXPENSES);
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public long addCategory(String category){
        String query = "INSERT INTO categories (name) VALUES (?)";
        try{
            PreparedStatement pstmt = connection.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, category.toLowerCase());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if(rs.next()){
                return rs.getLong(1);
            }
        }catch (SQLException ex){
            if (ex.getMessage().contains("UNIQUE constraint failed")){
                throw new IllegalArgumentException("Category " + category + "' already exists!");
            }
            ex.printStackTrace();
        }
        return -1;
    }

    public Category getCategoryById(long id){
        String query = "SELECT * FROM categories WHERE id = ?";
        try{
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                long categoryId = rs.getLong("id");
                String categoryName = rs.getString("name");
                return new Category(categoryId, categoryName);
            }
        }
        catch (SQLException ex){
            ex.printStackTrace();
        }
        return null;
    }
}
