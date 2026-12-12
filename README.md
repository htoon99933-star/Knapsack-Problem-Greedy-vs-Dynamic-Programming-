# 🎒✨ Knapsack Problem: Greedy vs. Dynamic Programming

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-f59e0b?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Algorithms-Greedy%20%26%20DP-8b5cf6?style=for-the-badge" alt="Algorithms">
  <img src="https://img.shields.io/badge/Course-Design%20%26%20Analysis%20of%20Algorithms-ec4899?style=for-the-badge" alt="Course">
  <img src="https://img.shields.io/badge/University-Shaqra%20Univ-0ea5e9?style=for-the-badge" alt="University">
</p>

> [!IMPORTANT]
> **🎒 Study Overview**
> Comparative theoretical and experimental study of the **0/1 Knapsack Problem** comparing a **Greedy** approach (value-to-weight ratio) against **Dynamic Programming** (`2D` table and space-optimized `1D` array) in **Java**, developed for the **Design and Analysis of Algorithms** course at **Shaqra University** (College of Computing & Information Technology).

---

## ✨ Overview & Key Highlights

> [!TIP]
> **⚡ Greedy Approach (`GreedyKnapsack.java`)**
> Ranks items in descending order by `value / weight` ratio and greedily adds items that fit within the remaining capacity. Runs in $O(n \log n)$ time with $O(n)$ extra space, offering fast execution and near-optimal results on tested random inputs without guaranteeing optimality.

> [!NOTE]
> **🧠 Dynamic Programming (`DPKnapsack.java`)**
> Computes optimal solutions in $O(nW)$ time with two variants:
> - **`solve2D`:** Full `(n + 1) x (W + 1)` DP table — Time $O(nW)$, Space $O(nW)$.
> - **`solve1D`:** Space-optimized single array of size `W + 1` — Time $O(nW)$, Space $O(W)$.

> [!WARNING]
> **🧪 Experimental Suite (`Main.java` & `DataGenerator.java`)**
> - **Test 1 (Greedy Failure Counterexample):** Capacity `W = 50` with items `(10, 60)`, `(20, 100)`, `(30, 120)` — Greedy yields `160` while DP reaches the optimal `220`.
> - **Test 2 (Random Correctness Check):** 100 seeded random test cases verifying `DP2D == DP1D` and `Greedy <= DP`.
> - **Experiment 1:** Varying item count $n$ (`100` to `10000`) with $W = 5n$ (skipping 2D for large $n \ge 5000$ due to memory size).
> - **Experiment 2:** Fixed $n = 1000$ while varying capacity $W$ (`500` to `50000`).

---

## 📊 Complexity Summary

| Approach / Variant | Time Complexity | Space Complexity | Optimality |
| :--- | :---: | :---: | :--- |
| **Greedy** (`solve`) | $O(n \log n)$ | $O(n)$ | 🌟 Near-optimal (not guaranteed) |
| **DP 2D** (`solve2D`) | $O(nW)$ | $O(nW)$ | ✅ Guaranteed optimal |
| **DP 1D** (`solve1D`) | $O(nW)$ | $O(W)$ | ✅ Guaranteed optimal |

---

## 📁 Project Structure

```text
Knapsack-Problem-Greedy-vs-Dynamic-Programming-/
├── 📄 README.md
├── 📂 docs/
│   └── 📑 Knapsack_Greedy_vs_DP_Report.pdf
└── 📂 src/
    ├── ☕ GreedyKnapsack.java
    ├── ☕ DPKnapsack.java
    ├── ☕ DataGenerator.java
    └── ☕ Main.java
