import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    static class Rule {
        final Predicate<Integer> when;
        final Function<Integer, String> then;
        Rule(Predicate<Integer> when, Function<Integer, String> then) { this.when = when; this.then = then; }
    }

    static class Engine {
        private final List<Rule> rules = new ArrayList<>();
        public Engine addRule(Predicate<Integer> when, Function<Integer, String> then) { rules.add(new Rule(when, then)); return this; }
        public String apply(int n) {
            for (Rule r : rules) if (r.when.test(n)) return r.then.apply(n);
            return "no_rule";
        }
    }

    public static void main(String[] args) {
        Engine engine = new Engine()
                .addRule(n -> n % 2 == 0, n -> n + " is even")
                .addRule(n -> n % 3 == 0, n -> n + " divisible by 3")
                .addRule(n -> n > 100, n -> n + " is big");

        int[] samples = {1, 2, 3, 6, 101};
        for (int n : samples) {
            System.out.println(n + " -> " + engine.apply(n));
        }
    }
}
