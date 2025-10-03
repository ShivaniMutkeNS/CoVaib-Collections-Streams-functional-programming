import java.util.*;
import java.util.stream.Collectors;

class Employee {
    final String name; final String dept; final double salary;
    Employee(String name, String dept, double salary) { this.name = name; this.dept = dept; this.salary = salary; }
    @Override public String toString() { return String.format("%s (%s) - %.2f", name, dept, salary); }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> emps = List.of(
                new Employee("Alice", "Eng", 120000),
                new Employee("Bob", "Eng", 95000),
                new Employee("Charlie", "HR", 70000),
                new Employee("Dana", "Sales", 110000),
                new Employee("Evan", "Sales", 85000),
                new Employee("Fay", "Eng", 130000)
        );

        int N = 3;
        List<Employee> top = emps.stream()
                .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
                .limit(N)
                .collect(Collectors.toList());

        System.out.println("Top " + N + " salaries:");
        top.forEach(System.out::println);
    }
}
