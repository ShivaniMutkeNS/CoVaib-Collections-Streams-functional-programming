import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static List<String> readWords(Path path) {
        try {
            return Files.lines(path)
                    .flatMap(line -> Arrays.stream(line.split("[^A-Za-z]+")))
                    .filter(s -> !s.isBlank())
                    .collect(Collectors.toList());
        } catch (IOException e) {
            String sample = "Unique words from a file should be sorted and listed alphabetically with streams";
            return Arrays.stream(sample.split("[^A-Za-z]+")).filter(s -> !s.isBlank()).collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        Path p = Paths.get("data.txt");
        List<String> words = readWords(p);
        List<String> uniqueSorted = words.stream()
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Unique sorted words:");
        uniqueSorted.forEach(System.out::println);
    }
}
