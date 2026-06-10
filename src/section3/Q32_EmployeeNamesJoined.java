package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Join all employee names into a comma-separated string — use map(getName) + Collectors.joining(", ")
public class Q32_EmployeeNamesJoined {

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
        // Expected: "Alice, Bob, Carol, Dave, Eve, Frank, Grace"
        String collect = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(", "));
        System.out.println(collect);
    }
}
