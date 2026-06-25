package engine;

import model.Stock;
import service.CSVManager;
import service.DatabaseManager;
import main.Main;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MarketEngine {

    private List<Stock> stocks;

    public MarketEngine(String filePath) {

        if (Main.useDatabaseMode) {
            stocks = DatabaseManager.loadStocks();
        } else {
            stocks = CSVManager.loadStocks(filePath);
        }
    }

    // ===============================
    // Set Stocks
    // ===============================

    public void setStocks(List<Stock> stocks) {
        this.stocks = stocks;
    }

    // ===============================
    // Get All Stocks
    // ===============================

    public List<Stock> getStocks() {

        return stocks;
    }

    // ===============================
    // Total Stocks
    // ===============================

    public int getTotalStocks() {

        return stocks.size();
    }

    // ===============================
    // Highest Price
    // ===============================

    public Stock getHighestStock() {

        return stocks.stream()

                .max(Comparator.comparingDouble(Stock::getPrice))

                .orElse(null);
    }

    // ===============================
    // Lowest Price
    // ===============================

    public Stock getLowestStock() {

        return stocks.stream()

                .min(Comparator.comparingDouble(Stock::getPrice))

                .orElse(null);
    }

    // ===============================
    // Average Price
    // ===============================

    public double getAveragePrice() {

        double total = 0;

        for (Stock stock : stocks) {

            total += stock.getPrice();
        }

        return total / stocks.size();
    }

    // ===============================
    // Total Volume
    // ===============================

    public int getTotalVolume() {

        int volume = 0;

        for (Stock stock : stocks) {

            volume += stock.getVolume();
        }

        return volume;
    }

    // ===============================
    // Search by ID
    // ===============================

    public Stock searchById(int id) {

        for (Stock stock : stocks) {

            if (stock.getStockId() == id)

                return stock;
        }

        return null;
    }

    // ===============================
    // Search by Name
    // ===============================

    public Stock searchByName(String name) {

        for (Stock stock : stocks) {

            if (stock.getStockName()

                    .equalsIgnoreCase(name))

                return stock;
        }

        return null;
    }

    // ===============================
    // Display All
    // ===============================

    public void displayStocks() {

        for (Stock stock : stocks) {

            System.out.println(stock);

            System.out.println("--------------------------");
        }

    }

    // ===============================
    // Top 5 Highest Stocks
    // ===============================

    public void topFiveStocks() {

        stocks.sort(

                Comparator.comparingDouble(

                        Stock::getPrice

                ).reversed()

        );

        System.out.println();

        System.out.println("TOP 5 STOCKS");

        System.out.println("---------------------");

        for (int i = 0;

             i < Math.min(5, stocks.size());

             i++) {

            System.out.println(

                    (i + 1) + ". "

                            + stocks.get(i)

            );

            System.out.println("---------------------");

        }

    }

    // ===============================
    // Sector Analysis
    // ===============================

    public void sectorAnalysis() {

        Map<String, Integer> sectorMap

                = new TreeMap<>();

        for (Stock stock : stocks) {

            sectorMap.put(

                    stock.getSector(),

                    sectorMap.getOrDefault(

                            stock.getSector(),

                            0

                    ) + 1

            );

        }

        System.out.println();

        System.out.println("SECTOR ANALYSIS");

        System.out.println("--------------------");

        for (String sector : sectorMap.keySet()) {

            System.out.println(

                    sector

                            + " : "

                            + sectorMap.get(sector)

                            + " Companies"

            );

        }

    }

    // ===============================
    // Dashboard
    // ===============================

    public void dashboard() {

        System.out.println();

        System.out.println("====================================================");

        System.out.println("               ALGOTRADE DASHBOARD");

        System.out.println("====================================================");

        System.out.println("Market Status : OPEN");

        System.out.println("Stocks Loaded : "

                + getTotalStocks());

        System.out.println("Total Volume : "

                + getTotalVolume());

        System.out.printf(

                "Average Price : ₹%.2f%n",

                getAveragePrice()

        );

        System.out.println();

        System.out.println(

                "Highest Stock : "

                        + getHighestStock().getStockName()

                        + " ₹"

                        + getHighestStock().getPrice()

        );

        System.out.println(

                "Lowest Stock : "

                        + getLowestStock().getStockName()

                        + " ₹"

                        + getLowestStock().getPrice()

        );

        System.out.println();

        System.out.println("====================================================");

    }

    // ===================================
    // Refresh Market
    // ===================================

    public void refreshMarket() {

        PriceSimulator simulator = new PriceSimulator();

        simulator.refreshMarket(stocks);
    }

    // ===================================
    // AI Recommendation
    // ===================================

    public void showRecommendations() {

        RecommendationEngine recommendationEngine = new RecommendationEngine();

        recommendationEngine.recommendStocks(stocks);
    }

    // ===================================
    // Recommend Portfolio
    // ===================================

    public void recommendPortfolio(double budget) {

        PortfolioOptimizer optimizer = new PortfolioOptimizer();

        optimizer.recommendPortfolio(stocks, budget);
    }

}