package DsaProblems;

import java.util.Arrays;

public class LongestUniformSubstring {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(longestUniformSubstring("aabbbc")));           // [2, 3]
        System.out.println(Arrays.toString(longestUniformSubstring("abbbcccda")));        // [1, 3]
        System.out.println(Arrays.toString(longestUniformSubstring("aabbbcdd")));         // [2, 3]
        System.out.println(Arrays.toString(longestUniformSubstring("aaabbhhhhhbcca")));   // [5, 5]
        System.out.println(Arrays.toString(longestUniformSubstring("abbbcdjgjfsksnbb"))); // [1, 3]
        System.out.println(Arrays.toString(longestUniformSubstring("")));                 // [-1, 0]
    }

    // Returns {startIndex, length} of the first longest run of the same character.
    private static int[] longestUniformSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return new int[]{-1, 0};
        }
        int maxStart = 0, maxLength = 1;
        int start = 0;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                start = i;
            }
            int length = i - start + 1;
            if (length > maxLength) {
                maxStart = start;
                maxLength = length;
            }
        }
        return new int[]{maxStart, maxLength};
    }
}
