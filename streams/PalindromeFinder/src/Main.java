import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static boolean isPalindrome(String s) {
        String t = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return new StringBuilder(t).reverse().toString().equals(t) && !t.isEmpty();
    }

    public static void main(String[] args) {
        List<String> data = List.of("madam", "hello", "racecar", "Was it a car or a cat I saw", "Java");

        List<String> palindromes = data.stream()
                .filter(Main::isPalindrome)
                .collect(Collectors.toList());

        System.out.println("Palindromes:");
        palindromes.forEach(System.out::println);
    }
}
