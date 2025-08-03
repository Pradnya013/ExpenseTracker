package com.v2v.expensetracker; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
// import androidx.recyclerview.widget.LinearLayoutManager; // REMOVE THIS IMPORT
// import androidx.recyclerview.widget.RecyclerView; // REMOVE THIS IMPORT

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // UI Elements
    private TextView currentBalanceTextView;
    private EditText amountEditText;
    private EditText descriptionEditText;
    private RadioGroup transactionTypeRadioGroup;
    private RadioButton radioExpense;
    private RadioButton radioIncome;
    private Button addTransactionButton;
    private Button viewAllTransactionsButton; // New button for history

    // Data
    private List<Transaction> transactions; // List to hold all transactions
    // private TransactionAdapter transactionAdapter; // No longer needed here as RecyclerView is moved
    private double currentBalance = 0.0; // Current balance of the user

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Set the layout for this activity

        // Initialize UI elements by finding them by their IDs
        currentBalanceTextView = findViewById(R.id.currentBalanceTextView);
        amountEditText = findViewById(R.id.amountEditText);
        descriptionEditText = findViewById(R.id.descriptionEditText);
        transactionTypeRadioGroup = findViewById(R.id.transactionTypeRadioGroup);
        radioExpense = findViewById(R.id.radioExpense);
        radioIncome = findViewById(R.id.radioIncome);
        addTransactionButton = findViewById(R.id.addTransactionButton);
        viewAllTransactionsButton = findViewById(R.id.viewAllTransactionsButton); // Initialize new button

        // Initialize the list of transactions
        transactions = new ArrayList<>();

        // REMOVE THE FOLLOWING LINES RELATED TO RecyclerView SETUP from MainActivity:
        // transactionsRecyclerView = findViewById(R.id.transactionsRecyclerView); // This line will cause NullPointerException
        // transactionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        // transactionAdapter = new TransactionAdapter(this, transactions);
        // transactionsRecyclerView.setAdapter(transactionAdapter);


        // Set an OnClickListener for the "Add Transaction" button
        addTransactionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addTransaction(); // Call the method to handle adding a transaction
            }
        });

        // Set an OnClickListener for the "View All Transactions" button
        viewAllTransactionsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to start the HistoryActivity
                Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
                // Pass the current list of transactions to the HistoryActivity
                intent.putExtra("transactionList", (ArrayList<Transaction>) transactions);
                startActivity(intent); // Start the HistoryActivity
            }
        });

        // Initialize the balance display
        updateBalanceDisplay();
    }

    /**
     * Handles the logic for adding a new transaction.
     * It validates input, creates a Transaction object, updates the balance,
     * adds the transaction to the list, and refreshes the UI.
     */
    private void addTransaction() {
        // Get amount from EditText and trim any whitespace
        String amountStr = amountEditText.getText().toString().trim();
        // Get description from EditText and trim any whitespace
        String description = descriptionEditText.getText().toString().trim();

        // Input Validation: Check if amount is empty
        if (TextUtils.isEmpty(amountStr)) {
            // Show a Toast message if amount is empty
            Toast.makeText(this, R.string.enter_amount_error, Toast.LENGTH_SHORT).show();
            return; // Stop the method execution
        }

        // Input Validation: Check if description is empty
        if (TextUtils.isEmpty(description)) {
            // Show a Toast message if description is empty
            Toast.makeText(this, R.string.enter_description_error, Toast.LENGTH_SHORT).show();
            return; // Stop the method execution
        }

        double amount = Double.parseDouble(amountStr); // Convert amount string to double

        // Determine if the transaction is an expense or income
        boolean isExpense = radioExpense.isChecked(); // True if expense radio button is checked

        // Create a new Transaction object
        Transaction newTransaction = new Transaction(amount, description, isExpense);

        // Update the current balance
        if (isExpense) {
            currentBalance -= amount; // Subtract for expense
        } else {
            currentBalance += amount; // Add for income
        }

        // Add the new transaction to the list
        transactions.add(newTransaction);

        // Sort transactions by timestamp in descending order (newest first)
        Collections.sort(transactions, new Comparator<Transaction>() {
            @Override
            public int compare(Transaction t1, Transaction t2) {
                return Long.compare(t2.getTimestamp(), t1.getTimestamp()); // Sort descending
            }
        });

        // The transactionAdapter.updateTransactions(transactions); line is no longer needed here
        // because the RecyclerView is now in HistoryActivity.

        // Update the balance display on the UI
        updateBalanceDisplay();

        // Clear the input fields after adding the transaction
        amountEditText.setText("");
        descriptionEditText.setText("");
        radioExpense.setChecked(true); // Reset to expense by default
    }

    /**
     * Updates the current balance TextView with the formatted balance.
     */
    private void updateBalanceDisplay() {
        // Format the current balance to two decimal places and display with a dollar sign
        currentBalanceTextView.setText(String.format(Locale.getDefault(), "$%.2f", currentBalance));
    }
}
