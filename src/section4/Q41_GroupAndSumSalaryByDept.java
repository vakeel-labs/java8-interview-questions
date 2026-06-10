package section4;

import model.Employee;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

// Total salary per department — use groupingBy(dept, Collectors.summingInt(salary))
public class Q41_GroupAndSumSalaryByDept {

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
        // IT: 70000+90000+80000=240000   HR: 50000+60000=110000   Finance: 75000+65000=140000
        // Expected: {IT=240000, HR=110000, Finance=140000}

        Map<String, IntSummaryStatistics> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.summarizingInt(Employee::getSalary)));
        System.out.println(collect);
    }
}
