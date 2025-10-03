import java.util.*;
import java.util.stream.Collectors;

class Sale {
    final String region; final String month; final double amount;
    Sale(String region, String month, double amount) { this.region = region; this.month = month; this.amount = amount; }
}

public class Main {
    public static void main(String[] args) {
        List<Sale> sales = List.of(
                new Sale("North", "Jan", 1200),
                new Sale("North", "Jan", 800),
                new Sale("North", "Feb", 1000),
                new Sale("South", "Jan", 1500),
                new Sale("South", "Feb", 700),
                new Sale("East", "Jan", 600)
        );

        Map<String, Double> totals = sales.stream()
                .collect(Collectors.groupingBy(s -> s.region,
                        Collectors.summingDouble(s -> s.amount)));

        System.out.println("Total sales by region:");
        totals.forEach((region, sum) -> System.out.println(region + ": " + sum));

        Map<String, Map<String, Double>> monthlyByRegion = sales.stream()
                .collect(Collectors.groupingBy(s -> s.region,
                        Collectors.groupingBy(s -> s.month,
                                Collectors.summingDouble(s -> s.amount))));

        System.out.println("\nMonthly sales by region:");
        monthlyByRegion.forEach((region, monthMap) -> {
            System.out.println(region + ":");
            monthMap.forEach((m, sum) -> System.out.println("  " + m + ": " + sum));
        });
    }
}
