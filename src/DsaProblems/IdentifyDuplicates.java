package DsaProblems;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IdentifyDuplicates {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,2,3,5,6,4,2,3,4,5,6,2};
        uniqueDuplicates(arr);
        duplicates(arr);
        duplicatePositions(arr);

    }
    private static void uniqueDuplicates(int[] arr){
        Set<Integer> set = new HashSet<>();
        Set<Integer> result = Arrays.stream(arr).boxed().filter(c->!set.add(c)).collect(Collectors.toSet());
        System.out.println("unique Duplicates are : " + result);
    }

    private static void duplicates(int[] arr){
        Set<Integer> set = new HashSet<>();
        List<Integer> result = Arrays.stream(arr).boxed().filter(c->!set.add(c)).toList();
        System.out.println("Duplicates are : " + result);
    }

    private static void duplicatePositions(int[] arr){
        Set<Integer> seen = new HashSet<>();
        List<List<Integer>> result = IntStream.range(0,arr.length).boxed().filter(c->!seen.add(arr[c])).map(c->List.of(c,arr[c])).toList();
        System.out.println(result);
    }
}
