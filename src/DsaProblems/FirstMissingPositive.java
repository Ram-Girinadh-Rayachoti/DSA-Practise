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

    // Optimal: O(n) time, O(1) extra space (cyclic sort, modifies the input).
    // The answer is always in [1, n + 1], so place each value v in [1, n] at index v - 1.
    // The first index i where nums[i] != i + 1 gives the answer i + 1.
    public static int firstMissingPositiveOptimal(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            // Keep swapping until nums[i] is out of range or already in its correct spot
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int target = nums[i] - 1;
                int temp = nums[target];
                nums[target] = nums[i];
                nums[i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }

    public static void main(String[] args) {
        System.out.println(firstMissingPositive(new int[]{1, 2, 0}));       // 3
        System.out.println(firstMissingPositive(new int[]{3, 4, -1, 1}));   // 2
        System.out.println(firstMissingPositive(new int[]{7, 8, 9, 11}));   // 1

        System.out.println(firstMissingPositiveOptimal(new int[]{1, 2, 0}));       // 3
        System.out.println(firstMissingPositiveOptimal(new int[]{3, 4, -1, 1}));   // 2
        System.out.println(firstMissingPositiveOptimal(new int[]{7, 8, 9, 11}));   // 1
        System.out.println(firstMissingPositiveOptimal(new int[]{1, 1}));          // 2
        System.out.println(firstMissingPositiveOptimal(new int[]{}));              // 1
    }
}
