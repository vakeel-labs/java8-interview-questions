package section1;

import java.util.Arrays;
import java.util.List;

// Compute product of all numbers — use reduce(1, (a, b) -> a * b)
public class Q06_ProductOfAllNumbers {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // 1 × 2 × 3 × 4 × 5 = 120
        // Expected: 120

        Integer reduce = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println(reduce);
    }
}
