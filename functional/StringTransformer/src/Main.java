import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Function<String, String> toLower = String::toLowerCase;
        Function<String, String> removeSpaces = s -> s.replaceAll("\\s+", "");
        Function<String, String> capitalize = s -> s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);

        Function<String, String> pipeline = toLower.andThen(removeSpaces).andThen(capitalize);

        String input = "  HeLLo  WoRld  ";
        String output = pipeline.apply(input);
        System.out.println("Input : [" + input + "]");
        System.out.println("Output: [" + output + "]");
    }
}
