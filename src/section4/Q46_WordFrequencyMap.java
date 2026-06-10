package section4;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Count frequency of each word (case-insensitive) — split("\\s+"), lowercase, groupingBy + counting()
public class Q46_WordFrequencyMap {

    public static void main(String[] args) {

        String paragraph =
            "Java streams are great Java streams make code clean " +
            "streams are powerful and streams are lazy";
        // Expected: {java=2, streams=4, are=3, great=1, make=1, code=1, clean=1, powerful=1, and=1, lazy=1}

        Map<String, Long> collect = Arrays.stream(paragraph.split(" ")).map(String::toLowerCase)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

    }
}

