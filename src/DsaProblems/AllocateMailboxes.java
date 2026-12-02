package DSAHard;

import java.util.Arrays;

public class AllocateMailboxes {
    static void main(String[] args) {
        int[] houses = {1, 4, 8, 10, 20};
        int k = 3;
        System.out.println(minDistance(houses,k));
    }

    private static int minDistance(int[] houses, int k) {

        Arrays.sort(houses);

        int n = houses.length;

        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + houses[i];
        }

        int[][] cost = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                int mid = (i + j) / 2;

                int leftCost =
                        houses[mid] * (mid - i)
                                - (prefix[mid] - prefix[i]);

                int rightCost =
                        (prefix[j + 1] - prefix[mid + 1])
                                - houses[mid] * (j - mid);

                cost[i][j] = leftCost + rightCost;
            }
        }

        int[][] dp = new int[n + 1][k + 1];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dp[0][0] = 0;

        for (int m = 1; m <= k; m++) {

            for (int i = m; i <= n; i++) {

                for (int j = m - 1; j < i; j++) {

                    if (dp[j][m - 1] == Integer.MAX_VALUE) {
                        continue;
                    }

                    dp[i][m] = Math.min(
                            dp[i][m],
                            dp[j][m - 1] + cost[j][i - 1]
                    );
                }
            }
        }

        return dp[n][k];
    }
}
