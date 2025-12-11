package models;

import java.util.Date;

public class Expense {
    private static long idCounter = 1;
    private final long id;
    private double amount;
    private Date date;
    private String description;
    private Boolean isRecurring;
    private Category category;

    public Expense(double amount, String description, Boolean isRecurring, Category category , Date date) {
        this.id = idCounter++;
        setAmount(amount);
        this.description = description;
        this.isRecurring = isRecurring;
        this.category = category;
        this.date = date;
    }

    // Constructor for loading from database
    public Expense(long id, double amount, String description, Boolean isRecurring, Category category, Date date) {
        this.id = id;
        setAmount(amount);
        this.description = description;
        this.isRecurring = isRecurring;
        this.category = category;
        this.date = date;
    }

    public long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getRecurring() {
        return isRecurring;
    }

    public void setRecurring(Boolean recurring) {
        isRecurring = recurring;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
    @Override
    public String toString() {
        return "{id:" + id + ", amount: " + amount + ", date: " + date + ", description: " + description + ", isRecurring: " + isRecurring + ", category: " + category + "}";
    }
}