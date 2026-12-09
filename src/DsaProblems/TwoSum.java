package DsaProblems;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int needed = target - nums[i];

            if (map.containsKey(needed)) {
                return new int[]{map.get(needed), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] nums1 = {3, 4, 5, 6};
        System.out.println(java.util.Arrays.toString(twoSum(nums1, 7))
        ); // [0, 1]

        int[] nums2 = {4, 5, 6};
        System.out.println(java.util.Arrays.toString(twoSum(nums2, 10))
        ); // [0, 2]
    }
}