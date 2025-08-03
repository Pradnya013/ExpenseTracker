package com.v2v.expensetracker; // Replace with your actual package name

import java.io.Serializable; // Implement Serializable to pass objects between activities if needed
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Transaction implements Serializable {
    private double amount;
    private String description;
    private boolean isExpense; // true for expense, false for income
    private long timestamp; // To store the time of transaction for sorting/display

    // Constructor
    public Transaction(double amount, String description, boolean isExpense) {
        this.amount = amount;
        this.description = description;
        this.isExpense = isExpense;
        this.timestamp = System.currentTimeMillis(); // Set current time when transaction is created
    }

    // Getters
    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public boolean isExpense() {
        return isExpense;
    }

    public long getTimestamp() {
        return timestamp;
    }

    // Helper method to get formatted date string
    public String getFormattedDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
}
