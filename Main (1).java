public class Main {

    static final int RUNS = 5;
    static final int MAX_W = 50, MAX_V = 100, SEED = 42;

    public static void main(String[] args) {
        correctnessTest();
        warmUp();
        experimentVaryN();
        experimentVaryCapacity();
    }

    // ---------- 1) Correctness + example where Greedy fails ----------
    static void correctnessTest() {
        System.out.println("=== Test 1: Greedy failure example ===");
        int[] w = {10, 20, 30};
        int[] v = {60, 100, 120};
        int W = 50;
        System.out.println("Capacity = " + W + ", items (w,v): (10,60) (20,100) (30,120)");
        System.out.println("Greedy       = " + GreedyKnapsack.solve(w, v, W) + "  (expected 160)");
        System.out.println("DP (2D)      = " + DPKnapsack.solve2D(w, v, W) + "  (expected 220)");
        System.out.println("DP (1D)      = " + DPKnapsack.solve1D(w, v, W) + "  (expected 220)");

        System.out.println("\n=== Test 2: DP 2D vs 1D on random data ===");
        boolean ok = true;
        for (int t = 0; t < 100; t++) {
            int[][] d = DataGenerator.generate(30, MAX_W, MAX_V, t);
            int cap = 200;
            int a = DPKnapsack.solve2D(d[0], d[1], cap);
            int b = DPKnapsack.solve1D(d[0], d[1], cap);
            int g = GreedyKnapsack.solve(d[0], d[1], cap);
            if (a != b || g > a) { ok = false; System.out.println("Mismatch at seed " + t); }
        }
        System.out.println(ok ? "All 100 random tests passed (DP2D == DP1D, Greedy <= DP)."
                              : "Some tests FAILED.");
        System.out.println();
    }

    // ---------- JIT warm-up ----------
    static void warmUp() {
        int[][] d = DataGenerator.generate(500, MAX_W, MAX_V, SEED);
        for (int i = 0; i < 20; i++) {
            GreedyKnapsack.solve(d[0], d[1], 2500);
            DPKnapsack.solve1D(d[0], d[1], 2500);
        }
    }

    // ---------- 2) Fixed ratio W = 5n, vary n ----------
    static void experimentVaryN() {
        System.out.println("=== Experiment 1: vary n (W = 5n) ===");
        System.out.printf("%-7s %-8s %-12s %-12s %-12s %-10s %-10s %-8s%n",
                "n", "W", "Greedy(ms)", "DP1D(ms)", "DP2D(ms)", "GreedyVal", "DPVal", "Gap%");

        int[] sizes = {100, 500, 1000, 2000, 5000, 10000};
        for (int n : sizes) {
            int W = 5 * n;
            int[][] d = DataGenerator.generate(n, MAX_W, MAX_V, SEED);
            int[] w = d[0], v = d[1];

            double gT = 0, d1T = 0, d2T = 0;
            int gV = 0, dV = 0;
            boolean run2D = n <= 2000;   // 2D table too large for bigger inputs

            for (int r = 0; r < RUNS; r++) {
                long s = System.nanoTime();
                gV = GreedyKnapsack.solve(w, v, W);
                gT += (System.nanoTime() - s) / 1e6;

                s = System.nanoTime();
                dV = DPKnapsack.solve1D(w, v, W);
                d1T += (System.nanoTime() - s) / 1e6;

                if (run2D) {
                    s = System.nanoTime();
                    DPKnapsack.solve2D(w, v, W);
                    d2T += (System.nanoTime() - s) / 1e6;
                }
            }
            double gap = 100.0 * (dV - gV) / dV;
            System.out.printf("%-7d %-8d %-12.3f %-12.3f %-12s %-10d %-10d %-8.3f%n",
                    n, W, gT / RUNS, d1T / RUNS,
                    run2D ? String.format("%.3f", d2T / RUNS) : "skipped",
                    gV, dV, gap);
        }
        System.out.println();
    }

    // ---------- 3) Fixed n, vary capacity W ----------
    static void experimentVaryCapacity() {
        System.out.println("=== Experiment 2: fixed n = 1000, vary W ===");
        System.out.printf("%-8s %-12s %-12s %-10s %-10s %-8s%n",
                "W", "Greedy(ms)", "DP1D(ms)", "GreedyVal", "DPVal", "Gap%");

        int n = 1000;
        int[][] d = DataGenerator.generate(n, MAX_W, MAX_V, SEED);
        int[] w = d[0], v = d[1];

        int[] caps = {500, 1000, 5000, 10000, 20000, 50000};
        for (int W : caps) {
            double gT = 0, dT = 0;
            int gV = 0, dV = 0;
            for (int r = 0; r < RUNS; r++) {
                long s = System.nanoTime();
                gV = GreedyKnapsack.solve(w, v, W);
                gT += (System.nanoTime() - s) / 1e6;

                s = System.nanoTime();
                dV = DPKnapsack.solve1D(w, v, W);
                dT += (System.nanoTime() - s) / 1e6;
            }
            double gap = 100.0 * (dV - gV) / dV;
            System.out.printf("%-8d %-12.3f %-12.3f %-10d %-10d %-8.3f%n",
                    W, gT / RUNS, dT / RUNS, gV, dV, gap);
        }
    }
}
