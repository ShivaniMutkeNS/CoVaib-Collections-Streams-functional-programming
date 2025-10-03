import java.util.*;

class Book {
    final String id; // unique
    final String title;
    final String author;
    boolean available = true;

    Book(String id, String title, String author) {
        this.id = id; this.title = title; this.author = author;
    }

    @Override
    public String toString() {
        return String.format("Book{id='%s', title='%s', author='%s', available=%s}", id, title, author, available);
    }
}

public class Main {
    private final Set<String> allBookIds = new HashSet<>();
    private final Map<String, Book> bookMap = new HashMap<>();

    public void addBook(Book b) {
        if (allBookIds.add(b.id)) {
            bookMap.put(b.id, b);
        } else {
            System.out.println("Duplicate book ID: " + b.id);
        }
    }

    public boolean borrow(String id) {
        Book b = bookMap.get(id);
        if (b == null) return false;
        if (b.available) { b.available = false; return true; }
        return false;
    }

    public boolean giveBack(String id) {
        Book b = bookMap.get(id);
        if (b == null) return false;
        if (!b.available) { b.available = true; return true; }
        return false;
    }

    public boolean isAvailable(String id) {
        Book b = bookMap.get(id);
        return b != null && b.available;
    }

    public static void main(String[] args) {
        Main lib = new Main();
        lib.addBook(new Book("B1", "Clean Code", "Robert C. Martin"));
        lib.addBook(new Book("B2", "Effective Java", "Joshua Bloch"));
        lib.addBook(new Book("B3", "Design Patterns", "GoF"));
        lib.addBook(new Book("B1", "Duplicate", "Someone")); // duplicate test

        System.out.println("-- Initial --");
        lib.bookMap.values().forEach(System.out::println);

        System.out.println("\nBorrow B1: " + lib.borrow("B1"));
        System.out.println("Borrow B1 again: " + lib.borrow("B1"));
        System.out.println("Available B1? " + lib.isAvailable("B1"));
        System.out.println("Return B1: " + lib.giveBack("B1"));
        System.out.println("Available B1? " + lib.isAvailable("B1"));
    }
}
