package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Group employees by department — use Collectors.groupingBy(Employee::getDept)
public class Q21_GroupByDepartment {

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
        // Expected: {IT=[Alice, Carol, Eve], HR=[Bob, Dave], Finance=[Frank, Grace]}

        Map<String, List<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(x -> x.getDept()));
        System.out.println(collect);

    }
}
