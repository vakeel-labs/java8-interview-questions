package section4;

import model.Employee;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Sort by dept ascending then salary descending — use Comparator.comparing(dept).thenComparing(salary.reversed())
public class Q43_SortByMultipleFields {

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
        // Expected order:
        //   Frank(Finance,75000), Grace(Finance,65000)
        //   Dave(HR,60000),       Bob(HR,50000)
        //   Carol(IT,90000),      Eve(IT,80000),  Alice(IT,70000)

        List<Employee> collect = employees.stream()
                .sorted(Comparator.comparing(Employee::getDept)
                        .thenComparing(Comparator.comparing(Employee::getSalary).reversed())
                ).collect(Collectors.toList());
        System.out.println(collect);
    }
}
