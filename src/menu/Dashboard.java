package menu;

import model.Stock;
import service.CSVManager;
import service.DatabaseManager;
import main.Main;

import java.util.List;

public class Dashboard {

    private static final String STOCK_FILE = "data/stocks.csv";

    public static void showDashboard() {

        List<Stock> stocks;
        if (Main.useDatabaseMode) {
            stocks = DatabaseManager.loadStocks();
        } else {
            stocks = CSVManager.loadStocks(STOCK_FILE);
        }

        if (stocks.isEmpty()) {

            System.out.println("No Stock Data Found.");

            return;
        }

        Stock highest = stocks.get(0);
        Stock lowest = stocks.get(0);

        double totalPrice = 0;
        int totalVolume = 0;

        for (Stock stock : stocks) {

            totalPrice += stock.getPrice();

            totalVolume += stock.getVolume();

            if (stock.getPrice() > highest.getPrice()) {

                highest = stock;
            }

            if (stock.getPrice() < lowest.getPrice()) {

                lowest = stock;
            }
        }

        double average =
                totalPrice / stocks.size();

        System.out.println();

        System.out.println("========================================================");
        System.out.println("               ALGOTRADE DASHBOARD");
        System.out.println("========================================================");

        System.out.println("Market Status      : OPEN");

        System.out.println("Stocks Loaded      : "
                + stocks.size());

        System.out.println("Total Volume       : "
                + totalVolume);

        System.out.printf("Average Price      : %.2f%n",
                average);

        System.out.println();

        System.out.println("Highest Stock");

        System.out.println(
                highest.getStockName()
                        + " ₹"
                        + highest.getPrice());

        System.out.println();

        System.out.println("Lowest Stock");

        System.out.println(
                lowest.getStockName()
                        + " ₹"
                        + lowest.getPrice());

        System.out.println();

        System.out.println("========================================================");
    }

}