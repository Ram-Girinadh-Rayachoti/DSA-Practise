package DsaProblems;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class FrequentIPAddress {
    public static void main(String[] args) {
        List<String> lines = Arrays.asList("10.0.0.1 - GET 2020-08-24","10.0.0.1 - GET 2020-08-23","10.0.0.2 - GET 2020-08-24","10.0.0.2 - GET 2020-08-23");

        Map<String,Long> map = lines.stream().map(line -> line.split(" ")[0])
                .collect(Collectors.groupingBy(ip -> ip, Collectors.counting()));

        long max = map.values().stream().max(Long::compareTo).orElse(0L);

        String result = map.entrySet().stream().filter(e -> e.getValue() == max).map(Map.Entry::getKey).sorted()
                .collect(Collectors.joining(","));

        System.out.println(result);
    }
}
