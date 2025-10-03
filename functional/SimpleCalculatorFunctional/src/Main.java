import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        BiFunction<Double, Double, Double> add = (a, b) -> a + b;
        BiFunction<Double, Double, Double> sub = (a, b) -> a - b;
        BiFunction<Double, Double, Double> mul = (a, b) -> a * b;
        BiFunction<Double, Double, Double> div = (a, b) -> b == 0 ? Double.NaN : a / b;

        double a = 12, b = 3;
        System.out.println("Add: " + add.apply(a, b));
        System.out.println("Sub: " + sub.apply(a, b));
        System.out.println("Mul: " + mul.apply(a, b));
        System.out.println("Div: " + div.apply(a, b));
    }
}
