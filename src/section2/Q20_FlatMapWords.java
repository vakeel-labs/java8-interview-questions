package section2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

// Split sentences into individual words — use flatMap(s -> Arrays.stream(s.split("\\s+")))
public class Q20_FlatMapWords {

    public static void main(String[] args) {

        List<String> sentences = Arrays.asList("Hello World", "Java Streams");
        // Expected: [Hello, World, Java, Streams]

        List<String> collect = sentences.stream()
                .flatMap(x -> Arrays.stream(x.split(" ")))
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
