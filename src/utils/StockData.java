package utils;

import model.Stock;
import java.util.ArrayList;
import java.util.List;

public class StockData {

    public static List<Stock> loadStocks() {

        List<Stock> stocks = new ArrayList<>();

        stocks.add(new Stock(101, "TCS", 3500, 12000, "IT"));
        stocks.add(new Stock(102, "Infosys", 1800, 15000, "IT"));
        stocks.add(new Stock(103, "Wipro", 450, 20000, "IT"));
        stocks.add(new Stock(104, "HDFC", 1650, 18000, "Banking"));
        stocks.add(new Stock(105, "ICICI", 980, 25000, "Banking"));
        stocks.add(new Stock(106, "SBI", 650, 30000, "Banking"));
        stocks.add(new Stock(107, "Reliance", 2800, 22000, "Energy"));
        stocks.add(new Stock(108, "ONGC", 250, 27000, "Energy"));
        stocks.add(new Stock(109, "Adani Ports", 1200, 16000, "Logistics"));
        stocks.add(new Stock(110, "Asian Paints", 3100, 11000, "Manufacturing"));

        return stocks;
    }
}