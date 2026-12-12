import java.util.Arrays;

/** Greedy approach for 0/1 Knapsack: pick items by highest value/weight ratio. */
public class GreedyKnapsack {

    // Time: O(n log n) (sorting) | Space: O(n) (index array)
    public static int solve(int[] w, int[] v, int W) {
        int n = w.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;

        // Sort by value/weight ratio, descending
        Arrays.sort(idx, (a, b) ->
                Double.compare((double) v[b] / w[b], (double) v[a] / w[a]));

        int totalW = 0, totalV = 0;
        for (int i : idx) {
            if (totalW + w[i] <= W) {
                totalW += w[i];
                totalV += v[i];
            }
        }
        return totalV;
    }
}
