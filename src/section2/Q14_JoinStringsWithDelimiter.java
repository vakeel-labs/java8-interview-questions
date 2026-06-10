package section2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Join strings with delimiter and wrap in brackets — use Collectors.joining(", ", "[", "]")
public class Q14_JoinStringsWithDelimiter {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        // Expected: [Alice, Bob, Charlie]
        String collect = names.stream()
                .collect(Collectors.joining(",", "[", "]"));
        System.out.println(collect);

    }
}
