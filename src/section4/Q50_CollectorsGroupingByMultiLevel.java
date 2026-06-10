package section4;

import model.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Nested groupBy: group by dept then by salary range — outer groupingBy(dept, inner groupingBy(senior/junior))
public class Q50_CollectorsGroupingByMultiLevel {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 70000),   // junior (NOT > 70000)
                new Employee(2, "Bob", "HR", 50000),   // junior
                new Employee(3, "Carol", "IT", 90000),   // senior
                new Employee(4, "Dave", "HR", 60000),   // junior
                new Employee(5, "Eve", "IT", 80000),   // senior
                new Employee(6, "Frank", "Finance", 75000),   // senior
                new Employee(7, "Grace", "Finance", 65000)    // junior
        );
        // inner classifier: e -> e.getSalary() > 70000 ? "senior" : "junior"
        // Expected:
        //   IT      → {senior=[Carol, Eve],  junior=[Alice]}
        //   HR      → {junior=[Bob, Dave]}
        //   Finance → {senior=[Frank],       junior=[Grace]}

        Map<String, Map<String, List<Employee>>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.groupingBy(e -> e.getSalary() > 70000 ? "senior" : "junior")));
        System.out.println(collect);
    }
}
