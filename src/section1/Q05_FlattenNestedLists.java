package section1;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

// Flatten a nested list — use flatMap(Collection::stream)
public class Q05_FlattenNestedLists {

    public static void main(String[] args) {

        List<List<Integer>> nestedList = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(3, 4),
            Arrays.asList(5, 6)
        );
       // [1,2],[3,4],[5,6] ->
        // Expected: [1, 2, 3, 4, 5, 6]

        List<Integer> collect = nestedList.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
