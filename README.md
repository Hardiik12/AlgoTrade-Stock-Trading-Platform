# AlgoTrade - Stock Trading & Algorithm Simulation Platform

![Live Demo](https://img.shields.io/badge/Live%20Demo-GitHub%20Pages-brightgreen?style=for-the-badge&logo=github)
![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Supported-blue?style=for-the-badge)

🌐 **Live Web Application:** [https://hardiik12.github.io/AlgoTrade-Stock-Trading-Platform/](https://hardiik12.github.io/AlgoTrade-Stock-Trading-Platform/)

**AlgoTrade** is a high-performance Stock Market Simulation, Algorithmic Trading Recommendation Engine, Dynamic Programming Portfolio Optimizer, and Data Structures & Algorithms (DSA) Sandbox. It is available both as an interactive **Web Application on GitHub Pages** and a **Java CLI Engine** with dual storage backends (PostgreSQL & CSV).

---

## 🌟 Key Features

### 🌐 Interactive Web Dashboard (GitHub Pages)
* **Real-time Stock Market Simulation:** Live price fluctuations, dynamic line charts, market ticker, and stock search.
* **AI Signal & Recommendations:** Evaluates technical metrics (P/E ratio, volatility, price momentum) to output `STRONG BUY`, `BUY`, `HOLD`, or `SELL` recommendations.
* **Knapsack Portfolio Optimizer:** Interactive budget optimizer using Dynamic Programming logic to maximize return within a set investment budget.
* **Order Placement & Trader Terminal:** Execute instant `BUY` and `SELL` orders, track live cash balances, and monitor stock holdings.
* **Interactive DSA Sandbox:** Visualizers for Binary Search Trees (BST), AVL Trees, Dijkstra Graph Pathfinding, Sorting Algorithms (QuickSort/MergeSort), and Range Queries.
* **Analytics Report Generator:** Export formatted text reports covering portfolio valuations, profit/loss tracking, and full transaction history.

### 💻 Java CLI Platform & Dual Storage Engine
* **PostgreSQL & CSV Storage:** Auto-detects PostgreSQL database connection at launch; falls back to CSV persistence if offline.
* **Live Storage Toggling:** Switch runtime storage backends between PostgreSQL and local CSV files on the fly.

---

## 📁 Directory Structure

```
AlgoTrade/
├── index.html                  # Web Dashboard HTML5 layout (GitHub Pages)
├── styles.css                  # Dark-theme Glassmorphism CSS design system
├── app.js                      # Web application engine & DSA visualizer logic
├── data/                       # CSV data files
│   ├── stocks.csv
│   ├── traders.csv
│   └── transactions.csv
├── lib/                        # Third-party dependencies
│   └── postgresql-42.7.3.jar   # PostgreSQL JDBC Driver
├── database.properties.example # Database configuration template
├── src/                        # Java CLI source code
│   ├── main/Main.java          # Java CLI application entry point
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

## 🌐 Deploying & Hosting on GitHub Pages

1. Push the repository changes to the `main` branch on GitHub:
   ```bash
   git add .
   git commit -m "feat: add interactive web app dashboard for GitHub Pages"
   git push origin main
   ```
2. Enable GitHub Pages in repository settings:
   - Navigate to **Settings** -> **Pages** (under Code and automation).
   - Under **Build and deployment**, set **Source** to `Deploy from a branch`.
   - Set **Branch** to `main` and **Folder** to `/ (root)`.
   - Click **Save**.
3. Your live web app will be available at:  
   👉 **[https://hardiik12.github.io/AlgoTrade-Stock-Trading-Platform/](https://hardiik12.github.io/AlgoTrade-Stock-Trading-Platform/)**

---

## 🛠️ Java CLI Application Setup & Execution

### Prerequisites
* **Java Development Kit (JDK):** Version 17 or higher.
* **PostgreSQL (Optional):** Required for Database Storage Mode.

### Compilation & Running
1. **Compile the Java Code:**
   ```bash
   javac -cp "lib/postgresql-42.7.3.jar" -d out $(find src -name "*.java")
   ```

2. **Run the CLI Application:**
   ```bash
   java -cp "out:lib/postgresql-42.7.3.jar" main.Main
   ```

---

## 🔒 Security & Privacy

- `.gitignore` excludes local environment configurations (`database.properties`), system metadata (`.DS_Store`), and IDE configuration files (`.idea/`, `*.iml`).
- Safe configuration templates (`database.properties.example`) are provided for open-source setup.

---

## 📜 License

Distributed under the MIT License. See `LICENSE` for more information.
