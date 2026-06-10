package section1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

// Find the second highest number — use distinct(), sort descending, skip(1), findFirst()
public class Q02_SecondHighestNumber {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(100, 20, 30, 40, 50);
        // Expected: 50
        Integer i = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().get();
        System.out.println(i);

        List<Integer> withDuplicates = Arrays.asList(50, 50, 20, 50, 30, 40);
        // distinct() removes duplicate 50 before finding second highest
        // Expected: 40

        Integer j = withDuplicates.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().get();
        System.out.println(j);


    }
}
