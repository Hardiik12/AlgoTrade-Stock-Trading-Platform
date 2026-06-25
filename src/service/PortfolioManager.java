package service;

import model.Portfolio;
import model.Stock;
import model.Transaction;
import model.Trader;

import java.util.ArrayList;
import java.util.List;

public class PortfolioManager {

    private Portfolio portfolio;
    private Trader trader;
    private List<Transaction> transactionHistory;

    private static int transactionCounter = 1001;

    public PortfolioManager(Trader trader) {

        this.trader = trader;
        this.portfolio = new Portfolio(trader.getTraderId());
        this.transactionHistory = new ArrayList<>();
    }

    // -------------------------
    // Buy Stock
    // -------------------------

    public boolean buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if (trader.getBalance() < totalCost) {

            System.out.println("Insufficient Balance.");
            return false;
        }

        trader.withdraw(totalCost);

        portfolio.addStock(stock);

        transactionHistory.add(

                new Transaction(
                        transactionCounter++,
                        trader.getTraderId(),
                        stock.getStockId(),
                        "BUY",
                        quantity,
                        stock.getPrice()
                )
        );

        System.out.println("Stock Purchased Successfully.");

        return true;
    }

    // -------------------------
    // Sell Stock
    // -------------------------

    public boolean sellStock(int stockId,
                             int quantity,
                             double currentPrice) {

        boolean removed =
                portfolio.removeStock(stockId);

        if (!removed) {

            System.out.println("Stock Not Found.");
            return false;
        }

        double amount =
                quantity * currentPrice;

        trader.deposit(amount);

        transactionHistory.add(

                new Transaction(
                        transactionCounter++,
                        trader.getTraderId(),
                        stockId,
                        "SELL",
                        quantity,
                        currentPrice
                )
        );

        System.out.println("Stock Sold Successfully.");

        return true;
    }

    // -------------------------
    // Portfolio Value
    // -------------------------

    public double calculatePortfolioValue() {

        return portfolio.calculatePortfolioValue();
    }

    // -------------------------
    // Display Portfolio
    // -------------------------

    public void displayPortfolio() {

        portfolio.displayPortfolio();

        System.out.println(
                "\nPortfolio Value : ₹"
                        + calculatePortfolioValue()
        );

        System.out.println(
                "Trader Balance : ₹"
                        + trader.getBalance()
        );
    }

    // -------------------------
    // Transaction History
    // -------------------------

    public void displayTransactions() {

        if (transactionHistory.isEmpty()) {

            System.out.println("No Transactions.");

            return;
        }

        System.out.println(
                "\n========= TRANSACTION HISTORY ========="
        );

        for (Transaction transaction
                : transactionHistory) {

            System.out.println(transaction);

            System.out.println(
                    "--------------------------------"
            );
        }
    }

    // -------------------------
    // Total Investment
    // -------------------------

    public double totalInvestment() {

        double total = 0;

        for (Transaction transaction
                : transactionHistory) {

            if (transaction.getTransactionType()
                    .equals("BUY")) {

                total += transaction.getTotalAmount();
            }
        }

        return total;
    }

    // -------------------------
    // Total Transactions
    // -------------------------

    public int getTransactionCount() {

        return transactionHistory.size();
    }

    // -------------------------
    // Get Portfolio
    // -------------------------

    public Portfolio getPortfolio() {

        return portfolio;
    }

    // -------------------------
    // Get Trader
    // -------------------------

    public Trader getTrader() {

        return trader;
    }

    // -------------------------
    // Get Transaction History List
    // -------------------------

    public List<Transaction> getTransactionHistoryList() {

        return transactionHistory;
    }

}