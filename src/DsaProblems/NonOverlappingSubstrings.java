package DsaProblems;

public class NonOverlappingSubstrings {
    public static void main(String[] args) {
        String s = "sashalikesana";
        System.out.println(nonOverlappingSubstrings(s));
    }

    private static int nonOverlappingSubstrings(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last,-1);

        int count = 0;
        int n = s.length();

        for(int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            if(last[c] != -1){
                count++;
                java.util.Arrays.fill(last,-1);
            } else {
                last[c] = i;
            }
        }
        return count;
    }
}
