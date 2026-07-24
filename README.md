# AlgoTrade - Stock Trading & Algorithm Simulation Platform

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Supported-blue)
![Architecture](https://img.shields.io/badge/Architecture-CLI%20%7C%20Dual%20Storage-green)

**AlgoTrade** is a high-performance Java CLI platform designed for stock market simulation, portfolio management, algorithmic recommendation, and Data Structures & Algorithms (DSA) experimentation. It features a dual-mode storage engine (PostgreSQL Database & CSV persistence), an AI recommendation engine, dynamic portfolio optimization, formatted reporting, and an interactive algorithm sandbox.

---

## 🌟 Key Features

### 📊 Stock Market & AI Recommendation Engine
* **Real-time Price Simulation:** Simulates dynamic market fluctuation and volatility across tracked stocks.
* **AI Recommendations:** Analyzes market trends and price indicators to generate `BUY`, `HOLD`, or `SELL` recommendations.
* **Sector & Market Analytics:** Provides stock distribution, top movers, market caps, and sector-wise breakdown.

### 💼 Portfolio Management & Optimization
* **Trader Account System:** Tracks trader balances, stock holdings, total portfolio valuation, and transaction histories.
* **Knapsack Portfolio Optimizer:** Uses Dynamic Programming (Fractional & 0/1 Knapsack) to recommend optimal stock allocations given an investment budget.
* **Transaction Logging:** Supports real-time execution of `BUY` and `SELL` orders with transactional consistency across storage modes.

### 💾 Dual Storage Architecture (PostgreSQL & CSV)
* **Auto-Detection:** Automatically tests connection to PostgreSQL upon startup. If reachable, it initializes database mode; otherwise, it seamlessly defaults to CSV file mode.
* **Live Storage Toggling:** Switch runtime storage backends between PostgreSQL and local CSV files on the fly.

### 🧪 Data Structures & Algorithms Sandbox
An interactive suite allowing developers to execute, visualize, and test algorithm performance:
* **Trees:** Binary Search Tree (BST), AVL Tree (Self-Balancing), B-Tree, B+ Tree.
* **Graphs:** Dijkstra's Algorithm, Bellman-Ford, Floyd-Warshall, Breadth-First Search (BFS), Depth-First Search (DFS), Prim's MST, Kruskal's MST, Topological Sort.
* **Sorting Algorithms:** QuickSort, MergeSort, HeapSort, CountingSort, RadixSort.
* **Dynamic Programming (DP):** 0/1 Knapsack, Fractional Knapsack, Longest Increasing Subsequence (LIS), Activity Selection.
* **Range Queries:** Segment Tree, Fenwick Tree (Binary Indexed Tree).

### 📄 Report Generator
* Formats comprehensive analytical reports covering stock inventories, trader portfolio valuations, profit/loss tracking, and full transaction history logs.

---

## 📁 Directory Structure

```
AlgoTrade/
├── data/                       # CSV data files
│   ├── stocks.csv
│   ├── traders.csv
│   └── transactions.csv
├── lib/                        # Third-party dependencies
│   └── postgresql-42.7.3.jar   # PostgreSQL JDBC Driver
├── database.properties.example # Database configuration template
├── src/                        # Application source code
│   ├── main/
│   │   └── Main.java           # Application entry point & main CLI loop
│   ├── engine/                 # Market engine, trend analyzer & portfolio optimizer
│   ├── service/                # CSV & Database management, stock/trader services
│   ├── model/                  # Data models (Stock, Trader, Portfolio, Transaction)
│   ├── menu/                   # Interactive CLI sub-menus & dashboard
│   ├── trees/                  # BST, AVL, B-Tree, B+ Tree implementations
│   ├── graphs/                 # Graph data structures & pathfinding/MST algorithms
│   ├── sorting/                # Custom sorting algorithm implementations
│   ├── dp/                     # Dynamic programming algorithm modules
│   ├── rangequeries/           # Segment tree & Fenwick tree modules
│   └── utils/                  # Console display formatting & report generators
└── README.md
```

---

## 🛠️ Getting Started

### Prerequisites
* **Java Development Kit (JDK):** Version 17 or higher.
* **PostgreSQL (Optional):** Required for Database Storage Mode.

---

## ⚙️ Configuration & Setup

1. **Clone the Repository:**
   ```bash
   git clone https://github.com/Hardiik12/AlgoTrade-Stock-Trading-Platform.git
   cd AlgoTrade-Stock-Trading-Platform
   ```

2. **Configure Database Connection (Optional):**
   Copy the example properties file and update your database credentials:
   ```bash
   cp database.properties.example database.properties
   ```
   Edit `database.properties`:
   ```properties
   db.url=jdbc:postgresql://localhost:5432/algotrade
   db.user=your_db_username
   db.password=your_db_password
   ```

   > 🔒 **Security Notice:** `database.properties` contains sensitive database credentials and is listed in `.gitignore`. **Never commit `database.properties` to version control.**

---

## 🚀 Building and Running

### Using Command Line (Terminal)

1. **Compile the Code:**
   ```bash
   javac -cp "lib/postgresql-42.7.3.jar" -d out $(find src -name "*.java")
   ```

2. **Run the Application:**
   ```bash
   java -cp "out:lib/postgresql-42.7.3.jar" main.Main
   ```

### Using an IDE (IntelliJ IDEA / Eclipse / VS Code)
1. Open the project folder in your IDE.
2. Add `lib/postgresql-42.7.3.jar` to the project classpath/libraries.
3. Run `src/main/Main.java`.

---

## 🔒 Security & Privacy

To prevent sensitive information exposure:
- `.gitignore` excludes local environment configurations (`database.properties`), system metadata (`.DS_Store`), and IDE configuration files (`.idea/`, `*.iml`).
- Clean repository structure ensured via tracked `.example` config files.

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check out the issues or submit a pull request.

---

## 📜 License

Distributed under the MIT License. See `LICENSE` for more information.
