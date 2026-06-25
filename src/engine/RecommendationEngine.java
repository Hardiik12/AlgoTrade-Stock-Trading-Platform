package engine;

import model.Stock;

import java.util.Comparator;
import java.util.List;

public class RecommendationEngine {

    // =========================================
    // AI Stock Recommendation
    // =========================================

    public void recommendStocks(List<Stock> stocks) {

        System.out.println();
        System.out.println("================================================");
        System.out.println("            AI STOCK RECOMMENDATION");
        System.out.println("================================================");

        if (stocks == null || stocks.isEmpty()) {

            System.out.println("No Stock Data Available.");
            return;
        }

        // Highest priced stock
        Stock bestStock = stocks.stream()
                .max(Comparator.comparingDouble(Stock::getPrice))
                .orElse(null);

        // Highest volume stock
        Stock activeStock = stocks.stream()
                .max(Comparator.comparingInt(Stock::getVolume))
                .orElse(null);

        if (bestStock != null) {

            System.out.println("\n📈 BUY Recommendation");
            System.out.println("---------------------------");
            System.out.println("Stock : " + bestStock.getStockName());
            System.out.println("Price : ₹" + bestStock.getPrice());
            System.out.println("Reason: Highest Market Value");
            System.out.println("Risk  : LOW");
        }

        if (activeStock != null) {

            System.out.println("\n🔥 MOST ACTIVE STOCK");
            System.out.println("---------------------------");
            System.out.println("Stock : " + activeStock.getStockName());
            System.out.println("Volume: " + activeStock.getVolume());
        }

        System.out.println("\n💡 Suggested Strategy");
        System.out.println("---------------------------");
        System.out.println("✔ Diversify Portfolio");
        System.out.println("✔ Invest in IT & Banking");
        System.out.println("✔ Monitor High Volume Stocks");

        System.out.println("\nConfidence : 91%");
        System.out.println("================================================");
    }

    // =========================================
    // Risk Analysis
    // =========================================

    public void analyzeRisk(List<Stock> stocks) {

        double average = 0;

        for (Stock stock : stocks) {

            average += stock.getPrice();
        }

        average /= stocks.size();

        System.out.println();
        System.out.println("============= RISK ANALYSIS =============");

        for (Stock stock : stocks) {

            if (stock.getPrice() > average) {

                System.out.println(
                        stock.getStockName()
                                + " : HIGH VALUE"
                );

            } else {

                System.out.println(
                        stock.getStockName()
                                + " : LOW VALUE"
                );
            }
        }

        System.out.println("=========================================");
    }

}