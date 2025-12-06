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
        this.amount = amount;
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
            throw new IllegalArgumentException();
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
}
