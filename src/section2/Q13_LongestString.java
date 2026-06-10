package section2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

// Find the longest string — use max(Comparator.comparingInt(String::length))
public class Q13_LongestString {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("java", "springboot", "microservices");
        // Expected: microservices

        Optional<String> max = words.stream()
                .max(Comparator.comparing(String::length).reversed());
        System.out.println(max);


    }
}
