package DsaProblems;


import java.util.*;

public class WordPattern {

    public static boolean followsPattern(String s1, String s2) {

        String[] words = s2.trim().isEmpty()
                ? new String[0]
                : s2.trim().split("\\s+");

        // Number of pattern characters must equal number of words
        if (s1.length() != words.length) {
            return false;
        }

        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);
            String word = words[i];

            // Check character -> word mapping
            if (charToWord.containsKey(ch)) {
                if (!charToWord.get(ch).equals(word)) {
                    return false;
                }
            }

            // Check word -> character mapping
            if (wordToChar.containsKey(word)) {
                if (wordToChar.get(word) != ch) {
                    return false;
                }
            }

            // Store mappings
            charToWord.put(ch, word);
            wordToChar.put(word, ch);
        }

        return true;
    }

    public static void main(String[] args) {

        String s1 = "abba";
        String s2 = "dog cat cat dog";

        System.out.println(followsPattern(s1, s2));
    }
}
