package utils;

import model.Stock;
import model.Trader;
import service.StockManager;
import service.PortfolioManager;
import service.TransactionManager;

public class ReportGenerator {

    public static void generateReport(

            StockManager stockManager,

            PortfolioManager portfolioManager,

            TransactionManager transactionManager) {

        System.out.println();
        System.out.println("====================================================");
        System.out.println("             ALGOTRADE ANALYTICS REPORT");
        System.out.println("====================================================");

        System.out.println();

        System.out.println("Total Stocks              : "
                + stockManager.getTotalStocks());

        System.out.println("Total Transactions        : "
                + transactionManager.getTransactionCount());

        System.out.println("Trading Volume            : "
                + transactionManager.getTotalQuantity());

        System.out.println();

        System.out.println("Total Buy Amount          : ₹"
                + transactionManager.getTotalBuyAmount());

        System.out.println("Total Sell Amount         : ₹"
                + transactionManager.getTotalSellAmount());

        System.out.println();

        Stock highest =
                stockManager.getHighestPriceStock();

        if (highest != null) {

            System.out.println("Highest Priced Stock      : "
                    + highest.getStockName());

            System.out.println("Highest Price             : ₹"
                    + highest.getPrice());
        }

        System.out.println();

        Stock lowest =
                stockManager.getLowestPriceStock();

        if (lowest != null) {

            System.out.println("Lowest Priced Stock       : "
                    + lowest.getStockName());

            System.out.println("Lowest Price              : ₹"
                    + lowest.getPrice());
        }

        System.out.println();

        System.out.println("Portfolio Value           : ₹"
                + portfolioManager.calculatePortfolioValue());

        Trader trader =
                portfolioManager.getTrader();

        System.out.println("Trader Name               : "
                + trader.getTraderName());

        System.out.println("Available Balance         : ₹"
                + trader.getBalance());

        System.out.println();

        System.out.println("====================================================");
    }
}