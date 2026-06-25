package menu;

import model.Stock;
import service.CSVManager;
import service.DatabaseManager;
import main.Main;

import java.util.List;
import java.util.Scanner;

public class StockMenu {

    private static final String FILE_PATH = "data/stocks.csv";

    private List<Stock> stocks;

    private Scanner scanner;

    public StockMenu() {

        scanner = new Scanner(System.in);

        if (Main.useDatabaseMode) {
            stocks = DatabaseManager.loadStocks();
        } else {
            stocks = CSVManager.loadStocks(FILE_PATH);
        }
    }

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("      STOCK MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Display All Stocks");
            System.out.println("2. Search Stock");
            System.out.println("3. Add Stock");
            System.out.println("4. Delete Stock");
            System.out.println("5. Update Stock Price");
            System.out.println("6. Save Stocks");
            System.out.println("7. Reload Stocks");
            System.out.println("8. Back");

            System.out.print("\nEnter Choice : ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    displayStocks();
                    break;

                case 2:

                    searchStock();
                    break;

                case 3:

                    addStock();
                    break;

                case 4:

                    deleteStock();
                    break;

                case 5:

                    updatePrice();
                    break;

                case 6:

                    if (Main.useDatabaseMode) {
                        DatabaseManager.saveStocks(stocks);
                        System.out.println("Stocks saved to Database.");
                    } else {
                        CSVManager.saveStocks(FILE_PATH, stocks);
                    }

                    break;

                case 7:

                    if (Main.useDatabaseMode) {
                        stocks = DatabaseManager.loadStocks();
                    } else {
                        stocks = CSVManager.loadStocks(FILE_PATH);
                    }

                    System.out.println("Stocks Reloaded.");

                    break;

                case 8:

                    return;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (true);

    }

    private void displayStocks() {

        System.out.println("\n========== STOCK LIST ==========");

        for (Stock stock : stocks) {

            System.out.println(stock);
        }

    }

    private void searchStock() {

        System.out.print("Enter Stock ID : ");

        int id = scanner.nextInt();

        for (Stock stock : stocks) {

            if (stock.getStockId() == id) {

                System.out.println(stock);

                return;
            }

        }

        System.out.println("Stock Not Found.");

    }

    private void addStock() {

        System.out.print("Stock ID : ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Stock Name : ");
        String name = scanner.nextLine();

        System.out.print("Sector : ");
        String sector = scanner.nextLine();

        System.out.print("Price : ");
        double price = scanner.nextDouble();

        System.out.print("Volume : ");
        int volume = scanner.nextInt();

        Stock stock = new Stock(
                id,
                name,
                price,
                volume,
                sector
        );

        stocks.add(stock);

        System.out.println("Stock Added.");

    }

    private void deleteStock() {

        System.out.print("Enter Stock ID : ");

        int id = scanner.nextInt();

        stocks.removeIf(s -> s.getStockId() == id);

        System.out.println("Stock Deleted.");

    }

    private void updatePrice() {

        System.out.print("Stock ID : ");

        int id = scanner.nextInt();

        System.out.print("New Price : ");

        double price = scanner.nextDouble();

        for (Stock stock : stocks) {

            if (stock.getStockId() == id) {

                stock.setPrice(price);

                System.out.println("Price Updated.");

                return;

            }

        }

        System.out.println("Stock Not Found.");

    }

}