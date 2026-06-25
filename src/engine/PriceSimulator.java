package engine;

import model.Stock;

import java.util.List;
import java.util.Random;

public class PriceSimulator {

    private Random random;

    public PriceSimulator() {

        random = new Random();
    }

    // ===================================
    // Refresh Market
    // ===================================

    public void refreshMarket(List<Stock> stocks) {

        System.out.println();
        System.out.println("=======================================");
        System.out.println("      LIVE MARKET UPDATE");
        System.out.println("=======================================");

        for (Stock stock : stocks) {

            double oldPrice = stock.getPrice();

            // Random change between -5% and +5%
            double percent = -5 + random.nextDouble() * 10;

            double newPrice = oldPrice + (oldPrice * percent / 100);

            newPrice = Math.round(newPrice * 100.0) / 100.0;

            stock.setPrice(newPrice);

            printChange(stock.getStockName(), oldPrice, newPrice);
        }

        System.out.println("=======================================");
    }

    // ===================================
    // Print Price Change
    // ===================================

    private void printChange(String name,
                             double oldPrice,
                             double newPrice) {

        String symbol;

        if (newPrice > oldPrice) {

            symbol = "📈";

        } else if (newPrice < oldPrice) {

            symbol = "📉";

        } else {

            symbol = "➜";
        }

        System.out.printf(
                "%-20s ₹%-10.2f -> ₹%-10.2f %s%n",
                name,
                oldPrice,
                newPrice,
                symbol
        );
    }

}