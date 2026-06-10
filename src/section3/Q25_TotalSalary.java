package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;

// Total salary of all employees — use mapToInt(Employee::getSalary).sum()
public class Q25_TotalSalary {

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
        // Expected: 490000
        int sum = employees.stream()
                .mapToInt(Employee::getSalary)
                .sum();
        System.out.println(sum);
    }
}
