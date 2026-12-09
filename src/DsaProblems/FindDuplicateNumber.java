package DsaProblems;


public class FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {

        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);


        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 2, 3, 2, 2};
        int[] nums2 = {1, 2, 3, 4, 4};

        System.out.println(findDuplicate(nums1)); // 2
        System.out.println(findDuplicate(nums2)); // 4
    }
}
