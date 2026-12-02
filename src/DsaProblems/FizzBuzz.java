package DsaProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FizzBuzz {
    public static void main(String[] args) {
        int input = 15;
        String[] result = new String[input];
        for(int i = 1; i <= input; i++){
            if(i % 3 == 0 && i % 5 == 0){
                result[i - 1] = "FizzBuzz";
            } else if (i % 3 == 0) {
                result[i - 1] = "Fizz";
            } else if (i % 5 == 0) {
                result[i - 1] = "Buzz";
            }else{
                result[i - 1] = String.valueOf(i);
            }
        }
        System.out.println(Arrays.toString(result));
        System.out.println("--------------");
        System.out.println(fizzbuzz(input));
    }

    private static List<String> fizzbuzz(int n) {
        List<String> result = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            if(i % 3 == 0 && i % 5 == 0){
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            }else{
                result.add(String.valueOf(i));
            }
        }
        return result;
    }
}
