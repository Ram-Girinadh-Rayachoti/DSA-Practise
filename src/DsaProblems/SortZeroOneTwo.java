package DsaProblems;

import java.util.Arrays;

public class SortZeroOneTwo {

    public static void sortColors(int[] arr) {
        if (arr == null || arr.length < 2) return;

        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0:
                    swap(arr, low++, mid++);
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(arr, mid, high--);
                    break;
                default:
                    throw new IllegalArgumentException("Only 0, 1, 2 allowed: " + arr[mid]);
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public static void main(String[] args) {
        int[] a = {2, 0, 2, 1, 1, 0};
        sortColors(a);
        System.out.println(Arrays.toString(a)); // [0, 0, 1, 1, 2, 2]

        int[] b = {2, 2, 2, 0, 0};
        sortColors(b);
        System.out.println(Arrays.toString(b)); // [0, 0, 2, 2, 2]

        int[] c = {1, 1, 1};
        sortColors(c);
        System.out.println(Arrays.toString(c)); // [1, 1, 1]
    }
}
