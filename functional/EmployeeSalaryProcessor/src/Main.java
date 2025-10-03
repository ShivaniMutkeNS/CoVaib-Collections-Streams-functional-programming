import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Employee {
    final String name;
    final String department;
    final double salary;

    Employee(String name, String department, double salary) {
        this.name = name; this.department = department; this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', dept='%s', salary=%.2f}", name, department, salary);
    }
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

        Predicate<Employee> highSalary = e -> e.salary >= 100000;

        List<Employee> result = emps.stream()
                .filter(highSalary)
                .collect(Collectors.toList());

        System.out.println("High salary employees (>= 100000):");
        result.forEach(System.out::println);
    }
}
