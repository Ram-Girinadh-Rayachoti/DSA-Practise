package DsaProblems;

public class JumpGame {
    public static void main(String[] args) {
        int[] input = {3, 2, 1, 1, 8, 6};
        System.out.println(canJump(input));
    }

    private static boolean canJump(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {

            // Cannot reach this index
            if (i > maxReach) {
                return false;
            }

            // Update the farthest reachable index
            maxReach = Math.max(maxReach, i + nums[i]);

            // We can reach the last index
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }
}
