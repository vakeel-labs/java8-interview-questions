package section2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Reverse each word — use map(w -> new StringBuilder(w).reverse().toString())
public class Q16_ReverseEachWord {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("hello", "world", "java");
        // Expected: [olleh, dlrow, avaj]

        List<String> collect = words.stream()
                .map(x -> new StringBuilder(x).reverse().toString())
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
