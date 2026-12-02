package DsaProblems;

public class SecondSmallestElement {
    public static void main(String[] args) {
        System.out.println(secondSmallest(new int[]{-1, 0, 1, -2, 2})); // -1
        System.out.println(secondSmallest(new int[]{5, 5, 7}));         // 5
        System.out.println(secondSmallest(new int[]{3}));               // 0
        System.out.println(secondSmallest(new int[]{}));                // 0
    }

    // Returns second smallest element in array x. If x has fewer than 2 elements returns 0.
    private static int secondSmallest(int[] x) {
        if (x == null || x.length < 2) {
            return 0;
        }
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int n : x) {
            if (n < smallest) {
                secondSmallest = smallest;
                smallest = n;
            } else if (n < secondSmallest) {
                secondSmallest = n;
            }
        }
        return secondSmallest;
    }
}
