package section3;

import model.Employee;

import java.util.*;
import java.util.stream.Collectors;

// Highest salary in each department — use groupingBy(dept, Collectors.maxBy(comparingInt(salary)))
public class Q35_MaxSalaryPerDepartment {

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
        // Expected: {IT=Optional[Carol:90000], HR=Optional[Dave:60000], Finance=Optional[Frank:75000]}


        Map<String, Optional<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept,
                        Collectors.maxBy(Comparator.comparingInt(Employee::getSalary))));
        System.out.println(collect);
    }
}
