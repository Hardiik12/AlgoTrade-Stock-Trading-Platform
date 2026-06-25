package service;

import model.Stock;
import model.Trader;
import model.Transaction;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class DatabaseManager {

    private static String URL = "jdbc:postgresql://localhost:5432/algotrade";
    private static String USER = "postgres";
    private static String PASSWORD = "password";

    static {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("database.properties")) {
            props.load(fis);
            URL = props.getProperty("db.url", URL);
            USER = props.getProperty("db.user", USER);
            PASSWORD = props.getProperty("db.password", PASSWORD);
        } catch (IOException e) {
            // Configuration file missing or unreadable, falling back to default credentials
        }

        // Pre-register PostgreSQL driver class to guarantee visibility
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("CRITICAL: PostgreSQL JDBC Driver not found in classpath! Please place the postgresql-42.7.3.jar inside the execution classpath.");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean checkConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    public static void initializeDatabase() {
        String createStocksTable = "CREATE TABLE IF NOT EXISTS stocks (" +
                "stock_id INT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "sector VARCHAR(100), " +
                "price NUMERIC(15, 2), " +
                "volume INT" +
                ")";

        String createTradersTable = "CREATE TABLE IF NOT EXISTS traders (" +
                "trader_id INT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "balance NUMERIC(15, 2)" +
                ")";

        String createTransactionsTable = "CREATE TABLE IF NOT EXISTS transactions (" +
                "transaction_id INT PRIMARY KEY, " +
                "trader_id INT, " +
                "stock_id INT, " +
                "type VARCHAR(10), " +
                "quantity INT, " +
                "price NUMERIC(15, 2)" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createStocksTable);
            stmt.execute(createTradersTable);
            stmt.execute(createTransactionsTable);
            System.out.println("Database tables checked/created successfully.");

            // Auto-migrate/seed database if it is currently empty
            seedDatabaseIfEmpty();

        } catch (SQLException e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
        }
    }

    private static void seedDatabaseIfEmpty() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Check if stocks table is empty
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM stocks");
            if (rs.next() && rs.getInt(1) == 0) {
                System.out.println("Database is empty. Initializing migration from CSV files...");

                // Seed Stocks
                List<Stock> csvStocks = CSVManager.loadStocks("data/stocks.csv");
                if (!csvStocks.isEmpty()) {
                    saveStocks(csvStocks);
                    System.out.println("Migrated " + csvStocks.size() + " stocks to database.");
                }

                // Seed Traders
                List<Trader> csvTraders = CSVManager.loadTraders("data/traders.csv");
                if (!csvTraders.isEmpty()) {
                    saveTraders(csvTraders);
                    System.out.println("Migrated " + csvTraders.size() + " traders to database.");
                }

                // Seed Transactions
                List<Transaction> csvTransactions = CSVManager.loadTransactions("data/transactions.csv");
                if (!csvTransactions.isEmpty()) {
                    saveTransactions(csvTransactions);
                    System.out.println("Migrated " + csvTransactions.size() + " transactions to database.");
                }

                System.out.println("Data migration completed successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Migration failed: " + e.getMessage());
        }
    }

    // ===================================
    // Stocks CRUD
    // ===================================

    public static List<Stock> loadStocks() {
        List<Stock> stocks = new ArrayList<>();
        String sql = "SELECT * FROM stocks ORDER BY stock_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Stock stock = new Stock(
                        rs.getInt("stock_id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("volume"),
                        rs.getString("sector")
                );
                stocks.add(stock);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stocks;
    }

    public static void saveStocks(List<Stock> stocks) {
        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("TRUNCATE TABLE stocks");
            }
            String sql = "INSERT INTO stocks (stock_id, name, sector, price, volume) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                for (Stock stock : stocks) {
                    pstmt.setInt(1, stock.getStockId());
                    pstmt.setString(2, stock.getStockName());
                    pstmt.setString(3, stock.getSector());
                    pstmt.setDouble(4, stock.getPrice());
                    pstmt.setInt(5, stock.getVolume());
                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================================
    // Traders CRUD
    // ===================================

    public static List<Trader> loadTraders() {
        List<Trader> traders = new ArrayList<>();
        String sql = "SELECT * FROM traders ORDER BY trader_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Trader trader = new Trader(
                        rs.getInt("trader_id"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                );
                traders.add(trader);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return traders;
    }

    public static void saveTraders(List<Trader> traders) {
        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("TRUNCATE TABLE traders");
            }
            String sql = "INSERT INTO traders (trader_id, name, balance) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                for (Trader trader : traders) {
                    pstmt.setInt(1, trader.getTraderId());
                    pstmt.setString(2, trader.getTraderName());
                    pstmt.setDouble(3, trader.getBalance());
                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================================
    // Transactions CRUD
    // ===================================

    public static List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY transaction_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Transaction transaction = new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getInt("trader_id"),
                        rs.getInt("stock_id"),
                        rs.getString("type"),
                        rs.getInt("quantity"),
                        rs.getDouble("price")
                );
                transactions.add(transaction);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    public static void saveTransactions(List<Transaction> transactions) {
        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("TRUNCATE TABLE transactions");
            }
            String sql = "INSERT INTO transactions (transaction_id, trader_id, stock_id, type, quantity, price) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                for (Transaction transaction : transactions) {
                    pstmt.setInt(1, transaction.getTransactionId());
                    pstmt.setInt(2, transaction.getTraderId());
                    pstmt.setInt(3, transaction.getStockId());
                    pstmt.setString(4, transaction.getTransactionType());
                    pstmt.setInt(5, transaction.getQuantity());
                    pstmt.setDouble(6, transaction.getPrice());
                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
