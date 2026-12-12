/** Dynamic Programming approach for 0/1 Knapsack (optimal solution). */
public class DPKnapsack {

    // Full table version. Time: O(n*W) | Space: O(n*W)
    public static int solve2D(int[] w, int[] v, int W) {
        int n = w.length;
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            for (int c = 0; c <= W; c++) {
                dp[i][c] = dp[i - 1][c];                       // skip item i
                if (w[i - 1] <= c) {                           // take item i
                    dp[i][c] = Math.max(dp[i][c],
                            dp[i - 1][c - w[i - 1]] + v[i - 1]);
                }
            }
        }
        return dp[n][W];
    }

    // Space-optimized version. Time: O(n*W) | Space: O(W)
    public static int solve1D(int[] w, int[] v, int W) {
        int[] dp = new int[W + 1];
        for (int i = 0; i < w.length; i++) {
            for (int c = W; c >= w[i]; c--) {
                dp[c] = Math.max(dp[c], dp[c - w[i]] + v[i]);
            }
        }
        return dp[W];
    }
}
