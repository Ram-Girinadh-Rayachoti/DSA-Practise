package DsaProblems;

import java.util.HashMap;
import java.util.Map;

public class BestAverageGrade {
    public static void main(String[] args) {
        String[][] input1 = {{"Bobby", "87"}, {"Charles", "100"}, {"Eric", "64"}, {"Charles", "22"}};
        System.out.println(bestAverageGrade(input1)); // 87

        String[][] input2 = {{"Bobby", "-64"}, {"Charles", "-65"}, {"Charles", "-66"}};
        System.out.println(bestAverageGrade(input2)); // -64
    }

    private static int bestAverageGrade(String[][] scores) {
        if (scores == null || scores.length == 0) {
            return 0;
        }
        Map<String, int[]> totals = new HashMap<>(); // name -> {sum, count}
        for (String[] entry : scores) {
            int[] total = totals.computeIfAbsent(entry[0], k -> new int[2]);
            total[0] += Integer.parseInt(entry[1]);
            total[1]++;
        }
        int best = Integer.MIN_VALUE;
        for (int[] total : totals.values()) {
            int average = (int) Math.floor((double) total[0] / total[1]);
            best = Math.max(best, average);
        }
        return best;
    }
}
