package section4;

import java.util.*;
import java.util.stream.Collectors;

// Flatten all map values into one sorted distinct stream — use values().stream().flatMap(Collection::stream)
public class Q45_StreamOfStreams {

    public static void main(String[] args) {

        Map<String, List<Integer>> data = new HashMap<>();
        data.put("a", Arrays.asList(3, 1, 2));
        data.put("b", Arrays.asList(2, 4, 1));
        // flatten → [3,1,2,2,4,1] → distinct → sorted
        // Expected: [1, 2, 3, 4]

        List<Integer> collect = data.values().stream()
                .flatMap(Collection::stream)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
