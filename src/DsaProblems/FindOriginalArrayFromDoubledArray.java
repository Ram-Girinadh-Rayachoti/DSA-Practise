package DsaProblems;

import java.util.*;

public class FindOriginalArrayFromDoubledArray {
    public static void main(String[] args) {
        int[] input = {1,3,4,2,6,8};
        System.out.println(Arrays.toString(findOriginalArray(input)));
    }

    public static int[] findOriginalArray(int[] changed) {
        int n = changed.length;

        if(n % 2 != 0){
            return new int[0];
        }
        Arrays.sort(changed);

        Map<Integer,Integer> map = new HashMap<>();
//        Map<Integer,Integer> map = new TreeMap<>();
        for(int num : changed){
            map.put(num,map.getOrDefault(num,0) + 1);
        }

        int[] result = new int[n / 2];
        int index = 0;

//        List<Integer> keys = new ArrayList<>(map.keySet());

//        for(int num : keys){
        for(int num : changed){
            int count = map.getOrDefault(num,0);

            if(count == 0){
                continue;
            }

            int doubleNum = num * 2;

            if(num == 0){
                if(count < 2){
                    return new int[0];
                }
                map.put(0,count - 2);

                result[index++] = 0;
                continue;
            }
            int doubleCount = map.getOrDefault(doubleNum,0);

            if(doubleCount == 0){
                return new int[0];
            }
            map.put(num,count - 1);
            map.put(doubleNum, doubleCount - 1);

            result[index++] = num;
        }
        return result;
    }
}
