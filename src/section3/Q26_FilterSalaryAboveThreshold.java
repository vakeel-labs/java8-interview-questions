package section3;

import model.Employee;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

// Filter employees earning above threshold and collect their names — use filter + map + collect
public class Q26_FilterSalaryAboveThreshold {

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
        int threshold = 60000;
        // Expected names: [Alice, Carol, Eve, Frank, Grace]

        List<String> collect = employees.stream()
                .filter(e -> e.getSalary() > threshold)
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
