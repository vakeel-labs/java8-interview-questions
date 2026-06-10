package section1;

import java.util.Arrays;
import java.util.List;

// Compute sum of squares — use mapToInt(n -> n * n).sum()
public class Q04_SumOfSquares {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        // 1 + 4 + 9 + 16 = 30
        // Expected: 30

        int sum = numbers.stream()
                .mapToInt(x -> x * x)
                .sum();

        System.out.println(sum);
    }
}
