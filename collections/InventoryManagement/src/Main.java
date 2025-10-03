import java.util.*;

class Product {
    final String id;
    String name;
    int stock;
    double price;

    Product(String id, String name, int stock, double price) {
        this.id = id; this.name = name; this.stock = stock; this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Product{id='%s', name='%s', stock=%d, price=%.2f}", id, name, stock, price);
    }
}

public class Main {
    private final List<Product> products = new ArrayList<>();
    private final Map<String, Product> byId = new HashMap<>();

    public void add(Product p) {
        if (byId.containsKey(p.id)) { System.out.println("Duplicate id: " + p.id); return; }
        products.add(p); byId.put(p.id, p);
    }

    public void remove(String id) {
        Product p = byId.remove(id);
        if (p != null) { products.remove(p); System.out.println("Removed: " + id);} else { System.out.println("Not found: " + id);}    }

    public void update(String id, String name, Integer stock, Double price) {
        Product p = byId.get(id);
        if (p == null) { System.out.println("Not found: " + id); return; }
        if (name != null) p.name = name;
        if (stock != null) p.stock = stock;
        if (price != null) p.price = price;
    }

    public List<Product> lowStock(int threshold) {
        List<Product> low = new ArrayList<>();
        for (Product p : products) if (p.stock <= threshold) low.add(p);
        return low;
    }

    public static void main(String[] args) {
        Main inv = new Main();
        inv.add(new Product("P1", "Pen", 100, 1.20));
        inv.add(new Product("P2", "Notebook", 8, 2.50));
        inv.add(new Product("P3", "Marker", 3, 1.80));

        System.out.println("-- All products --");
        inv.products.forEach(System.out::println);

        System.out.println("\n-- Low stock (<= 5) --");
        inv.lowStock(5).forEach(System.out::println);

        System.out.println("\n-- Update P2 stock to 20 --");
        inv.update("P2", null, 20, null);
        inv.products.forEach(System.out::println);

        System.out.println("\n-- Remove P3 --");
        inv.remove("P3");
        inv.products.forEach(System.out::println);
    }
}
