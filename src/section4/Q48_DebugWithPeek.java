package section4;

import model.Employee;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Use peek() to trace pipeline stages — proves elements flow vertically (one at a time), not horizontally
public class Q48_DebugWithPeek {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Alice", "IT",      70000),
            new Employee(2, "Bob",   "HR",      50000),
            new Employee(3, "Carol", "IT",      90000),
            new Employee(4, "Dave",  "HR",      60000),
            new Employee(5, "Eve",   "IT",      80000)
        );
        // add peek() before filter, after filter, and after map
        // filter: salary > 60000
        // map: Employee::getName
        // Expected console order:
        //   peek-source: Alice  → passes filter → peek-mapped: Alice
        //   peek-source: Bob    → filtered out  (only source peek fires)
        //   peek-source: Carol  → passes filter → peek-mapped: Carol
        //   peek-source: Dave   → filtered out
        //   peek-source: Eve    → passes filter → peek-mapped: Eve

        List<String> result = employees.stream()
                .peek(e  -> System.out.println("peek-source: "  + e.getName()))
                .filter(e -> e.getSalary() > 60000)
                .peek(e  -> System.out.println("peek-filtered: " + e.getName()))
                .map(Employee::getName)
                .peek(n  -> System.out.println("peek-mapped: "  + n))
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
