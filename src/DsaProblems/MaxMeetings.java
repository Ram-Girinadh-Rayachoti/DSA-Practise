package DsaProblems;

import java.util.Arrays;

public class MaxMeetings {
    public static void main(String[] args) {
        int [][]input = {{0,6}, {1,3}, {3,7}, {4,5}, {5,8}, {6,7}, {7,9}, {8,9}};
//        Given start/end times and one room, accept meeting requests such that maximum meetings can be accommodated.
        Arrays.sort(input, (a,b)->Integer.compare(a[1],b[1]));
        int count = 0;
        int lstEndTime = Integer.MIN_VALUE;

        for(int[] start : input){
            int first = start[0];
            int last = start[1];
            if(first>=lstEndTime){
                count++;
                lstEndTime = last;
            }
        }
        System.out.println(count);
    }
}
