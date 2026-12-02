package DsaProblems;

public class FairSplits {
    public static void main(String[] args) {
        int[] A = {0,-1,4,0,3};
        int[] B = {-1,4,0,0,3};
        System.out.println(fairSplits(A, B));
    }

    private static int fairSplits(int[] a, int[] b) {
        long totalA = 0;
        long totalB = 0;
        for (int i = 0; i < a.length; i++) {
            totalA += a[i];
            totalB += b[i];
        }

        int count = 0;
        long leftA = 0;
        long leftB = 0;
        for (int i = 0; i < a.length - 1; i++) {
            leftA += a[i];
            leftB += b[i];

            long rightA = totalA - leftA;
            long rightB = totalB - leftB;

            if (leftA == leftB && rightA == rightB && leftA == rightA) {
                count++;
            }
        }
        return count;
    }
}
