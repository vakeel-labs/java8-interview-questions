package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;

// Check if any employee earns above 80000 — use anyMatch(e -> e.getSalary() > 80000)
public class Q30_AnyEarnsAbove80k {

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
        // Carol earns 90000 > 80000
        // Expected: true
        boolean b = employees.stream()
                .anyMatch(x -> x.getSalary() > 80000);
        System.out.println(b);
    }
}
