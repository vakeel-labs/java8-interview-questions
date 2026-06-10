package section1;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Partition integers into even and odd — use Collectors.partitioningBy(n -> n % 2 == 0)
public class Q08_PartitionEvenOdd {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        // Expected: {false=[1, 3, 5], true=[2, 4, 6]}

        Map<Boolean, List<Integer>> collect = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(collect);
    }
}
