package section4;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

// Demonstrate stream laziness — intermediate ops don't run until a terminal op is called
public class Q38_LazyEvaluationDemo {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // build a pipeline with peek() but no terminal op — nothing should print
        // then add collect() and observe that peek() now fires
        // use peek() before and after filter() to prove elements go through the full
        // pipeline one at a time (vertical), not all-filter then all-map (horizontal)
        // Expected console output order for filter(even):
        //   peek before filter: 1
        //   peek before filter: 2
        //   peek after filter:  2
        //   peek before filter: 3
        //   peek before filter: 4
        //   peek after filter:  4
        //   peek before filter: 5

        List<Integer> collect = numbers.stream()
                .peek(x -> System.out.println("number 1 is" + x))
                .filter(x -> x % 2 == 0)
                .peek(x -> System.out.println("number 2 is" + x))
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
