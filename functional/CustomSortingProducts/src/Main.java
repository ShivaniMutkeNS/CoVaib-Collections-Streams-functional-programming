import java.util.*;

class Product {
    final String name;
    final double price;
    final double rating; // 0..5

    Product(String name, double price, double rating) {
        this.name = name; this.price = price; this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("Product{name='%s', price=%.2f, rating=%.1f}", name, price, rating);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Product> items = new ArrayList<>(List.of(
                new Product("Pen", 1.20, 4.2),
                new Product("Notebook", 2.50, 4.8),
                new Product("Pencil", 0.80, 4.0),
                new Product("Marker", 1.80, 4.5)
        ));

        System.out.println("-- Sort by name --");
        items.sort(Comparator.comparing(p -> p.name.toLowerCase()));
        items.forEach(System.out::println);

        System.out.println("\n-- Sort by price asc --");
        items.sort(Comparator.comparingDouble(p -> p.price));
        items.forEach(System.out::println);

        System.out.println("\n-- Sort by rating desc --");
        items.sort(Comparator.comparingDouble((Product p) -> p.rating).reversed());
        items.forEach(System.out::println);
    }
}
