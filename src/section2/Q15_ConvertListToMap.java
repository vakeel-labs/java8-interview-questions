package section2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Convert List<String> to Map<String, Integer> where value is string length — use Collectors.toMap()
public class Q15_ConvertListToMap {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        // Expected: {Alice=5, Bob=3, Charlie=7}

        Map<String, Integer> collect = names.stream()
                .collect(Collectors.toMap(x -> x, x -> x.length()));
        System.out.println(collect);

    }
}
