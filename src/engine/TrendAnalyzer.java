package engine;

import model.Stock;

import java.util.List;

public class TrendAnalyzer {

    // ==========================================
    // Analyze Complete Market
    // ==========================================

    public void analyzeMarket(List<Stock> stocks) {

        int bullish = 0;
        int bearish = 0;

        for (Stock stock : stocks) {

            double change = calculateChange(stock);

            if (change > 0) {

                bullish++;

            } else if (change < 0) {

                bearish++;
            }

        }

        System.out.println();
        System.out.println("==========================================");
        System.out.println("          MARKET TREND ANALYSIS");
        System.out.println("==========================================");

        if (bullish > bearish) {

            System.out.println("Overall Market : 📈 BULLISH");

        } else if (bearish > bullish) {

            System.out.println("Overall Market : 📉 BEARISH");

        } else {

            System.out.println("Overall Market : ➜ STABLE");
        }

        System.out.println();

        System.out.println("Bullish Stocks : " + bullish);

        System.out.println("Bearish Stocks : " + bearish);

        System.out.println("==========================================");
    }

    // ==========================================
    // Individual Stock Trend
    // ==========================================

    public void analyzeStock(Stock stock) {

        double change = calculateChange(stock);

        System.out.println();

        System.out.println(stock.getStockName());

        if (change > 0) {

            System.out.printf("📈 Growing %.2f%%\n", change);

        } else if (change < 0) {

            System.out.printf("📉 Falling %.2f%%\n", Math.abs(change));

        } else {

            System.out.println("➜ Stable");
        }

    }

    // ==========================================
    // Random Market Trend
    // ==========================================

    private double calculateChange(Stock stock) {

        /*
         For now we compare against the stock's base price.
         Later we'll store previousPrice and use:
         ((currentPrice - previousPrice)/previousPrice)*100
        */

        return Math.random() * 10 - 5;
    }

}