package DsaProblems;

import java.util.*;

/*
Problem Statement
You are given a stream of characters arriving one by one.
After each new character arrives, report the length of the longest substring
seen so far that contains no repeated characters.

- Each character must be processed online, as it arrives (no reprocessing).
- The stream can be very large, so the full string is not stored.

accept(ch) -> current best length after consuming ch
getBest()  -> best length seen so far

Example: a, b, c, a -> 1, 2, 3, 3

Approach: sliding window over stream positions.
Keep only the last position each character was seen at, plus the start of the
current window. When ch was last seen inside the window, move the start just
past that position. Memory is O(distinct characters), not O(stream length).
Time: O(1) per accept.
*/
public class StreamLongestUniqueSubstring {

    private final Map<Character, Long> lastSeen = new HashMap<>();
    private long position = 0;    // index of the next incoming character
    private long windowStart = 0; // start index of current no-repeat window
    private int best = 0;

    public int accept(char ch) {
        Long prev = lastSeen.get(ch);
        if (prev != null && prev >= windowStart) {
            windowStart = prev + 1;
        }
        lastSeen.put(ch, position);
        best = (int) Math.max(best, position - windowStart + 1);
        position++;
        return best;
    }

    public int getBest() {
        return best;
    }

    public static void main(String[] args) {
        StreamLongestUniqueSubstring s1 = new StreamLongestUniqueSubstring();
        StringBuilder out = new StringBuilder();
        for (char c : "abca".toCharArray()) {
            out.append(s1.accept(c)).append(' ');
        }
        System.out.println(out.toString().trim()); // 1 2 3 3

        StreamLongestUniqueSubstring s2 = new StreamLongestUniqueSubstring();
        for (char c : "abba".toCharArray()) {
            s2.accept(c);
        }
        System.out.println(s2.getBest()); // 2

        StreamLongestUniqueSubstring s3 = new StreamLongestUniqueSubstring();
        for (char c : "pwwkew".toCharArray()) {
            s3.accept(c);
        }
        System.out.println(s3.getBest()); // 3

        StreamLongestUniqueSubstring s4 = new StreamLongestUniqueSubstring();
        System.out.println(s4.getBest()); // 0
    }
}
