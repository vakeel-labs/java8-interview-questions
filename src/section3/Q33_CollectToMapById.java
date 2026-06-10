package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Convert List<Employee> to Map<Integer, Employee> keyed by ID — use Collectors.toMap()
public class Q33_CollectToMapById {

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
        // Expected: {1=Alice, 2=Bob, 3=Carol, 4=Dave, 5=Eve, 6=Frank, 7=Grace}

        Map<Integer, String> collect = employees.stream()
                .collect(Collectors.toMap(Employee::getId, Employee::getName));
        System.out.println(collect);
    }
}
