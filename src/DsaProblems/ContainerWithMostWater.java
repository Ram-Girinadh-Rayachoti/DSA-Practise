package DsaProblems;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height1 = {1, 4, 2, 3};
        int[] height2 = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println(maxArea(height1));
        System.out.println(maxArea(height2));
    }

    private static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while (left < right) {

            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);

            int currentWater = width * minHeight;

            maxWater = Math.max(maxWater, currentWater);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }
}
