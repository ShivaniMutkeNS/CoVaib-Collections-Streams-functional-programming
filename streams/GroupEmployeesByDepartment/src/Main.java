import java.util.*;
import java.util.stream.Collectors;

class Employee {
    final String name; final String dept; final double salary;
    Employee(String name, String dept, double salary) { this.name = name; this.dept = dept; this.salary = salary; }
    @Override public String toString() { return String.format("%s - %.0f", name, salary); }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> emps = List.of(
                new Employee("Alice", "Engineering", 120000),
                new Employee("Bob", "Engineering", 90000),
                new Employee("Charlie", "HR", 70000),
                new Employee("Dana", "Sales", 110000),
                new Employee("Evan", "Sales", 85000)
        );

        Map<String, List<Employee>> byDept = emps.stream()
                .collect(Collectors.groupingBy(e -> e.dept));

        byDept.forEach((dept, list) -> {
            System.out.println(dept + ":");
            list.forEach(e -> System.out.println("  " + e));
        });
    }
}
