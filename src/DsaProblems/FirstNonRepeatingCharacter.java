package DsaProblems;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "geeksforgeeks";
        System.out.println(firstUnique(str));
    }

    private static Character firstUnique(String str) {
        int[] freq = new int[256];
        for(char c : str.toCharArray()){
            freq[c]++;
        }
        for(int i = 0; i < str.length(); i++){
            if(freq[str.charAt(i)] == 1){
                return str.charAt(i);
            }
        }
        return null;
    }
}
