package section3;

import model.Employee;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Average salary per department — use groupingBy(dept, Collectors.averagingInt(salary))
public class Q24_AverageSalaryByDepartment {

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
        // IT: (70000+90000+80000)/3=80000.0   HR: (50000+60000)/2=55000.0   Finance: (75000+65000)/2=70000.0
        // Expected: {IT=80000.0, HR=55000.0, Finance=70000.0}

        Map<String, Double> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingInt(Employee::getSalary)));
        System.out.println(collect);

    }
}
