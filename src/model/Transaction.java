package model;

public class Transaction {

    private int transactionId;
    private int traderId;
    private int stockId;
    private String transactionType; // BUY or SELL
    private int quantity;
    private double price;

    public Transaction(int transactionId, int traderId,
                       int stockId, String transactionType,
                       int quantity, double price) {

        this.transactionId = transactionId;
        this.traderId = traderId;
        this.stockId = stockId;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.price = price;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getTraderId() {
        return traderId;
    }

    public int getStockId() {
        return stockId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getTotalAmount() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return "\nTransaction ID : " + transactionId +
                "\nTrader ID      : " + traderId +
                "\nStock ID       : " + stockId +
                "\nType           : " + transactionType +
                "\nQuantity       : " + quantity +
                "\nPrice          : ₹" + price +
                "\nTotal Amount   : ₹" + getTotalAmount();
    }
}