package DsaProblems;

import java.util.*;

public class SubarrayMinMaxSum {

    public static void main(String[] args) {
        int[] arr = {4, 3, -1, 7, 0, 3, -3, 2};
        int k = 4;

        System.out.println(sumOfMinMax(arr, k)); // 22
    }

    private static long sumOfMinMax(int[] arr, int k) {
        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();

        long total = 0;

        for (int i = 0; i < arr.length; i++) {

            // 1. Remove indexes outside the current window
            while (!minDeque.isEmpty() && minDeque.peekFirst() <= i - k) {
                minDeque.pollFirst();
            }

            while (!maxDeque.isEmpty() && maxDeque.peekFirst() <= i - k) {
                maxDeque.pollFirst();
            }

            // 2. Maintain increasing order for minimum deque
            while (!minDeque.isEmpty()
                    && arr[minDeque.peekLast()] >= arr[i]) {
                minDeque.pollLast();
            }

            // 3. Maintain decreasing order for maximum deque
            while (!maxDeque.isEmpty()
                    && arr[maxDeque.peekLast()] <= arr[i]) {
                maxDeque.pollLast();
            }

            // 4. Add current index
            minDeque.offerLast(i);
            maxDeque.offerLast(i);

            // 5. Calculate min + max when window size reaches k
            if (i >= k - 1) {
                int min = arr[minDeque.peekFirst()];
                int max = arr[maxDeque.peekFirst()];

                total += (long) min + max;
            }
        }

        return total;
    }
}