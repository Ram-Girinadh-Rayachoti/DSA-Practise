package DsaProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PartitionLabels {
    public static void main(String[] args) {
        System.out.println(partition("ababbacaaxyxyxzzxyzdefgegdehjikjljkl")); // [ababbacaa, defgegde, hjikjljkl]
    }

    private static List<String> partition(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            lastIndex.put(s.charAt(i), i);
        }
        List<String> result = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex.get(s.charAt(i)));
            // a single-character block is not cut on its own; it joins the next block
            if (i == end && (i > start || i == s.length() - 1)) {
                result.add(s.substring(start, end + 1));
                start = i + 1;
            }
        }
        return result;
    }
}
