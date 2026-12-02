package JavaPrograms.binaryseach;

// LeetCode 4 - Median of Two Sorted Arrays (Hard)
public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] nums1 = {1, 2};
        int[] nums2 = {3, 4};
        System.out.println(new MedianOfTwoSortedArrays().findMedianSortedArrays(nums1, nums2));
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int firstLength = nums1.length;
        int secondLength = nums2.length;
        int leftSize = (firstLength + secondLength + 1) / 2;
        int left = Math.max(0, leftSize - secondLength);
        int right = Math.min(firstLength, leftSize);

        while (left <= right) {
            int firstCut = left + (right - left) / 2;
            int secondCut = leftSize - firstCut;

            int firstLeft = firstCut == 0 ? Integer.MIN_VALUE : nums1[firstCut - 1];
            int firstRight = firstCut == firstLength ? Integer.MAX_VALUE : nums1[firstCut];
            int secondLeft = secondCut == 0 ? Integer.MIN_VALUE : nums2[secondCut - 1];
            int secondRight = secondCut == secondLength ? Integer.MAX_VALUE : nums2[secondCut];

            if (firstLeft <= secondRight && secondLeft <= firstRight) {
                int maxLeft = Math.max(firstLeft, secondLeft);
                if ((firstLength + secondLength) % 2 == 1) {
                    return maxLeft;
                }
                int minRight = Math.min(firstRight, secondRight);
                return ((double) maxLeft + minRight) / 2;
            }
            if (firstLeft > secondRight) {
                right = firstCut - 1;
            } else {
                left = firstCut + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays must be sorted.");
    }
}
