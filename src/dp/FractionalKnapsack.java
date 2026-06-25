package dp;

import java.util.Arrays;

public class FractionalKnapsack {

    public static class StockItem {
        public String name;
        public double cost;
        public double profit;
        public double ratio;

        public StockItem(String name, double cost, double profit) {
            this.name = name;
            this.cost = cost;
            this.profit = profit;
            this.ratio = profit / cost;
        }
    }

    public double getMaxValue(StockItem[] items, double capacity) {
        // Sort items by profit/cost ratio in descending order
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalProfit = 0;
        double remainingCapacity = capacity;

        System.out.println("\n--- Fractional Knapsack Allocation ---");
        System.out.printf("%-15s %-12s %-12s %-10s %-10s%n", "Stock", "Price (Cost)", "Profit Est", "Ratio", "Allocation");
        System.out.println("-----------------------------------------------------------------");

        for (StockItem item : items) {
            if (remainingCapacity <= 0) break;

            if (item.cost <= remainingCapacity) {
                // Take whole stock item
                remainingCapacity -= item.cost;
                totalProfit += item.profit;
                System.out.printf("%-15s ₹%-11.2f ₹%-11.2f %-10.4f %-10s%n", item.name, item.cost, item.profit, item.ratio, "100% (1.0)");
            } else {
                // Take fraction
                double fraction = remainingCapacity / item.cost;
                totalProfit += item.profit * fraction;
                System.out.printf("%-15s ₹%-11.2f ₹%-11.2f %-10.4f %-10.2f%%%n", item.name, item.cost, item.profit, item.ratio, fraction * 100);
                remainingCapacity = 0;
            }
        }

        System.out.println("-----------------------------------------------------------------");
        System.out.printf("Total Return (Profit Estimate): ₹%.2f%n", totalProfit);
        System.out.printf("Remaining Budget: ₹%.2f%n", remainingCapacity);
        System.out.println("=================================================================");

        return totalProfit;
    }
}
