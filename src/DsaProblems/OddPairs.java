package DsaProblems;

public class OddPairs {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,6,8,9,10};
        System.out.println(oddPairs(arr));
    }

    private static boolean oddPairs(int[] arr) {
        int even = 0;
        int odd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        return even == odd;
    }
}
