import java.util.*;

public class Main {
    private final Map<String, Integer> votes = new HashMap<>();

    public void vote(String candidate) {
        votes.merge(candidate, 1, Integer::sum);
    }

    public String winner() {
        return votes.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No votes");
    }

    public void printResults() {
        votes.forEach((c, v) -> System.out.println(c + ": " + v));
    }

    public static void main(String[] args) {
        Main vs = new Main();
        vs.vote("Alice");
        vs.vote("Bob");
        vs.vote("Alice");
        vs.vote("Charlie");
        vs.vote("Alice");

        System.out.println("-- Results --");
        vs.printResults();
        System.out.println("Winner: " + vs.winner());
    }
}
