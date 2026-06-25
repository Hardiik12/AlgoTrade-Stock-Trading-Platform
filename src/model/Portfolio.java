package model;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {

    private int traderId;
    private List<Stock> holdings;

    public Portfolio(int traderId) {
        this.traderId = traderId;
        this.holdings = new ArrayList<>();
    }

    public int getTraderId() {
        return traderId;
    }

    public List<Stock> getHoldings() {
        return holdings;
    }

    public void addStock(Stock stock) {
        holdings.add(stock);
    }

    public boolean removeStock(int stockId) {

        for (int i = 0; i < holdings.size(); i++) {

            if (holdings.get(i).getStockId() == stockId) {
                holdings.remove(i);
                return true;
            }
        }

        return false;
    }

    public void displayPortfolio() {

        if (holdings.isEmpty()) {
            System.out.println("Portfolio is empty.");
            return;
        }

        System.out.println("\n===== PORTFOLIO =====");

        for (Stock stock : holdings) {
            System.out.println(stock);
            System.out.println("-------------------");
        }
    }

    public double calculatePortfolioValue() {

        double total = 0;

        for (Stock stock : holdings) {
            total += stock.getPrice();
        }

        return total;
    }

    @Override
    public String toString() {
        return "Trader ID: " + traderId +
                "\nTotal Holdings: " + holdings.size() +
                "\nPortfolio Value: ₹" + calculatePortfolioValue();
    }
}