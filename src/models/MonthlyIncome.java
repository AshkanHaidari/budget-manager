package models;

public class MonthlyIncome {
    private static long idCounter = 1;
    private final long id;
    private String month;
    private double amount;
    public MonthlyIncome(String month, double amount) {
        this.id = idCounter++;
        setMonth(month);
        setAmount(amount);
    }

    // Constructor for loading from database
    public MonthlyIncome(long id, String month, double amount) {
        this.id = id;
        setMonth(month);
        setAmount(amount);
    }

    public long getId() {
        return id;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        if (month == null || month.isEmpty()) {
            throw new IllegalArgumentException("Month cannot be null or empty");
        }
        this.month = month;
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
    @Override
    public String toString() {
        return "{id: " + id + ", month: " + month + ", amount: " + amount + "}";
    }
}
