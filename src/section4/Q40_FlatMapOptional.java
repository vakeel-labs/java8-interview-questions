package section4;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Collect all present values from List<Optional<String>> — use filter(isPresent) + map(get)
public class Q40_FlatMapOptional {

    public static void main(String[] args) {

        List<Optional<String>> optionals = Arrays.asList(
            Optional.of("Alice"),
            Optional.empty(),
            Optional.of("Bob"),
            Optional.empty(),
            Optional.of("Carol")
        );
        // Expected: [Alice, Bob, Carol]

        List<String> collect = optionals.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        System.out.println(collect);

        List<String> collect1 = optionals.stream()
                .flatMap(Optional::stream)
                .collect(Collectors.toList());

        System.out.println(collect1);
        // also show Java 9+ approach using flatMap(Optional::stream)
    }
}
