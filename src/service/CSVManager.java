package service;

import model.Stock;
import model.Trader;
import model.Transaction;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVManager {

    // Load Stocks from CSV
    public static List<Stock> loadStocks(String filePath) {

        List<Stock> stocks = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Stock stock = new Stock(
                        Integer.parseInt(data[0]),   // Stock ID
                        data[1],                     // Name
                        Double.parseDouble(data[3]), // Price
                        Integer.parseInt(data[4]),   // Volume
                        data[2]                      // Sector
                );

                stocks.add(stock);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return stocks;
    }

    // Save Stocks to CSV
    public static void saveStocks(String filePath, List<Stock> stocks) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {

            bw.write("StockID,Name,Sector,Price,Volume");
            bw.newLine();

            for (Stock stock : stocks) {

                bw.write(
                        stock.getStockId() + "," +
                                stock.getStockName() + "," +
                                stock.getSector() + "," +
                                stock.getPrice() + "," +
                                stock.getVolume()
                );

                bw.newLine();
            }

            System.out.println("Stocks saved successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load Traders from CSV
    public static List<Trader> loadTraders(String filePath) {
        List<Trader> traders = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Skip header
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Trader trader = new Trader(
                        Integer.parseInt(data[0].trim()),   // Trader ID
                        data[1].trim(),                     // Name
                        Double.parseDouble(data[2].trim())  // Balance
                );
                traders.add(trader);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return traders;
    }

    // Save Traders to CSV
    public static void saveTraders(String filePath, List<Trader> traders) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("TraderID,Name,Balance");
            bw.newLine();
            for (Trader trader : traders) {
                bw.write(
                        trader.getTraderId() + "," +
                        trader.getTraderName() + "," +
                        trader.getBalance()
                );
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load Transactions from CSV
    public static List<Transaction> loadTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Skip header
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Transaction transaction = new Transaction(
                        Integer.parseInt(data[0].trim()),   // Transaction ID
                        Integer.parseInt(data[1].trim()),   // Trader ID
                        Integer.parseInt(data[2].trim()),   // Stock ID
                        data[3].trim(),                     // Type (BUY/SELL)
                        Integer.parseInt(data[4].trim()),   // Quantity
                        Double.parseDouble(data[5].trim())  // Price
                );
                transactions.add(transaction);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    // Save Transactions to CSV
    public static void saveTransactions(String filePath, List<Transaction> transactions) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("TransactionID,TraderID,StockID,Type,Quantity,Price");
            bw.newLine();
            for (Transaction transaction : transactions) {
                bw.write(
                        transaction.getTransactionId() + "," +
                        transaction.getTraderId() + "," +
                        transaction.getStockId() + "," +
                        transaction.getTransactionType() + "," +
                        transaction.getQuantity() + "," +
                        transaction.getPrice()
                );
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}