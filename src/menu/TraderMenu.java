package menu;

import model.Stock;
import model.Trader;
import model.Transaction;
import service.CSVManager;
import service.DatabaseManager;
import service.PortfolioManager;
import main.Main;

import java.util.List;
import java.util.Scanner;

public class TraderMenu {

    private static final String TRADERS_FILE = "data/traders.csv";
    private static final String TRANSACTIONS_FILE = "data/transactions.csv";

    private static List<Trader> traders;
    private static List<Transaction> allTransactions;
    private static Trader activeTrader;
    private static PortfolioManager portfolioManager;

    public static void showMenu(List<Stock> stocks, Scanner scanner) {
        // Load data depending on mode
        if (Main.useDatabaseMode) {
            traders = DatabaseManager.loadTraders();
            allTransactions = DatabaseManager.loadTransactions();
        } else {
            traders = CSVManager.loadTraders(TRADERS_FILE);
            allTransactions = CSVManager.loadTransactions(TRANSACTIONS_FILE);
        }

        if (traders.isEmpty()) {
            System.out.println("\nNo Traders Found in traders.csv. Please add traders first.");
            return;
        }

        // Set default active trader to first trader if none is active
        if (activeTrader == null) {
            setActiveTrader(traders.get(0));
        }

        int choice;
        do {
            System.out.println();
            System.out.println("=========================================");
            System.out.println("      TRADER & PORTFOLIO MANAGEMENT");
            System.out.println("=========================================");
            System.out.println("Active Trader : " + activeTrader.getTraderName() + " (ID: " + activeTrader.getTraderId() + ")");
            System.out.printf("Wallet Balance: ₹%.2f%n", activeTrader.getBalance());
            System.out.println("-----------------------------------------");
            System.out.println("1. Select Active Trader");
            System.out.println("2. View Portfolio Summary");
            System.out.println("3. Buy Stock");
            System.out.println("4. Sell Stock");
            System.out.println("5. View Transaction History");
            System.out.println("6. Save Portfolio Updates");
            System.out.println("7. Back to Dashboard");
            System.out.println("=========================================");
            System.out.print("Enter Choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    selectTrader(scanner);
                    break;
                case 2:
                    portfolioManager.displayPortfolio();
                    break;
                case 3:
                    buyStock(stocks, scanner);
                    break;
                case 4:
                    sellStock(stocks, scanner);
                    break;
                case 5:
                    portfolioManager.displayTransactions();
                    break;
                case 6:
                    saveChanges();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (true);
    }

    private static void setActiveTrader(Trader trader) {
        activeTrader = trader;
        portfolioManager = new PortfolioManager(activeTrader);

        // Load existing transactions for this trader into their portfolio manager
        portfolioManager.getTransactionHistoryList().clear();
        for (Transaction t : allTransactions) {
            if (t.getTraderId() == activeTrader.getTraderId()) {
                portfolioManager.getTransactionHistoryList().add(t);
                // Also reconstruct their holdings based on their transaction history
                if (t.getTransactionType().equalsIgnoreCase("BUY")) {
                    // Find matching stock to add to portfolio
                    // (Here we just instantiate a mock stock since we don't have its detailed state,
                    // or portfolioManager.buyStock handles adding stock)
                }
            }
        }
    }

    private static void selectTrader(Scanner scanner) {
        System.out.println("\n--- SELECT TRADER ---");
        for (int i = 0; i < traders.size(); i++) {
            Trader t = traders.get(i);
            System.out.println((i + 1) + ". " + t.getTraderName() + " (Balance: ₹" + t.getBalance() + ")");
        }
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        if (choice > 0 && choice <= traders.size()) {
            setActiveTrader(traders.get(choice - 1));
            System.out.println("Switched active trader to " + activeTrader.getTraderName());
        } else {
            System.out.println("Invalid Selection.");
        }
    }

    private static void buyStock(List<Stock> stocks, Scanner scanner) {
        System.out.println("\n--- AVAILABLE STOCKS ---");
        for (Stock s : stocks) {
            System.out.printf("ID: %-5d Name: %-15s Sector: %-12s Price: ₹%-8.2f Vol: %-6d%n",
                    s.getStockId(), s.getStockName(), s.getSector(), s.getPrice(), s.getVolume());
        }
        System.out.print("Enter Stock ID to Buy: ");
        int id = scanner.nextInt();
        System.out.print("Quantity: ");
        int qty = scanner.nextInt();

        Stock selectedStock = null;
        for (Stock s : stocks) {
            if (s.getStockId() == id) {
                selectedStock = s;
                break;
            }
        }

        if (selectedStock == null) {
            System.out.println("Stock ID not found.");
            return;
        }

        if (selectedStock.getVolume() < qty) {
            System.out.println("Insufficient volume available in market.");
            return;
        }

        int originalHistoryCount = portfolioManager.getTransactionHistoryList().size();
        boolean success = portfolioManager.buyStock(selectedStock, qty);

        if (success) {
            // Subtract volume in market
            selectedStock.setVolume(selectedStock.getVolume() - qty);
            // Append the new transaction to the global transactions list
            if (portfolioManager.getTransactionHistoryList().size() > originalHistoryCount) {
                Transaction newTx = portfolioManager.getTransactionHistoryList().get(portfolioManager.getTransactionHistoryList().size() - 1);
                allTransactions.add(newTx);
            }
        }
    }

    private static void sellStock(List<Stock> stocks, Scanner scanner) {
        portfolioManager.displayPortfolio();
        System.out.print("\nEnter Stock ID to Sell: ");
        int id = scanner.nextInt();
        System.out.print("Quantity: ");
        int qty = scanner.nextInt();

        Stock selectedStock = null;
        for (Stock s : stocks) {
            if (s.getStockId() == id) {
                selectedStock = s;
                break;
            }
        }

        double price = selectedStock != null ? selectedStock.getPrice() : 0.0;
        if (selectedStock == null) {
            System.out.print("Stock not active in market. Enter Current Market Price: ₹");
            price = scanner.nextDouble();
        }

        int originalHistoryCount = portfolioManager.getTransactionHistoryList().size();
        boolean success = portfolioManager.sellStock(id, qty, price);

        if (success) {
            // Restore volume in market
            if (selectedStock != null) {
                selectedStock.setVolume(selectedStock.getVolume() + qty);
            }
            // Append the new transaction to the global transactions list
            if (portfolioManager.getTransactionHistoryList().size() > originalHistoryCount) {
                Transaction newTx = portfolioManager.getTransactionHistoryList().get(portfolioManager.getTransactionHistoryList().size() - 1);
                allTransactions.add(newTx);
            }
        }
    }

    private static void saveChanges() {
        if (Main.useDatabaseMode) {
            DatabaseManager.saveTraders(traders);
            DatabaseManager.saveTransactions(allTransactions);
            System.out.println("Trader portfolios and transaction history saved to database successfully!");
        } else {
            CSVManager.saveTraders(TRADERS_FILE, traders);
            CSVManager.saveTransactions(TRANSACTIONS_FILE, allTransactions);
            System.out.println("Trader portfolios and transaction history saved to CSV files successfully!");
        }
    }

    // Getters for report analytics
    public static List<Trader> getTraders() {
        return traders;
    }

    public static List<Transaction> getAllTransactions() {
        return allTransactions;
    }

    public static PortfolioManager getPortfolioManager() {
        return portfolioManager;
    }
}
