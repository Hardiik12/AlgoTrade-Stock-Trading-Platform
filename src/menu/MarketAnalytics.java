package menu;

import model.Stock;
import service.CSVManager;
import service.DatabaseManager;
import main.Main;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MarketAnalytics {

    private static final String FILE_PATH = "data/stocks.csv";

    public static void showAnalytics() {

        List<Stock> stocks;
        if (Main.useDatabaseMode) {
            stocks = DatabaseManager.loadStocks();
        } else {
            stocks = CSVManager.loadStocks(FILE_PATH);
        }

        if (stocks.isEmpty()) {

            System.out.println("No Stock Data Available.");

            return;
        }

        System.out.println();
        System.out.println("====================================================");
        System.out.println("              MARKET ANALYTICS");
        System.out.println("====================================================");

        highestPrice(stocks);

        lowestPrice(stocks);

        averagePrice(stocks);

        totalVolume(stocks);

        sectorAnalysis(stocks);

        topFiveStocks(stocks);

        System.out.println("====================================================");
    }

    // Highest Stock

    private static void highestPrice(List<Stock> stocks) {

        Stock highest = stocks.stream()

                .max(Comparator.comparingDouble(Stock::getPrice))

                .orElse(null);

        if (highest != null) {

            System.out.println("\nHighest Priced Stock");

            System.out.println("---------------------");

            System.out.println(highest);
        }
    }

    // Lowest Stock

    private static void lowestPrice(List<Stock> stocks) {

        Stock lowest = stocks.stream()

                .min(Comparator.comparingDouble(Stock::getPrice))

                .orElse(null);

        if (lowest != null) {

            System.out.println("\nLowest Priced Stock");

            System.out.println("--------------------");

            System.out.println(lowest);
        }
    }

    // Average Price

    private static void averagePrice(List<Stock> stocks) {

        double sum = 0;

        for (Stock stock : stocks) {

            sum += stock.getPrice();
        }

        System.out.printf("\nAverage Stock Price : ₹%.2f%n",
                sum / stocks.size());
    }

    // Trading Volume

    private static void totalVolume(List<Stock> stocks) {

        int total = 0;

        for (Stock stock : stocks) {

            total += stock.getVolume();
        }

        System.out.println("Total Trading Volume : "
                + total);
    }

    // Sector Analysis

    private static void sectorAnalysis(List<Stock> stocks) {

        System.out.println("\nSector Analysis");

        System.out.println("----------------");

        Map<String, Integer> sectors =
                new TreeMap<>();

        for (Stock stock : stocks) {

            sectors.put(

                    stock.getSector(),

                    sectors.getOrDefault(
                            stock.getSector(),
                            0
                    ) + 1

            );
        }

        for (String sector : sectors.keySet()) {

            System.out.println(

                    sector
                            + " : "
                            + sectors.get(sector)
                            + " Stocks"

            );
        }

    }

    // Top 5 Stocks

    private static void topFiveStocks(List<Stock> stocks) {

        System.out.println("\nTop 5 Highest Priced Stocks");

        System.out.println("---------------------------");

        stocks.sort(

                Comparator.comparingDouble(
                        Stock::getPrice
                ).reversed()

        );

        int count = 0;

        for (Stock stock : stocks) {

            System.out.println(stock);

            System.out.println("----------------");

            count++;

            if (count == 5)

                break;
        }

    }

}