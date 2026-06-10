package section1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Sort and collect to an unmodifiable list — use Collectors.toUnmodifiableList() [Java 10+]
public class Q09_CollectToImmutableList {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 3, 1, 4, 2);
        // sort then collect to unmodifiable list
        // Expected sorted: [1, 2, 3, 4, 5]
        // calling result.add(99) must throw UnsupportedOperationException

        List<Integer> collect = numbers.stream()
                .collect(Collectors.toUnmodifiableList());

        System.out.println(collect);

        collect.add(100);
    }
}
