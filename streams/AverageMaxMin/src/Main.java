import java.util.*;

class Employee {
    final String name; final int age; final double salary;
    Employee(String name, int age, double salary) { this.name = name; this.age = age; this.salary = salary; }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> emps = List.of(
                new Employee("Alice", 30, 120000),
                new Employee("Bob", 28, 90000),
                new Employee("Charlie", 40, 150000),
                new Employee("Dana", 35, 110000)
        );

        double avgAge = emps.stream().mapToInt(e -> e.age).average().orElse(0);
        double maxSalary = emps.stream().mapToDouble(e -> e.salary).max().orElse(0);
        double minSalary = emps.stream().mapToDouble(e -> e.salary).min().orElse(0);

        System.out.printf("Average age: %.2f\n", avgAge);
        System.out.printf("Max salary: %.2f\n", maxSalary);
        System.out.printf("Min salary: %.2f\n", minSalary);
    }
}
