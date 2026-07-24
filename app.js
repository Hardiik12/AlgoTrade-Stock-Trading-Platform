// AlgoTrade Engine & Interactive UI Manager

// State Data
let stocks = [
  { id: 101, symbol: "RELIANCE", name: "Reliance Industries", sector: "Energy", price: 2850.50, pe: 24.5, history: [2800, 2810, 2830, 2825, 2840, 2850.50] },
  { id: 102, symbol: "TCS", name: "Tata Consultancy Services", sector: "Technology", price: 3920.00, pe: 31.2, history: [3850, 3875, 3890, 3910, 3900, 3920.00] },
  { id: 103, symbol: "INFY", name: "Infosys Ltd", sector: "Technology", price: 1680.75, pe: 26.8, history: [1650, 1660, 1655, 1670, 1675, 1680.75] },
  { id: 104, symbol: "HDFCBANK", name: "HDFC Bank Ltd", sector: "Banking", price: 1540.20, pe: 18.4, history: [1560, 1550, 1545, 1538, 1542, 1540.20] },
  { id: 105, symbol: "ICICIBANK", name: "ICICI Bank Ltd", sector: "Banking", price: 1120.00, pe: 17.1, history: [1090, 1100, 1105, 1112, 1118, 1120.00] },
  { id: 106, symbol: "TATAMOTORS", name: "Tata Motors Ltd", sector: "Automotive", price: 980.40, pe: 14.8, history: [940, 955, 960, 972, 975, 980.40] }
];

let trader = {
  id: 501,
  name: "Alice Smith",
  balance: 50000.00,
  holdings: {
    "RELIANCE": { qty: 5, avgPrice: 2820.00 },
    "TCS": { qty: 3, avgPrice: 3880.00 }
  }
};

let transactions = [
  { id: 1001, symbol: "RELIANCE", type: "BUY", qty: 5, price: 2820.00, time: "2026-07-24 10:15" },
  { id: 1002, symbol: "TCS", type: "BUY", qty: 3, price: 3880.00, time: "2026-07-24 11:30" }
];

let selectedStockSymbol = "RELIANCE";

// Initialization
document.addEventListener("DOMContentLoaded", () => {
  renderTicker();
  renderStockTable();
  renderSelectedChart();
  renderHoldingsTable();
  populateStockSelect();
  renderAnalytics();
  renderReportText();
  initDsaVisualizer();
});

// Navigation Tab Switcher
function switchTab(tabId) {
  document.querySelectorAll(".nav-btn").forEach(btn => btn.classList.remove("active"));
  document.querySelectorAll(".tab-content").forEach(tab => tab.classList.remove("active"));

  event.target.classList.add("active");
  const targetTab = document.getElementById(tabId);
  if (targetTab) {
    targetTab.classList.add("active");
  }

  if (tabId === "analytics") {
    renderAnalytics();
  } else if (tabId === "report") {
    renderReportText();
  }
}

// Render Ticker Bar
function renderTicker() {
  const track = document.getElementById("tickerTrack");
  if (!track) return;

  const content = stocks.map(s => {
    const prev = s.history[s.history.length - 2] || s.price;
    const diff = s.price - prev;
    const pct = ((diff / prev) * 100).toFixed(2);
    const colorClass = diff >= 0 ? "badge-bullish" : "badge-bearish";
    const sign = diff >= 0 ? "+" : "";
    return `
      <div class="ticker-item">
        <strong>${s.symbol}</strong>
        <span>₹${s.price.toFixed(2)}</span>
        <span class="metric-badge ${colorClass}">${sign}${pct}%</span>
      </div>
    `;
  }).join("");

  track.innerHTML = content + content; // Duplicate for smooth seamless loop
}

// Render Dashboard Stock Table
function renderStockTable() {
  const tbody = document.getElementById("stockTableBody");
  if (!tbody) return;

  tbody.innerHTML = stocks.map(s => {
    const prev = s.history[s.history.length - 2] || s.price;
    const diff = s.price - prev;
    const pct = ((diff / prev) * 100).toFixed(2);
    const color = diff >= 0 ? "var(--bullish)" : "var(--bearish)";
    const sign = diff >= 0 ? "+" : "";
    
    // AI Signal
    let signal = "HOLD";
    let signalBadge = "badge-neutral";
    if (pct > 0.8 && s.pe < 25) { signal = "STRONG BUY"; signalBadge = "badge-bullish"; }
    else if (pct > 0) { signal = "BUY"; signalBadge = "badge-bullish"; }
    else if (pct < -1.2) { signal = "SELL"; signalBadge = "badge-bearish"; }

    return `
      <tr onclick="selectStock('${s.symbol}')" style="cursor:pointer;">
        <td><strong>${s.symbol}</strong><br><span style="font-size:0.75rem; color:var(--text-muted);">${s.name}</span></td>
        <td>${s.sector}</td>
        <td style="font-family:var(--font-mono);">₹${s.price.toFixed(2)}</td>
        <td style="color:${color}; font-family:var(--font-mono);">${sign}${pct}%</td>
        <td>${s.pe}</td>
        <td><span class="metric-badge ${signalBadge}">${signal}</span></td>
        <td>
          <button class="btn" style="padding:0.3rem 0.6rem; font-size:0.75rem;" onclick="quickTrade('${s.symbol}')">Trade</button>
        </td>
      </tr>
    `;
  }).join("");

  updateMetrics();
}

function updateMetrics() {
  document.getElementById("metricStockCount").innerText = stocks.length;
  
  // Calculate total trader net worth
  let stockValue = 0;
  for (let sym in trader.holdings) {
    const stk = stocks.find(s => s.symbol === sym);
    if (stk) {
      stockValue += trader.holdings[sym].qty * stk.price;
    }
  }
  const totalNet = trader.balance + stockValue;
  document.getElementById("metricNetWorth").innerText = `₹${totalNet.toLocaleString('en-IN', {minimumFractionDigits:2})}`;
}

// Search Filter
function filterStockTable() {
  const q = document.getElementById("stockSearchInput").value.toLowerCase();
  const rows = document.querySelectorAll("#stockTableBody tr");
  rows.forEach((row, i) => {
    const text = stocks[i].symbol.toLowerCase() + " " + stocks[i].name.toLowerCase() + " " + stocks[i].sector.toLowerCase();
    row.style.display = text.includes(q) ? "" : "none";
  });
}

// Select Stock for Charting
function selectStock(symbol) {
  selectedStockSymbol = symbol;
  document.getElementById("chartStockTitle").innerText = `${symbol} Real-time Trend`;
  renderSelectedChart();
}

// Refresh Market Prices Simulation
function refreshMarketSim() {
  stocks.forEach(s => {
    const changePct = (Math.random() * 4.0 - 1.9) / 100;
    const newPrice = Math.max(10, s.price * (1 + changePct));
    s.price = parseFloat(newPrice.toFixed(2));
    s.history.push(s.price);
    if (s.history.length > 20) s.history.shift();
  });

  renderTicker();
  renderStockTable();
  renderSelectedChart();
  renderHoldingsTable();
  renderReportText();
}

// Canvas Stock Chart Renderer
function renderSelectedChart() {
  const canvas = document.getElementById("stockChartCanvas");
  if (!canvas) return;
  const ctx = canvas.getContext("2d");

  // Resize canvas to parent width
  canvas.width = canvas.parentElement.clientWidth;
  canvas.height = canvas.parentElement.clientHeight;

  const stk = stocks.find(s => s.symbol === selectedStockSymbol) || stocks[0];
  const data = stk.history;

  ctx.clearRect(0, 0, canvas.width, canvas.height);

  if (data.length < 2) return;

  const min = Math.min(...data) * 0.98;
  const max = Math.max(...data) * 1.02;
  const padding = 30;
  const graphWidth = canvas.width - padding * 2;
  const graphHeight = canvas.height - padding * 2;

  // Grid Lines
  ctx.strokeStyle = "rgba(255, 255, 255, 0.05)";
  ctx.lineWidth = 1;
  for (let i = 0; i <= 4; i++) {
    const y = padding + (graphHeight / 4) * i;
    ctx.beginPath();
    ctx.moveTo(padding, y);
    ctx.lineTo(canvas.width - padding, y);
    ctx.stroke();
  }

  // Draw Gradient Line
  ctx.beginPath();
  data.forEach((val, i) => {
    const x = padding + (graphWidth / (data.length - 1)) * i;
    const y = canvas.height - padding - ((val - min) / (max - min)) * graphHeight;
    if (i === 0) ctx.moveTo(x, y);
    else ctx.lineTo(x, y);
  });

  const isUp = data[data.length - 1] >= data[0];
  const strokeColor = isUp ? "#10b981" : "#ef4444";

  ctx.strokeStyle = strokeColor;
  ctx.lineWidth = 3;
  ctx.stroke();

  // Fill gradient below line
  ctx.lineTo(padding + graphWidth, canvas.height - padding);
  ctx.lineTo(padding, canvas.height - padding);
  ctx.closePath();

  const fillGrad = ctx.createLinearGradient(0, padding, 0, canvas.height - padding);
  fillGrad.addColorStop(0, isUp ? "rgba(16, 185, 129, 0.25)" : "rgba(239, 68, 68, 0.25)");
  fillGrad.addColorStop(1, "transparent");
  ctx.fillStyle = fillGrad;
  ctx.fill();
}

// Trade Terminal Execution
function populateStockSelect() {
  const sel = document.getElementById("tradeStockSelect");
  if (!sel) return;
  sel.innerHTML = stocks.map(s => `<option value="${s.symbol}">${s.symbol} - ₹${s.price}</option>`).join("");
}

function quickTrade(symbol) {
  switchTab('terminal');
  const sel = document.getElementById("tradeStockSelect");
  if (sel) sel.value = symbol;
}

function executeTradeOrder() {
  const symbol = document.getElementById("tradeStockSelect").value;
  const type = document.getElementById("tradeTypeSelect").value;
  const qty = parseInt(document.getElementById("tradeQuantity").value);
  const msgEl = document.getElementById("tradeMessage");

  const stk = stocks.find(s => s.symbol === symbol);
  if (!stk || isNaN(qty) || qty <= 0) {
    msgEl.innerHTML = `<span style="color:var(--bearish)">Invalid Order details.</span>`;
    return;
  }

  const totalCost = qty * stk.price;

  if (type === "BUY") {
    if (trader.balance < totalCost) {
      msgEl.innerHTML = `<span style="color:var(--bearish)">Insufficient Funds! Need ₹${totalCost.toFixed(2)}</span>`;
      return;
    }
    trader.balance -= totalCost;
    if (!trader.holdings[symbol]) {
      trader.holdings[symbol] = { qty: 0, avgPrice: 0 };
    }
    const current = trader.holdings[symbol];
    current.avgPrice = ((current.qty * current.avgPrice) + totalCost) / (current.qty + qty);
    current.qty += qty;
    msgEl.innerHTML = `<span style="color:var(--bullish)">BUY Order Executed: ${qty} shares of ${symbol}</span>`;
  } else {
    // SELL
    if (!trader.holdings[symbol] || trader.holdings[symbol].qty < qty) {
      msgEl.innerHTML = `<span style="color:var(--bearish)">Insufficient Shares to Sell!</span>`;
      return;
    }
    trader.balance += totalCost;
    trader.holdings[symbol].qty -= qty;
    if (trader.holdings[symbol].qty === 0) delete trader.holdings[symbol];
    msgEl.innerHTML = `<span style="color:var(--bullish)">SELL Order Executed: ${qty} shares of ${symbol}</span>`;
  }

  transactions.unshift({
    id: 1000 + transactions.length + 1,
    symbol: symbol,
    type: type,
    qty: qty,
    price: stk.price,
    time: new Date().toLocaleTimeString()
  });

  renderHoldingsTable();
  updateMetrics();
  renderStockTable();
}

function renderHoldingsTable() {
  const tbody = document.getElementById("holdingsTableBody");
  if (!tbody) return;

  const rows = [];
  for (let sym in trader.holdings) {
    const h = trader.holdings[sym];
    const stk = stocks.find(s => s.symbol === sym);
    const currVal = h.qty * (stk ? stk.price : h.avgPrice);
    rows.push(`
      <tr>
        <td><strong>${sym}</strong></td>
        <td>${h.qty}</td>
        <td>₹${h.avgPrice.toFixed(2)}</td>
        <td>₹${currVal.toFixed(2)}</td>
      </tr>
    `);
  }

  tbody.innerHTML = rows.length ? rows.join("") : `<tr><td colspan="4" style="text-align:center; color:var(--text-muted);">No Active Holdings</td></tr>`;
}

// Knapsack Portfolio Optimizer Algorithm
function runKnapsackOptimization() {
  const budget = parseFloat(document.getElementById("knapsackBudget").value) || 25000;
  
  // Sort stocks by expected return ratio
  const items = stocks.map(s => ({
    symbol: s.symbol,
    price: s.price,
    gainRatio: Math.max(0.05, (35 - s.pe) / 100 + 0.08)
  })).sort((a, b) => b.gainRatio - a.gainRatio);

  let remBudget = budget;
  let totalSpent = 0;
  let totalGain = 0;
  let allocation = [];

  items.forEach(item => {
    if (remBudget >= item.price) {
      const qty = Math.floor(remBudget / item.price);
      const cost = qty * item.price;
      const gain = cost * item.gainRatio;

      remBudget -= cost;
      totalSpent += cost;
      totalGain += gain;

      allocation.push({
        symbol: item.symbol,
        qty: qty,
        unitCost: item.price,
        totalCost: cost,
        expectedGain: gain
      });
    }
  });

  document.getElementById("optTotalSpent").innerText = `₹${totalSpent.toLocaleString('en-IN', {minimumFractionDigits:2})}`;
  document.getElementById("optExpectedGain").innerText = `+₹${totalGain.toLocaleString('en-IN', {minimumFractionDigits:2})}`;
  document.getElementById("optRemainingBudget").innerText = `₹${remBudget.toLocaleString('en-IN', {minimumFractionDigits:2})}`;

  const tbody = document.getElementById("knapsackTableBody");
  tbody.innerHTML = allocation.map(a => `
    <tr>
      <td><strong>${a.symbol}</strong></td>
      <td>${a.qty}</td>
      <td>₹${a.unitCost.toFixed(2)}</td>
      <td>₹${a.totalCost.toFixed(2)}</td>
      <td style="color:var(--bullish);">+₹${a.expectedGain.toFixed(2)}</td>
    </tr>
  `).join("");
}

// Market Analytics Chart & Summary
function renderAnalytics() {
  const canvas = document.getElementById("sectorChartCanvas");
  if (!canvas) return;
  const ctx = canvas.getContext("2d");

  canvas.width = canvas.parentElement.clientWidth;
  canvas.height = canvas.parentElement.clientHeight;

  ctx.clearRect(0, 0, canvas.width, canvas.height);

  // Group by sector
  const sectors = {};
  stocks.forEach(s => {
    sectors[s.sector] = (sectors[s.sector] || 0) + s.price;
  });

  const keys = Object.keys(sectors);
  const total = Object.values(sectors).reduce((a, b) => a + b, 0);

  const colors = ["#6366f1", "#8b5cf6", "#10b981", "#f59e0b", "#ec4899"];

  const barWidth = 40;
  const gap = 30;
  const startX = 50;

  keys.forEach((key, i) => {
    const val = sectors[key];
    const barHeight = (val / total) * (canvas.height - 80);
    const x = startX + i * (barWidth + gap);
    const y = canvas.height - 40 - barHeight;

    ctx.fillStyle = colors[i % colors.length];
    ctx.fillRect(x, y, barWidth, barHeight);

    ctx.fillStyle = "#9ca3af";
    ctx.font = "12px Inter";
    ctx.fillText(key, x - 5, canvas.height - 15);
  });

  // Render AI Summary Cards
  const summaryEl = document.getElementById("aiSummaryList");
  summaryEl.innerHTML = stocks.slice(0, 4).map(s => `
    <div style="background:var(--bg-secondary); padding:0.85rem; border-radius:var(--radius-md); border:1px solid var(--border-color);">
      <div style="display:flex; justify-content:space-between; align-items:center;">
        <strong>${s.symbol} (${s.sector})</strong>
        <span class="metric-badge badge-bullish">Bullish Momentum</span>
      </div>
      <p style="font-size:0.8rem; color:var(--text-secondary); margin-top:0.4rem;">
        P/E ratio of ${s.pe} indicates attractive valuation compared to sector average.
      </p>
    </div>
  `).join("");
}

// DSA Sandbox Visualizer Engine
let dsaTreeData = [45, 20, 60, 10, 30, 50, 75];

function initDsaVisualizer() {
  renderDsaCanvas();
}

function changeDsaModule() {
  const mod = document.getElementById("dsaSelect").value;
  document.getElementById("dsaCanvasTitle").innerText = `${mod.toUpperCase()} Interactive Visualizer`;
  renderDsaCanvas();
}

function executeDsaAction(type) {
  const val = parseInt(document.getElementById("dsaInputVal").value);
  const log = document.getElementById("dsaLogOutput");

  if (type === "reset") {
    dsaTreeData = [45, 20, 60, 10, 30, 50, 75];
    log.innerHTML = "Tree reset to default state.";
  } else if (!isNaN(val)) {
    dsaTreeData.push(val);
    log.innerHTML = `Inserted value [${val}] into algorithm structure.\nUpdated Tree Array: [${dsaTreeData.join(", ")}]`;
  }
  renderDsaCanvas();
}

function renderDsaCanvas() {
  const canvas = document.getElementById("dsaCanvas");
  if (!canvas) return;
  const ctx = canvas.getContext("2d");

  canvas.width = canvas.parentElement.clientWidth;
  canvas.height = canvas.parentElement.clientHeight;

  ctx.clearRect(0, 0, canvas.width, canvas.height);

  const mod = document.getElementById("dsaSelect").value;

  if (mod === "bst" || mod === "avl") {
    // Render Tree Nodes
    const startX = canvas.width / 2;
    const startY = 50;

    dsaTreeData.forEach((val, i) => {
      const row = Math.floor(Math.log2(i + 1));
      const col = i - (Math.pow(2, row) - 1);
      const levelNodes = Math.pow(2, row);
      const step = canvas.width / (levelNodes + 1);

      const x = step * (col + 1);
      const y = startY + row * 60;

      // Node circle
      ctx.beginPath();
      ctx.arc(x, y, 18, 0, Math.PI * 2);
      ctx.fillStyle = "#6366f1";
      ctx.fill();
      ctx.strokeStyle = "#818cf8";
      ctx.lineWidth = 2;
      ctx.stroke();

      // Node Text
      ctx.fillStyle = "#ffffff";
      ctx.font = "bold 12px Inter";
      ctx.textAlign = "center";
      ctx.textBaseline = "middle";
      ctx.fillText(val, x, y);
    });
  } else {
    // Render Bar Chart for Sorting / Fenwick
    const barWidth = 30;
    const gap = 15;
    const startX = (canvas.width - (dsaTreeData.length * (barWidth + gap))) / 2;

    dsaTreeData.forEach((val, i) => {
      const h = val * 3;
      const x = startX + i * (barWidth + gap);
      const y = canvas.height - 40 - h;

      ctx.fillStyle = "#8b5cf6";
      ctx.fillRect(x, y, barWidth, h);

      ctx.fillStyle = "#f9fafb";
      ctx.font = "12px Inter";
      ctx.textAlign = "center";
      ctx.fillText(val, x + barWidth / 2, y - 8);
    });
  }
}

// Generate Analytics Report Text
function renderReportText() {
  const block = document.getElementById("reportPreBlock");
  if (!block) return;

  const now = new Date().toLocaleString();
  let text = `=====================================================\n`;
  text += `              ALGOTRADE ANALYTICS REPORT              \n`;
  text += `=====================================================\n`;
  text += `Generated At : ${now}\n`;
  text += `Storage Mode : GitHub Pages Web Engine\n\n`;

  text += `----------------- STOCK INVENTORY -------------------\n`;
  stocks.forEach(s => {
    text += `[${s.symbol}] ${s.name.padEnd(28)} | ₹${s.price.toFixed(2).padStart(8)} | P/E: ${s.pe}\n`;
  });

  text += `\n---------------- TRADER PORTFOLIO -------------------\n`;
  text += `Trader Name : ${trader.name}\n`;
  text += `Cash Balance: ₹${trader.balance.toFixed(2)}\n\n`;
  text += `Holdings:\n`;
  for (let sym in trader.holdings) {
    const h = trader.holdings[sym];
    text += `  - ${sym.padEnd(10)}: Qty ${h.qty.toString().padStart(3)} @ Avg Price ₹${h.avgPrice.toFixed(2)}\n`;
  }

  text += `\n---------------- TRANSACTION LOG --------------------\n`;
  transactions.forEach(t => {
    text += `[${t.time}] ${t.type} ${t.qty} shares of ${t.symbol} @ ₹${t.price.toFixed(2)}\n`;
  });

  text += `=====================================================\n`;

  block.innerText = text;
}

function downloadReportTxt() {
  const text = document.getElementById("reportPreBlock").innerText;
  const blob = new Blob([text], { type: "text/plain" });
  const a = document.createElement("a");
  a.href = URL.createObjectURL(blob);
  a.download = "AlgoTrade_Analytics_Report.txt";
  a.click();
}
