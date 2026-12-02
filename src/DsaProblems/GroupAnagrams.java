package DsaProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] input = {"eat", "tea", "ate", "nat", "bat", "tan"};
        System.out.println(groupAnagrams(input)); // [[bat], [nat, tan], [ate, eat, tea]]
    }

    private static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        List<List<String>> result = new ArrayList<>(groups.values());
        for (List<String> group : result) {
            Collections.sort(group);
        }
        result.sort(Comparator.comparingInt((List<String> g) -> g.size()).thenComparing(g -> g.get(0)));
        return result;
    }
}
