package DsaProblems;

public class SentenceAnagramCount {

    private static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {

        String s = "too hot";

        System.out.println(countAnagrams(s)); // 18
    }

    private static long countAnagrams(String s) {

        String[] words = s.split(" ");

        int maxLength = 0;

        for (String word : words) {
            maxLength = Math.max(maxLength, word.length());
        }

        // Precompute factorials
        long[] fact = new long[maxLength + 1];

        fact[0] = 1;

        for (int i = 1; i <= maxLength; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }

        long result = 1;

        for (String word : words) {

            int[] freq = new int[26];

            for (char ch : word.toCharArray()) {
                freq[ch - 'a']++;
            }

            long numerator = fact[word.length()];
            long denominator = 1;

            for (int count : freq) {
                denominator = (denominator * fact[count]) % MOD;
            }

            long permutations =
                    (numerator * modInverse(denominator)) % MOD;

            result = (result * permutations) % MOD;
        }

        return result;
    }

    // Fermat's Little Theorem
    private static long modInverse(long num) {

        return power(num, MOD - 2);
    }

    private static long power(long base, long exponent) {

        long result = 1;

        while (exponent > 0) {

            if (exponent % 2 == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exponent /= 2;
        }

        return result;
    }
}
