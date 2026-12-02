package JavaPrograms.binaryseach;

// LeetCode 69 - Sqrt(x) (Easy)
public class SqrtX {
    public static void main(String[] args) {
        int x = 8;
        System.out.println(new SqrtX().mySqrt(x));
    }

    public int mySqrt(int x) {
        int left = 0;
        int right = x;
        int answer = 0;

        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (middle == 0 || middle <= x / middle) {
                answer = middle;
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return answer;
    }
}
