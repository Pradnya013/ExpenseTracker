package com.v2v.expensetracker; // Remember to replace 'com.yourpackage' with your actual app's package name

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar; // Import for Toolbar
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView transactionsRecyclerView; // The RecyclerView to display transactions
    private TransactionAdapter transactionAdapter; // The adapter to manage data for the RecyclerView
    private List<Transaction> transactions; // The list of Transaction objects

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history); // Set the layout for this activity

        // Set up the Toolbar at the top of the screen
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar); // Make this Toolbar act as the ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Show a back arrow (up button)
            getSupportActionBar().setTitle(R.string.transaction_history); // Set the title of the page
        }

        // Initialize the RecyclerView from the layout
        transactionsRecyclerView = findViewById(R.id.transactionsRecyclerView);
        // Set a LinearLayoutManager to display items in a vertical list
        transactionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Retrieve the list of transactions passed from the previous activity (MainActivity)
        // We use "transactionList" as the key, which was used in MainActivity to put the extra.
        if (getIntent().hasExtra("transactionList")) {
            // Cast the Serializable object back to a List of Transaction objects
            transactions = (List<Transaction>) getIntent().getSerializableExtra("transactionList");
            // Basic check to ensure the list isn't null after casting
            if (transactions == null) {
                transactions = new ArrayList<>(); // If null, create an empty list to avoid crashes
            } else {
                // Sort the transactions by timestamp in descending order (newest first)
                // This ensures the most recent transactions are at the top of the list.
                Collections.sort(transactions, new Comparator<Transaction>() {
                    @Override
                    public int compare(Transaction t1, Transaction t2) {
                        return Long.compare(t2.getTimestamp(), t1.getTimestamp()); // Sort from newest to oldest
                    }
                });
            }
        } else {
            transactions = new ArrayList<>(); // If no data was passed, start with an empty list
        }

        // Initialize the TransactionAdapter with the current context and the transactions list
        transactionAdapter = new TransactionAdapter(this, transactions);
        // Set the adapter to the RecyclerView, so it knows how to display the data
        transactionsRecyclerView.setAdapter(transactionAdapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        // This method is called when the user clicks the Up (back) button in the Toolbar.
        finish(); // Close this HistoryActivity and return to the previous activity (MainActivity)
        return true; // Indicate that the event was handled
    }
}
