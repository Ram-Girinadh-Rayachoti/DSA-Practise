package DsaProblems;

import java.util.*;

public class MeetingRooms {

    public static int minMeetingRooms(int[][] meetings) {
        if (meetings == null || meetings.length == 0) {
            return 0;
        }

        // Sort by start time (Integer.compare avoids overflow from a - b)
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap of end times: the top is the room that frees up earliest
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();

        for (int[] m : meetings) {
            // [start, end): a room is free if its meeting ended at or before this start
            if (!endTimes.isEmpty() && endTimes.peek() <= m[0]) {
                endTimes.poll(); // reuse that room
            }
            endTimes.offer(m[1]);
        }
        return endTimes.size();
    }

    public static int minMeetingRoomsSweep(int[][] meetings) {
        int n = meetings.length;
        int[] starts = new int[n], ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = meetings[i][0];
            ends[i] = meetings[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0, e = 0;
        for (int s = 0; s < n; s++) {
            if (starts[s] < ends[e]) {
                rooms++;          // no meeting has ended yet, so open a room
            } else {
                e++;              // a meeting ended at or before this start; reuse its room
            }
        }
        return rooms;
    }

    public static void main(String[] args) {
        System.out.println(minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}})); // 2
        System.out.println(minMeetingRooms(new int[][]{{7, 10}, {2, 4}}));            // 1
        System.out.println(minMeetingRooms(new int[][]{{1, 5}, {5, 10}}));            // 1 (back-to-back)
        System.out.println(minMeetingRooms(new int[][]{{1, 5}, {2, 6}, {3, 7}}));     // 3


        System.out.println(minMeetingRoomsSweep(new int[][]{{0, 30}, {5, 10}, {15, 20}})); // 2
        System.out.println(minMeetingRoomsSweep(new int[][]{{7, 10}, {2, 4}}));            // 1
        System.out.println(minMeetingRoomsSweep(new int[][]{{1, 5}, {5, 10}}));            // 1 (back-to-back)
        System.out.println(minMeetingRoomsSweep(new int[][]{{1, 5}, {2, 6}, {3, 7}}));     // 3
    }
}