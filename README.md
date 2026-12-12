# Knapsack Problem: Greedy vs. Dynamic Programming

Comparative theoretical and experimental study of the **0/1 Knapsack Problem** comparing a **Greedy** approach (value-to-weight ratio) against **Dynamic Programming** (`2D` table and space-optimized `1D` array) in **Java**, developed for the **Design and Analysis of Algorithms** course at **Shaqra University** (College of Computing & Information Technology).

## Repository Contents
- **`src/GreedyKnapsack.java`:** Implements `solve(w, v, W)` by sorting item indices in descending order of `value / weight` ratio and greedily selecting items that fit within capacity $W$ ($O(n \log n)$ time, $O(n)$ extra space).
- **`src/DPKnapsack.java`:** Implements `solve2D(w, v, W)` using a full `(n + 1) x (W + 1)` table ($O(nW)$ time and space) and `solve1D(w, v, W)` using a single `W + 1` array ($O(nW)$ time, $O(W)$ space).
- **`src/DataGenerator.java`:** Implements `generate(n, maxW, maxV, seed)` to produce reproducible random item weights and values using `java.util.Random`.
- **`src/Main.java`:** Runs correctness checks (a Greedy counterexample where Greedy returns `160` vs. optimal `220`, plus `100` seeded random test cases), JIT warm-up, Experiment 1 (varying $n$ with $W = 5n$), and Experiment 2 (fixed $n = 1000$, varying $W$).

## Project Structure
```text
knapsack-greedy-vs-dp/
├── README.md
└── src/
    ├── GreedyKnapsack.java
    ├── DPKnapsack.java
    ├── DataGenerator.java
    └── Main.java
