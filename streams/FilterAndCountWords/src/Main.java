import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    private static List<String> readWords(Path path) {
        try {
            return Files.lines(path)
                    .flatMap(line -> Arrays.stream(line.split("[^A-Za-z]+")))
                    .filter(s -> !s.isBlank())
                    .collect(Collectors.toList());
        } catch (IOException e) {
            // fallback to sample content
            String sample = "This repository contains small, self contained Java console mini projects."
                    + " Streams are powerful for data processing and filtering words beyond length five.";
            return Arrays.stream(sample.split("[^A-Za-z]+"))
                    .filter(s -> !s.isBlank())
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        Path p = Paths.get("data.txt");
        List<String> words = readWords(p);

        Map<String, Long> counts = words.stream()
                .map(String::toLowerCase)
                .filter(w -> w.length() > 5)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Words longer than 5 chars and their counts:");
        counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));

        long total = counts.values().stream().mapToLong(Long::longValue).sum();
        System.out.println("Total filtered words count: " + total);
    }
}
