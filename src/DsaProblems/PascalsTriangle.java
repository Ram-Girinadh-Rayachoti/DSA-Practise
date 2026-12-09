package DsaProblems;


import java.util.*;

public class PascalsTriangle {

    public static List<List<Integer>> generate(int numRows) {

        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

            List<Integer> currentRow = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    currentRow.add(1);
                } else {

                    int value = triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j);

                    currentRow.add(value);
                }
            }

            triangle.add(currentRow);
        }

        return triangle;
    }

    public static void main(String[] args) {

        int numRows = 10;

        List<List<Integer>> result = generate(numRows);

        System.out.println(result);
    }
}
