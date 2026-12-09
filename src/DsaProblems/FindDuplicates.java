package DsaProblems;

import java.util.*;

public class FindDuplicates {

    public static List<Integer> findDuplicates(int[] arr) {

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int num : arr) {

            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        return new ArrayList<>(duplicates);
    }

    public static void main(String[] args) {

        int[] arr = {2, 5, 3, 1, 7, 4, 5, 1, 8};

        System.out.println(findDuplicates(arr));
    }
}