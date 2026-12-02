package DsaProblems;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        int[] input = {5,10,6,8,6};
        int[] output = nextGreaterElement(input);
        System.out.println(Arrays.toString(output));
    }

    private static int[] nextGreaterElement(int[] input) {
        int[] result = new int[input.length];
        Stack<Integer> stack= new Stack<>();
        for(int i = input.length - 1; i >= 0; i--){
            while(!stack.isEmpty() && stack.peek() <= input[i]){
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(input[i]);
        }
        return result;
    }

//    private static int[] nextGreaterElement(int[] input) {
//        int[] result = new int[input.length];
//        Arrays.fill(result,-1);
//        for(int i = 0; i < input.length; i++){
//            for(int j = i + 1; j < input.length; j++){
//                if(input[i] < input[j]){
//                    result[i] = input[j];
//                    break;
//                }
//            }
//        }
//        return result;
//    }


}
