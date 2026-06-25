package service;

import model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class TransactionManager {

    private List<Transaction> transactions;

    public TransactionManager() {

        transactions = new ArrayList<>();
    }

    // -----------------------------
    // Add Transaction
    // -----------------------------

    public void addTransaction(Transaction transaction) {

        transactions.add(transaction);
    }

    // -----------------------------
    // Display All Transactions
    // -----------------------------

    public void displayTransactions() {

        if (transactions.isEmpty()) {

            System.out.println("\nNo Transactions Found.");
            return;
        }

        System.out.println("\n============= ALL TRANSACTIONS =============");

        for (Transaction transaction : transactions) {

            System.out.println(transaction);
            System.out.println("-------------------------------------------");
        }
    }

    // -----------------------------
    // Search Transaction
    // -----------------------------

    public Transaction searchTransaction(int transactionId) {

        for (Transaction transaction : transactions) {

            if (transaction.getTransactionId() == transactionId) {

                return transaction;
            }
        }

        return null;
    }

    // -----------------------------
    // Total Buy Amount
    // -----------------------------

    public double getTotalBuyAmount() {

        double total = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getTransactionType().equalsIgnoreCase("BUY")) {

                total += transaction.getTotalAmount();
            }
        }

        return total;
    }

    // -----------------------------
    // Total Sell Amount
    // -----------------------------

    public double getTotalSellAmount() {

        double total = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getTransactionType().equalsIgnoreCase("SELL")) {

                total += transaction.getTotalAmount();
            }
        }

        return total;
    }

    // -----------------------------
    // Total Trading Volume
    // -----------------------------

    public int getTotalQuantity() {

        int total = 0;

        for (Transaction transaction : transactions) {

            total += transaction.getQuantity();
        }

        return total;
    }

    // -----------------------------
    // Total Transactions
    // -----------------------------

    public int getTransactionCount() {

        return transactions.size();
    }

    // -----------------------------
    // Delete Transaction
    // -----------------------------

    public boolean deleteTransaction(int transactionId) {

        Transaction transaction =
                searchTransaction(transactionId);

        if (transaction == null) {

            return false;
        }

        transactions.remove(transaction);

        return true;
    }

    // -----------------------------
    // Get All Transactions
    // -----------------------------

    public List<Transaction> getTransactions() {

        return transactions;
    }
}