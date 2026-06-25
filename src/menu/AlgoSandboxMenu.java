package menu;

import model.Stock;
import trees.BST;
import trees.AVLTree;
import trees.BTree;
import trees.BPlusTree;
import rangequeries.SegmentTree;
import rangequeries.FenwickTree;
import graphs.Graph;
import graphs.BFS;
import graphs.DFS;
import graphs.KruskalMST;
import graphs.PrimMST;
import graphs.Dijkstra;
import graphs.BellmanFord;
import graphs.FloydWarshall;
import graphs.TopologicalSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.HeapSort;
import sorting.CountingSort;
import sorting.RadixSort;
import dp.ActivitySelection;
import dp.Knapsack01;
import dp.FractionalKnapsack;
import dp.LIS;

import java.util.List;
import java.util.Scanner;

public class AlgoSandboxMenu {

    public static void showMenu(List<Stock> stocks, Scanner scanner) {
        int choice;

        do {
            System.out.println();
            System.out.println("====================================================");
            System.out.println("              ALGORITHMS & DSA SANDBOX");
            System.out.println("====================================================");
            System.out.println("1. Balanced Search Trees (BST, AVL, B-Tree, B+ Tree)");
            System.out.println("2. Range Query Structures (Segment & Fenwick Trees)");
            System.out.println("3. Graph Algorithms (BFS, DFS, Prim & Kruskal MST)");
            System.out.println("4. Shortest Path Optimization & Topological Sorting");
            System.out.println("5. Advanced Sorting (Merge, Quick, Heap, Linear)");
            System.out.println("6. Greedy & Dynamic Programming (Knapsacks, LIS, etc)");
            System.out.println("7. Back to Dashboard");
            System.out.println("====================================================");
            System.out.print("Enter Choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    runTreesDemo(stocks);
                    break;
                case 2:
                    runRangeQueriesDemo(stocks);
                    break;
                case 3:
                    runGraphsDemo();
                    break;
                case 4:
                    runShortestPathDemo();
                    break;
                case 5:
                    runSortingDemo(stocks, scanner);
                    break;
                case 6:
                    runGreedyAndDPDemo();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (true);
    }

    private static void runTreesDemo(List<Stock> stocks) {
        System.out.println("\n>>> BALANCED SEARCH TREES DEMO <<<");
        if (stocks.isEmpty()) {
            System.out.println("No stock data available to populate trees.");
            return;
        }

        // Initialize trees
        BST bst = new BST();
        AVLTree avl = new AVLTree();
        BTree bTree = new BTree();
        BPlusTree bPlus = new BPlusTree();

        System.out.println("Populating Trees with Stock IDs from stocks.csv...");
        for (Stock stock : stocks) {
            bst.insert(stock);
            avl.insert(stock);
            bTree.insert(stock.getStockId());
            bPlus.insert(stock.getStockId());
        }

        System.out.println("\n[BST Inorder Traversal - Sorted Stock IDs]");
        bst.displayInorder();

        System.out.println("\n[AVL Inorder Traversal - Sorted Balanced List]");
        avl.displayInorder();

        System.out.println("\n[B-Tree Keys (Order=3)]");
        bTree.display();

        System.out.println("\n[B+ Tree Leaf Nodes Listing]");
        bPlus.display();

        System.out.println("\n[B+ Tree Range Query for Stock IDs between 102 and 108]");
        bPlus.rangeQuery(102, 108);
    }

    private static void runRangeQueriesDemo(List<Stock> stocks) {
        System.out.println("\n>>> RANGE QUERY STRUCTURES DEMO <<<");
        if (stocks.isEmpty()) {
            System.out.println("No stock data available.");
            return;
        }

        int[] prices = stocks.stream().mapToInt(s -> (int) s.getPrice()).toArray();
        System.out.println("Original Stock Prices Array:");
        for (int i = 0; i < prices.length; i++) {
            System.out.println("Index " + i + " (" + stocks.get(i).getStockName() + "): ₹" + prices[i]);
        }

        System.out.println("\nBuilding Segment Tree and Fenwick Tree...");
        SegmentTree segmentTree = new SegmentTree(prices);
        FenwickTree fenwickTree = new FenwickTree(prices.length);
        fenwickTree.build(prices);

        segmentTree.displayTree();
        fenwickTree.display();

        System.out.println("\n1. Query Max Price in Index Range [1 to 5]: ₹" + segmentTree.queryMax(1, 5));
        System.out.println("2. Query Range Sum of Prices in Index Range [0 to 3]: ₹" + fenwickTree.getRangeSum(0, 3));

        System.out.println("\nUpdating Index 2 (Reliance) price to ₹4500 in both structures...");
        segmentTree.update(2, 4500);
        fenwickTree.update(2, 4500 - prices[2]); // Update delta

        System.out.println("New Max Price in Index Range [1 to 5]: ₹" + segmentTree.queryMax(1, 5));
        System.out.println("New Range Sum of Prices in Index Range [0 to 3]: ₹" + fenwickTree.getRangeSum(0, 3));
    }

    private static void runGraphsDemo() {
        System.out.println("\n>>> GRAPH ALGORITHMS DEMO <<<");
        System.out.println("Sectors: IT, Banking, Energy, Oil, Consumer, Infrastructure");

        // BFS / DFS
        System.out.println("\n[Running BFS & DFS on Sector Connectivity Graph]");
        Graph graph = new Graph();
        graph.addEdge("IT", "Banking");
        graph.addEdge("IT", "Consumer");
        graph.addEdge("Banking", "Infrastructure");
        graph.addEdge("Energy", "Oil");
        graph.addEdge("Oil", "Infrastructure");

        BFS bfs = new BFS(graph);
        bfs.traverse("IT");

        DFS dfs = new DFS(graph);
        dfs.traverse("IT");

        // MST
        System.out.println("\n[Modeling Optimal Portfolio Diversification Minimum Spanning Tree]");
        KruskalMST kruskal = new KruskalMST(6);
        PrimMST prim = new PrimMST(6);

        // Add weighted dependency edges
        int[][] edges = {
                {0, 1, 2}, {0, 4, 4}, {1, 2, 3}, {1, 5, 7}, {2, 3, 1}, {3, 5, 5}, {4, 5, 8}
        };

        for (int[] edge : edges) {
            kruskal.addEdge(edge[0], edge[1], edge[2]);
            prim.addEdge(edge[0], edge[1], edge[2]);
        }

        kruskal.findMST();
        prim.findMST();
    }

    private static void runShortestPathDemo() {
        System.out.println("\n>>> SHORTEST PATH OPTIMIZATION <<<");

        // Dijkstra
        System.out.println("\n[Dijkstra: Minimum Transaction Costs NSE -> Exchanges]");
        Dijkstra dijkstra = new Dijkstra();
        dijkstra.addEdge("NSE", "BSE", 2);
        dijkstra.addEdge("NSE", "LSE", 8);
        dijkstra.addEdge("BSE", "LSE", 4);
        dijkstra.addEdge("LSE", "NYSE", 3);
        dijkstra.addEdge("BSE", "NYSE", 12);
        dijkstra.shortestPath("NSE");

        // Bellman Ford
        System.out.println("\n[Bellman-Ford: Checking Exchange Arbitrage Loops]");
        BellmanFord bf = new BellmanFord();
        bf.addEdge("NSE", "BSE", 2);
        bf.addEdge("BSE", "LSE", -5); // Arbitrage opportunity
        bf.addEdge("LSE", "NYSE", 4);
        bf.addEdge("NYSE", "NSE", 1);
        bf.shortestPath("NSE");

        // Floyd Warshall
        System.out.println("\n[Floyd-Warshall: All-Pairs Financial Shortest Paths (Matrix)]");
        FloydWarshall fw = new FloydWarshall(4);
        fw.addEdge(0, 1, 3);
        fw.addEdge(1, 2, 5);
        fw.addEdge(0, 2, 9);
        fw.addEdge(2, 3, 1);
        fw.findShortestPaths();

        // Topological Sort
        System.out.println("\n[Topological Sort: Order Settlement Phase Steps]");
        System.out.println("0: Order Entry, 1: Risk Management, 2: Clearing, 3: Settlement");
        TopologicalSort ts = new TopologicalSort(4);
        ts.addEdge(0, 1);
        ts.addEdge(1, 2);
        ts.addEdge(2, 3);
        ts.sort();
    }

    private static void runSortingDemo(List<Stock> stocks, Scanner scanner) {
        System.out.println("\n>>> ADVANCED SORTING & DATA RANKING <<<");
        if (stocks.isEmpty()) {
            System.out.println("No stock data available.");
            return;
        }

        int[] volumes = stocks.stream().mapToInt(Stock::getVolume).toArray();
        System.out.print("Original Stock Volumes: ");
        printArray(volumes);

        System.out.println("\nSelect Sorting Algorithm to Rank Volumes:");
        System.out.println("1. Merge Sort (Stable)");
        System.out.println("2. Quick Sort (In-Place)");
        System.out.println("3. Heap Sort (Logarithmic)");
        System.out.println("4. Counting Sort (Linear)");
        System.out.println("5. Radix Sort (Linear)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();

        int[] sorted = volumes.clone();

        switch (choice) {
            case 1:
                new MergeSort().sort(sorted);
                System.out.print("Sorted by Merge Sort: ");
                break;
            case 2:
                new QuickSort().sort(sorted);
                System.out.print("Sorted by Quick Sort: ");
                break;
            case 3:
                new HeapSort().sort(sorted);
                System.out.print("Sorted by Heap Sort: ");
                break;
            case 4:
                new CountingSort().sort(sorted);
                System.out.print("Sorted by Counting Sort: ");
                break;
            case 5:
                new RadixSort().sort(sorted);
                System.out.print("Sorted by Radix Sort: ");
                break;
            default:
                System.out.println("Invalid Choice. Defaulting to Merge Sort.");
                new MergeSort().sort(sorted);
        }
        printArray(sorted);
    }

    private static void runGreedyAndDPDemo() {
        System.out.println("\n>>> GREEDY ALGORITHMS & DYNAMIC PROGRAMMING <<<");

        // Activity Selection
        System.out.println("\n[Activity Selection: Optimal Trading Windows Schedule]");
        int[] start = {9, 10, 11, 12, 13, 14};
        int[] finish = {11, 12, 13, 14, 15, 16};
        new ActivitySelection().selectActivities(start, finish);

        // Knapsack 0/1
        System.out.println("\n[0/1 Knapsack: Optimal Portfolio allocation (Integer)]");
        int[] costs = {100, 200, 300, 400};
        int[] profits = {50, 100, 150, 250};
        int budget = 500;
        int maxProfit01 = new Knapsack01().solve(costs, profits, budget);
        System.out.println("0/1 Knapsack Max Profit: ₹" + maxProfit01 + " for Budget ₹" + budget);

        // Fractional Knapsack
        System.out.println("\n[Fractional Knapsack: Optimal Portfolio allocation (Fractional)]");
        FractionalKnapsack.StockItem[] items = {
                new FractionalKnapsack.StockItem("TCS", 100, 50),
                new FractionalKnapsack.StockItem("Infosys", 200, 100),
                new FractionalKnapsack.StockItem("Reliance", 300, 150),
                new FractionalKnapsack.StockItem("HDFC", 400, 250)
        };
        new FractionalKnapsack().getMaxValue(items, budget);

        // LIS
        System.out.println("\n[LIS: Longest Increasing Sequence of Stock Trend Prices]");
        int[] priceTrend = {100, 110, 95, 105, 120, 115, 130};
        System.out.print("Price Trend Sequence: ");
        printArray(priceTrend);
        int lisLength = new LIS().findLIS(priceTrend);
        System.out.println("Longest Growing Trend Sequence Length: " + lisLength);
    }

    private static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
