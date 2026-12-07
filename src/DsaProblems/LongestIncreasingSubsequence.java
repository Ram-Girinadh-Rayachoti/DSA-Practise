package DsaProblems;

import java.util.*;

public class LongestIncreasingSubsequence {

    public static void main(String[] args) {

        String s = "abhkdfm";

        String result = longestIncreasingSubsequence(s);

        System.out.println("LIS: " + result);
        System.out.println("Length: " + result.length());
    }

    private static String longestIncreasingSubsequence(String s) {

        int n = s.length();

        if (n == 0) {
            return "";
        }

        int[] dp = new int[n];
        int[] parent = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);

        int maxLength = 1;
        int lastIndex = 0;

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (s.charAt(j) < s.charAt(i)) {

                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        parent[i] = j;
                    }
                }
            }

            if (dp[i] > maxLength) {
                maxLength = dp[i];
                lastIndex = i;
            }
        }

        // Reconstruct the subsequence
        StringBuilder result = new StringBuilder();

        int index = lastIndex;

        while (index != -1) {
            result.append(s.charAt(index));
            index = parent[index];
        }

        return result.reverse().toString();
    }
}
