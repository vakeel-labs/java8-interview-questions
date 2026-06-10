package section1;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Remove duplicate integers from a list using distinct()
public class Q01_RemoveDuplicates {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1);

        // use stream distinct() and collect to list
        // Expected: [1, 2, 3, 4]

        List<Integer> collect = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
