import java.util.*;

public class Main {
    // TreeMap to keep keys sorted (by name here)
    private final TreeMap<String, Integer> gradesByName = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public void add(String name, int grade) {
        gradesByName.put(name, grade);
    }

    public double average() {
        if (gradesByName.isEmpty()) return 0.0;
        int sum = gradesByName.values().stream().mapToInt(Integer::intValue).sum();
        return sum / (double) gradesByName.size();
    }

    public Map.Entry<String, Integer> highest() {
        return gradesByName.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
    }

    public Map.Entry<String, Integer> lowest() {
        return gradesByName.entrySet().stream().min(Map.Entry.comparingByValue()).orElse(null);
    }

    public List<Map.Entry<String, Integer>> sortByGradeDesc() {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(gradesByName.entrySet());
        list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        return list;
    }

    public static void main(String[] args) {
        Main calc = new Main();
        calc.add("Alice", 88);
        calc.add("Bob", 72);
        calc.add("Charlie", 95);
        calc.add("Dana", 67);

        System.out.println("-- Sorted by name (TreeMap order) --");
        calc.gradesByName.forEach((k, v) -> System.out.println(k + " -> " + v));

        System.out.printf("\nAverage: %.2f\n", calc.average());
        System.out.println("Highest: " + calc.highest());
        System.out.println("Lowest: " + calc.lowest());

        System.out.println("\n-- Sorted by grade desc --");
        calc.sortByGradeDesc().forEach(System.out::println);
    }
}
