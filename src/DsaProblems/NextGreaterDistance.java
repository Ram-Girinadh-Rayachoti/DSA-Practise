package DsaProblems;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterDistance {
    public static void main(String[] args) {
        int[] input = {71, 72, 76, 69, 70, 50, 78, 80};
        int[] output = nextGreaterDistance(input);
        System.out.println(Arrays.toString(output));
    }

    private static int[] nextGreaterDistance(int[] input) {
        int[] result = new int[input.length];
//        Arrays.fill(result,0);
//        for(int i = 0; i < input.length; i++){
//            for(int j = i + 1; j < input.length; j++){
//                if(input[i] < input[j]){
//                    result[i] = j - i;
//                    break;
//                }
//            }
//        }

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < input.length; i++) {

            while (!stack.isEmpty() && input[i] > input[stack.peek()]) {

                int previousIndex = stack.pop();
                result[previousIndex] = i - previousIndex;
            }

            stack.push(i);
        }

        return result;
    }
}
