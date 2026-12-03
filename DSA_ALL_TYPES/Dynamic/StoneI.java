import java.util.*;

public class StoneI {

    public static boolean stoneGame(int[] piles) {

        int n = piles.length;

        int[][] dp = new int[n][n];

        // Base condition
        for (int i = 0; i < n; i++) {
            dp[i][i] = piles[i];
        }

        // Interval DP
        for (int len = 2; len <= n; len++) {

            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1;

                int left = piles[i] - dp[i + 1][j];

                int right = piles[j] - dp[i][j - 1];

                dp[i][j] = Math.max(left, right);
            }
        }

        return dp[0][n - 1] > 0;
    }

    public static void main(String[] args) {

        int[] piles = {5, 3, 4, 5};

        boolean result = stoneGame(piles);

        System.out.println(result);
    }
}
