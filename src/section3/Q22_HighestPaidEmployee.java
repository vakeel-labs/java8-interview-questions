package section3;

import model.Employee;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

// Find highest paid employee — use max(Comparator.comparingInt(Employee::getSalary))
public class Q22_HighestPaidEmployee {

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
        // Expected: Carol : 90000

        Optional<Employee> max = employees.stream()
                .max(Comparator.comparingInt(Employee::getSalary));
        System.out.println(max);
    }
}
