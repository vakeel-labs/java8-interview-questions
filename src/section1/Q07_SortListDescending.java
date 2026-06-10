package section1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Sort a list of integers in descending order — use sorted(Comparator.reverseOrder())
public class Q07_SortListDescending {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2);
        // Expected: [9, 5, 4, 3, 2, 1, 1]

        List<Integer> collect = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
