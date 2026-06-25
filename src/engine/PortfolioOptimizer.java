package engine;

import model.Stock;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PortfolioOptimizer {

    // ===========================================
    // Recommend Best Portfolio
    // ===========================================

    public void recommendPortfolio(List<Stock> stocks,
                                   double budget) {

        List<Stock> recommended =
                new ArrayList<>();

        stocks.sort(

                Comparator.comparingDouble(
                        Stock::getPrice
                )

        );

        double remaining = budget;

        for (Stock stock : stocks) {

            if (stock.getPrice() <= remaining) {

                recommended.add(stock);

                remaining -= stock.getPrice();

            }

        }

        System.out.println();

        System.out.println("========================================");

        System.out.println(" PORTFOLIO OPTIMIZER");

        System.out.println("========================================");

        System.out.println("Budget : ₹" + budget);

        System.out.println();

        double total = 0;

        for (Stock stock : recommended) {

            System.out.println(

                    stock.getStockName()

                            + "  ₹"

                            + stock.getPrice()

            );

            total += stock.getPrice();

        }

        System.out.println();

        System.out.println("Investment : ₹" + total);

        System.out.println("Remaining : ₹" + remaining);

        System.out.println("========================================");

    }

}