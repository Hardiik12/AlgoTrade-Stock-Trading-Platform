package utils;

public class DisplayHelper {

    public static void printHeader() {

        System.out.println("\n======================================");
        System.out.println("         ALGOTRADE SYSTEM");
        System.out.println("======================================");
    }

    public static void printMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. View All Stocks");
        System.out.println("2. Search Stock");
        System.out.println("3. Display Portfolio");
        System.out.println("4. Exit");
        System.out.print("Enter Choice: ");
    }
}