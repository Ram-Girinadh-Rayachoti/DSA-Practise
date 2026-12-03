package DsaProblems;

public class MinimumMoves {

    public static void main(String[] args) {

        int[] arr = {
                0, 0, 1, 0, 0, 0, 0, 1,
                1, 0, 0, 0, 1, 0, 0, 0
        };

        System.out.println(minSwaps(arr)); // 2
    }

    private static int minSwaps(int[] arr) {

        int totalOnes = 0;

        // Step 1: Count all ones
        for (int num : arr) {
            if (num == 1) {
                totalOnes++;
            }
        }

        // No need to move anything
        if (totalOnes <= 1) {
            return 0;
        }

        // Step 2: Calculate ones in the first window
        int currentOnes = 0;

        for (int i = 0; i < totalOnes; i++) {
            if (arr[i] == 1) {
                currentOnes++;
            }
        }

        int maxOnes = currentOnes;

        // Step 3: Slide the window
        for (int right = totalOnes; right < arr.length; right++) {

            // Remove the element leaving the window
            if (arr[right - totalOnes] == 1) {
                currentOnes--;
            }

            // Add the new element entering the window
            if (arr[right] == 1) {
                currentOnes++;
            }

            maxOnes = Math.max(maxOnes, currentOnes);
        }

        // Step 4: Minimum swaps required
        return totalOnes - maxOnes;
    }
}