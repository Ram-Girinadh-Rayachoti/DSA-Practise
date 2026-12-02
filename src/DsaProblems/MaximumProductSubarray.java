package DsaProblems;

public class MaximumProductSubarray {
    public static void main(String[] args) {
        int[] input = {-2,3,-4};
        System.out.println(maxProduct(input));
    }

    private static int maxProduct(int[] nums) {
        int maxProduct = nums[0];
        int minProduct = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            int tempMax = Math.max(num, Math.max(maxProduct * num, minProduct * num));

            int tempMin = Math.min(num, Math.min(maxProduct * num, minProduct * num));

            maxProduct = tempMax;
            minProduct = tempMin;

            result = Math.max(result, maxProduct);
        }

        return result;
    }
}
