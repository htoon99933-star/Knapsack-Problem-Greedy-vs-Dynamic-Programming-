import java.util.Random;

/** Generates random items with a fixed seed so results are reproducible. */
public class DataGenerator {

    // returns {weights, values}
    public static int[][] generate(int n, int maxW, int maxV, long seed) {
        Random rnd = new Random(seed);
        int[] w = new int[n];
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            w[i] = rnd.nextInt(maxW) + 1;
            v[i] = rnd.nextInt(maxV) + 1;
        }
        return new int[][]{w, v};
    }
}
