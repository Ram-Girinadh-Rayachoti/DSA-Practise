package JavaPrograms.binaryseach;

// LeetCode 410 - Split Array Largest Sum (Hard)
public class SplitArrayLargestSum {
    public static void main(String[] args) {
        int[] nums = {7, 2, 5, 10, 8};
        int subarrays = 2;
        System.out.println(new SplitArrayLargestSum().splitArray(nums, subarrays));
    }

    public int splitArray(int[] nums, int k) {
        long left = 0;
        long right = 0;
        for (int number : nums) {
            left = Math.max(left, number);
            right += number;
        }

        while (left < right) {
            long maximumSum = left + (right - left) / 2;
            if (requiredSubarrays(nums, maximumSum) <= k) {
                right = maximumSum;
            } else {
                left = maximumSum + 1;
            }
        }
        return (int) left;
    }

    private int requiredSubarrays(int[] nums, long maximumSum) {
        int subarrays = 1;
        long currentSum = 0;
        for (int number : nums) {
            if (currentSum + number > maximumSum) {
                subarrays++;
                currentSum = number;
            } else {
                currentSum += number;
            }
        }
        return subarrays;
    }
}
