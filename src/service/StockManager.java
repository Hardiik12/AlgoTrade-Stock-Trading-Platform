package service;

import model.Stock;
import trees.BST;
import trees.AVLTree;

import java.util.ArrayList;
import java.util.List;

public class StockManager {

    private List<Stock> stockList;

    private BST bst;
    private AVLTree avl;

    public StockManager(BST bst,
                        AVLTree avl) {

        this.bst = bst;
        this.avl = avl;

        stockList = new ArrayList<>();
    }

    // --------------------------
    // Add Stock
    // --------------------------

    public boolean addStock(Stock stock) {

        if (searchStock(stock.getStockId()) != null) {

            System.out.println(
                    "Stock ID already exists."
            );

            return false;
        }

        stockList.add(stock);

        bst.insert(stock);
        avl.insert(stock);

        System.out.println(
                "Stock Added Successfully."
        );

        return true;
    }

    // --------------------------
    // Search Stock
    // --------------------------

    public Stock searchStock(int stockId) {

        for (Stock stock : stockList) {

            if (stock.getStockId() == stockId) {

                return stock;
            }
        }

        return null;
    }

    // --------------------------
    // Update Price
    // --------------------------

    public boolean updatePrice(int stockId,
                               double newPrice) {

        Stock stock =
                searchStock(stockId);

        if (stock == null) {

            return false;
        }

        stock.setPrice(newPrice);

        return true;
    }

    // --------------------------
    // Delete Stock
    // --------------------------

    public boolean deleteStock(int stockId) {

        Stock stock =
                searchStock(stockId);

        if (stock == null) {

            return false;
        }

        stockList.remove(stock);

        // Optional:
        // bst.delete(stockId);
        // avl.delete(stockId);

        return true;
    }

    // --------------------------
    // Display All
    // --------------------------

    public void displayStocks() {

        if (stockList.isEmpty()) {

            System.out.println(
                    "No Stocks Available."
            );

            return;
        }

        System.out.println(
                "\n============= STOCK LIST ============="
        );

        for (Stock stock : stockList) {

            System.out.println(stock);
        }
    }

    // --------------------------
    // Total Stocks
    // --------------------------

    public int getTotalStocks() {

        return stockList.size();
    }

    // --------------------------
    // Highest Price Stock
    // --------------------------

    public Stock getHighestPriceStock() {

        if (stockList.isEmpty())
            return null;

        Stock highest =
                stockList.get(0);

        for (Stock stock : stockList) {

            if (stock.getPrice()
                    > highest.getPrice()) {

                highest = stock;
            }
        }

        return highest;
    }

    // --------------------------
    // Lowest Price Stock
    // --------------------------

    public Stock getLowestPriceStock() {

        if (stockList.isEmpty())
            return null;

        Stock lowest =
                stockList.get(0);

        for (Stock stock : stockList) {

            if (stock.getPrice()
                    < lowest.getPrice()) {

                lowest = stock;
            }
        }

        return lowest;
    }

    // --------------------------
    // Get All Stocks
    // --------------------------

    public List<Stock> getAllStocks() {

        return stockList;
    }
}