package DsaProblems;

public class MissingNumInSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 8, 9, 10};
        System.out.println(findMissing(arr));
    }

    private static int findMissing(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == mid + 1) {

                // Missing number is on the right
                left = mid + 1;

            } else {

                // Missing number is at mid or on the left
                right = mid - 1;
            }
        }

        return left + 1;
    }
}
