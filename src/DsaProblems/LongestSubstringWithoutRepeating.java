package DsaProblems;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        System.out.println(longestSubstring("abcdabbe")); // abcd
        System.out.println(longestSubstring("abcabcbb")); // abc
        System.out.println(longestSubstring("bbbbb"));    // b
        System.out.println(longestSubstring("pwwkew"));   // wke
        System.out.println(longestSubstring(""));         // (empty)

        List<User> users = List.of(
                new User(1, "user1"), new User(2, "user2"), new User(3, "user3"),
                new User(4, "user1"), new User(5, "user3"));
        List<User> result = longestUniqueUsers(users);
        System.out.println("Length: " + result.size() + ", Subarray: " + result);
    }

    private static String longestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0, maxStart = 0, maxLength = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= start) {
                start = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, i);
            if (i - start + 1 > maxLength) {
                maxStart = start;
                maxLength = i - start + 1;
            }
        }
        return s.substring(maxStart, maxStart + maxLength);
    }

    record User(int userId, String userName) {
        @Override
        public String toString() {
            return "{" + userId + "," + userName + "}";
        }
    }

    private static List<User> longestUniqueUsers(List<User> users) {
        Map<String, Integer> lastSeen = new HashMap<>();
        int start = 0, maxStart = 0, maxLength = 0;
        for (int i = 0; i < users.size(); i++) {
            String name = users.get(i).userName();
            if (lastSeen.containsKey(name) && lastSeen.get(name) >= start) {
                start = lastSeen.get(name) + 1;
            }
            lastSeen.put(name, i);
            if (i - start + 1 > maxLength) {
                maxStart = start;
                maxLength = i - start + 1;
            }
        }
        return users.subList(maxStart, maxStart + maxLength);
    }
}
