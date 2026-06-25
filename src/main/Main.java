package main;

import engine.MarketEngine;
import menu.Dashboard;
import menu.StockMenu;
import menu.MarketAnalytics;
import menu.AlgoSandboxMenu;

import java.util.Scanner;
import java.util.List;

public class Main {

    public static boolean useDatabaseMode = false;

    private static final String STOCK_FILE = "data/stocks.csv";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Auto-detect database connection at launch
        if (service.DatabaseManager.checkConnection()) {
            service.DatabaseManager.initializeDatabase();
            useDatabaseMode = true;
            System.out.println("\n[SYSTEM] PostgreSQL database detected! Starting in DATABASE Mode.");
        } else {
            System.out.println("\n[SYSTEM] PostgreSQL database offline/unreachable. Starting in CSV Mode.");
        }

        MarketEngine engine = new MarketEngine(STOCK_FILE);

        StockMenu stockMenu = new StockMenu();

        int choice;

        do {

            Dashboard.showDashboard();

            System.out.println();
            System.out.println("============== ALGOTRADE ==============");
            System.out.println("1. Dashboard");
            System.out.println("2. Stock Management");
            System.out.println("3. Market Analytics");
            System.out.println("4. Refresh Market");
            System.out.println("5. AI Recommendation");
            System.out.println("6. Portfolio Optimizer");
            System.out.println("7. Algorithm Sandbox");
            System.out.println("8. Trader & Portfolio Management");
            System.out.println("9. Generate Analytics Report");
            System.out.println("10. Toggle Storage Mode (Current: " + (useDatabaseMode ? "DATABASE" : "CSV") + ")");
            System.out.println("11. Exit");
            System.out.println("=======================================");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    engine.dashboard();

                    break;

                case 2:

                    stockMenu.showMenu();

                    break;

                case 3:

                    MarketAnalytics.showAnalytics();

                    break;

                case 4:

                    engine.refreshMarket();

                    break;

                case 5:

                    engine.showRecommendations();

                    break;

                case 6:

                    System.out.print("Enter Investment Budget : ");

                    double budget = sc.nextDouble();

                    engine.recommendPortfolio(budget);

                    break;

                case 7:

                    AlgoSandboxMenu.showMenu(engine.getStocks(), sc);

                    break;

                case 8:

                    menu.TraderMenu.showMenu(engine.getStocks(), sc);

                    break;

                case 9:

                    // Instantiate managers for ReportGenerator
                    trees.BST bst = new trees.BST();
                    trees.AVLTree avl = new trees.AVLTree();
                    service.StockManager stockManager = new service.StockManager(bst, avl);
                    for (model.Stock stock : engine.getStocks()) {
                        stockManager.addStock(stock);
                    }

                    service.PortfolioManager pm = menu.TraderMenu.getPortfolioManager();
                    if (pm == null) {
                        List<model.Trader> tradersList = menu.TraderMenu.getTraders();
                        if (tradersList == null || tradersList.isEmpty()) {
                            if (useDatabaseMode) {
                                tradersList = service.DatabaseManager.loadTraders();
                            } else {
                                tradersList = service.CSVManager.loadTraders("data/traders.csv");
                            }
                        }
                        if (tradersList != null && !tradersList.isEmpty()) {
                            pm = new service.PortfolioManager(tradersList.get(0));
                        }
                    }

                    service.TransactionManager transactionManager = new service.TransactionManager();
                    List<model.Transaction> txList = menu.TraderMenu.getAllTransactions();
                    if (txList == null || txList.isEmpty()) {
                        if (useDatabaseMode) {
                            txList = service.DatabaseManager.loadTransactions();
                        } else {
                            txList = service.CSVManager.loadTransactions("data/transactions.csv");
                        }
                    }
                    if (txList != null) {
                        for (model.Transaction tx : txList) {
                            transactionManager.addTransaction(tx);
                        }
                    }

                    if (pm != null) {
                        utils.ReportGenerator.generateReport(stockManager, pm, transactionManager);
                    } else {
                        System.out.println("No Active Trader portfolio found to generate report.");
                    }
                    break;

                case 10:

                    useDatabaseMode = !useDatabaseMode;
                    if (useDatabaseMode) {
                        if (service.DatabaseManager.checkConnection()) {
                            service.DatabaseManager.initializeDatabase();
                            engine.setStocks(service.DatabaseManager.loadStocks());
                            System.out.println("\n>>> Switched to DATABASE Mode (PostgreSQL) <<<");
                        } else {
                            useDatabaseMode = false;
                            System.out.println("\n[ERROR] Failed to connect to PostgreSQL database. Remaining in CSV Mode.");
                        }
                    } else {
                        engine.setStocks(service.CSVManager.loadStocks(STOCK_FILE));
                        System.out.println("\n>>> Switched to CSV Mode <<<");
                    }
                    stockMenu = new StockMenu(); // reload stock menu with correct mode
                    break;

                case 11:

                    System.out.println();

                    System.out.println("=======================================");
                    System.out.println("Thank You For Using AlgoTrade");
                    System.out.println("=======================================");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 11);

        sc.close();

    }
}