package DsaProblems;

import java.util.Arrays;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] input = {0, 1, 0, 3, 12,0};
        int index = 0;
        for(int n : input){
            if(n!=0){
                input[index++] = n;
            }
        }
        while(index < input.length){
            input[index++] = 0;
        }
        System.out.println(Arrays.toString(input));
    }
}
