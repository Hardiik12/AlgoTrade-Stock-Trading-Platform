package model;

public class Stock {

    private int stockId;
    private String stockName;
    private double price;
    private int volume;
    private String sector;

    public Stock(int stockId, String stockName, double price, int volume, String sector) {
        this.stockId = stockId;
        this.stockName = stockName;
        this.price = price;
        this.volume = volume;
        this.sector = sector;
    }

    public int getStockId() {
        return stockId;
    }

    public void setStockId(int stockId) {
        this.stockId = stockId;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    @Override
    public String toString() {
        return "Stock ID: " + stockId +
                "\nName: " + stockName +
                "\nPrice: ₹" + price +
                "\nVolume: " + volume +
                "\nSector: " + sector;
    }
}