package model;

public class Trader {

    private int traderId;
    private String traderName;
    private double balance;

    public Trader(int traderId, String traderName, double balance) {
        this.traderId = traderId;
        this.traderName = traderName;
        this.balance = balance;
    }

    public int getTraderId() {
        return traderId;
    }

    public void setTraderId(int traderId) {
        this.traderId = traderId;
    }

    public String getTraderName() {
        return traderName;
    }

    public void setTraderName(String traderName) {
        this.traderName = traderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "Trader ID: " + traderId +
                "\nName: " + traderName +
                "\nBalance: ₹" + balance;
    }
}