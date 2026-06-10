package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;

// Verify no employee has negative salary — use noneMatch(e -> e.getSalary() < 0)
public class Q31_NoNegativeSalary {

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
        // Expected: true

        boolean b = employees.stream()
                .noneMatch(x -> x.getSalary() < 0);
        System.out.println(b);
    }
}
