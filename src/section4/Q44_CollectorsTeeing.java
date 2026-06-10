package section4;

import model.Employee;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

// Find min and max salary in a single pass — use Collectors.teeing() [Java 12+]
public class Q44_CollectorsTeeing {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Alice", "IT",      70000),
            new Employee(2, "Bob",   "HR",      50000),
            new Employee(3, "Carol", "IT",      90000),
            new Employee(4, "Dave",  "HR",      60000),
            new Employee(5, "Eve",   "IT",      80000),
            new Employee(6, "Frank", "Finance", 75000),
            new Employee(7, "Grace", "Finance", 65000)
        );
        // teeing(minBy(salary), maxBy(salary), (min, max) -> "Min: " + min + " Max: " + max)
        // Expected: Min: Bob:50000  Max: Carol:90000

        // Java 8 alternative: mapToInt(salary).summaryStatistics() gives min and max values (not Employee objects)

        // Java 8 alternative (values only, not Employee objects)

        IntSummaryStatistics intSummaryStatistics = employees.stream().mapToInt(x -> x.getSalary())
                .summaryStatistics();

        System.out.println(intSummaryStatistics);

        String collect = employees.stream()
                .collect(Collectors.teeing(
                        Collectors.minBy(Comparator.comparing(Employee::getSalary)),
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                        (min, max) -> "max " + max.get() + " min " + min.get()
                ));
        System.out.println(collect);
    }
}
