package DsaProblems;

import java.util.HashSet;
import java.util.Set;

public class FirstMissingPositive {

    public static int firstMissingPositive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (num > 0) {
                set.add(num);
            }
        }

        int smallest = 1;

        while (set.contains(smallest)) {
            smallest++;
        }

        return smallest;
    }

    public static void main(String[] args) {
        System.out.println(firstMissingPositive(new int[]{1, 2, 0}));       // 3
        System.out.println(firstMissingPositive(new int[]{3, 4, -1, 1}));   // 2
        System.out.println(firstMissingPositive(new int[]{7, 8, 9, 11}));   // 1
    }
}
