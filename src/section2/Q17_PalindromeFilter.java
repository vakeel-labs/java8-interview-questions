package section2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Filter only palindrome strings — use filter(s -> s.equals(new StringBuilder(s).reverse().toString()))
public class Q17_PalindromeFilter {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("racecar", "hello", "level", "world", "madam", "java", "noon");
        // Expected: [racecar, level, madam, noon]

        List<String> collect = words.stream()
                .filter(x -> new StringBuilder(x).reverse().toString().equals(x))
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
