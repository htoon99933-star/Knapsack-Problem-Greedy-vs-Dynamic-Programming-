# Knapsack Problem: Greedy vs. Dynamic Programming

Comparative theoretical and experimental study of the **0/1 Knapsack Problem** comparing a **Greedy** approach (value-to-weight ratio) against **Dynamic Programming** (`2D` table and space-optimized `1D` array) in **Java**, developed for the **Design and Analysis of Algorithms** course at **Shaqra University** (College of Computing & Information Technology)[cite: 11, 12, 13, 17].

## Overview
- **Greedy Approach:** Ranks items in descending order by `value / weight` ratio and adds items that fit within the remaining capacity[cite: 12]. Runs in $O(n \log n)$ time with $O(n)$ extra space[cite: 18], and provides fast near-optimal solutions on random inputs while not always guaranteeing optimality[cite: 11, 12, 28].
- **Dynamic Programming (2D & 1D):** Solves subproblems systematically to guarantee the optimal value in $O(nW)$ time, using $O(nW)$ space for the full 2D table and $O(W)$ space for the space-optimized 1D array[cite: 11, 13, 18].
- **Experimental Evaluation:** Includes a Greedy counterexample (`Test 1`), 100 seeded random correctness tests (`Test 2`), Experiment 1 (varying $n$ with $W = 5n$), and Experiment 2 (fixed $n = 1000$, varying $W$)[cite: 20, 21, 22, 23, 24].

## Project Structure
```text
knapsack-greedy-vs-dp/
├── README.md
├── docs/
│   └── Knapsack_Greedy_vs_DP_Report.pdf
└── src/
    ├── GreedyKnapsack.java
    ├── DPKnapsack.java
    ├── DataGenerator.java
    └── Main.java
