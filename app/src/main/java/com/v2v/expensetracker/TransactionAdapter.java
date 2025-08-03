package com.v2v.expensetracker; // Make sure this matches your actual package name (e.g., com.v2v.expensetracker)

import android.content.Context;
import android.graphics.Color; // This import might not be strictly needed if using ContextCompat
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat; // Important for getting colors safely
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {

    private List<Transaction> transactionList; // List of transactions to display
    private Context context; // Context to access resources like colors

    // Constructor to initialize the adapter with data and context
    public TransactionAdapter(Context context, List<Transaction> transactionList) {
        this.context = context;
        this.transactionList = transactionList;
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for a single transaction item
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view); // Return a new ViewHolder
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        // Get the transaction object at the current position
        Transaction transaction = transactionList.get(position);

        // Set the description text
        holder.descriptionTextView.setText(transaction.getDescription());

        // Format and set the amount text
        String amountText = String.format(java.util.Locale.getDefault(), "%.2f", transaction.getAmount());
        if (transaction.isExpense()) {
            // If it's an expense, prepend '-' and set color to red
            holder.amountTextView.setText("-$" + amountText);
            holder.amountTextView.setTextColor(ContextCompat.getColor(context, R.color.colorExpense));
        } else {
            // If it's income, prepend '+' and set color to green
            holder.amountTextView.setText("+$" + amountText);
            holder.amountTextView.setTextColor(ContextCompat.getColor(context, R.color.colorIncome));
        }

        // Set the formatted date
        holder.dateTextView.setText(transaction.getFormattedDate());
    }

    @Override
    public int getItemCount() {
        // Return the total number of transactions in the list
        return transactionList.size();
    }

    // ViewHolder class to hold references to the views in each item layout
    public static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView descriptionTextView;
        TextView amountTextView;
        TextView dateTextView;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            // Get references to the TextViews in item_transaction.xml
            descriptionTextView = itemView.findViewById(R.id.transactionDescription);
            amountTextView = itemView.findViewById(R.id.transactionAmount);
            dateTextView = itemView.findViewById(R.id.transactionDate);
        }
    }

    // Method to update the data in the adapter and refresh the RecyclerView
    public void updateTransactions(List<Transaction> newTransactions) {
        this.transactionList = newTransactions;
        notifyDataSetChanged(); // Notify the adapter that the data has changed
    }
}
