package DsaProblems;

import java.util.*;

public class UniqueSubstrings {

    public static List<String> uniqueSubstrings(String s, int k) {
        if (s == null || k <= 0 || k > s.length()) {
            return new ArrayList<>();
        }

        Set<String> seen = new LinkedHashSet<>();
        for (int i = 0; i + k <= s.length(); i++) {
            seen.add(s.substring(i, i + k));
        }
        return new ArrayList<>(seen);
    }

    public static void main(String[] args) {
        System.out.println(uniqueSubstrings("abacab", 3)); // [aba, bac, aca, cab]
        System.out.println(uniqueSubstrings("aaaa", 2));   // [aa]
        System.out.println(uniqueSubstrings("abc", 0));    // []
        System.out.println(uniqueSubstrings("abc", 4));    // []
        System.out.println(uniqueSubstrings("abc", 3));    // [abc]
    }
}
