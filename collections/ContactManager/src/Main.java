import java.util.*;

class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("Contact{name='%s', phone='%s', email='%s'}", name, phone, email);
    }
}

public class Main {
    // Using ArrayList to keep insertion order and easy sorting
    private final List<Contact> contacts = new ArrayList<>();
    // For quick lookup by name
    private final Map<String, Contact> byName = new HashMap<>();

    public void add(Contact c) {
        if (byName.containsKey(c.name)) {
            System.out.println("Contact with name already exists: " + c.name);
            return;
        }
        contacts.add(c);
        byName.put(c.name, c);
    }

    public void remove(String name) {
        Contact c = byName.remove(name);
        if (c != null) {
            contacts.remove(c);
            System.out.println("Removed: " + name);
        } else {
            System.out.println("No contact found with name: " + name);
        }
    }

    public Contact search(String name) {
        return byName.get(name);
    }

    public List<Contact> sortByName() {
        List<Contact> copy = new ArrayList<>(contacts);
        copy.sort(Comparator.comparing(ct -> ct.name.toLowerCase()));
        return copy;
    }

    public List<Contact> sortByEmail() {
        List<Contact> copy = new ArrayList<>(contacts);
        copy.sort(Comparator.comparing(ct -> ct.email.toLowerCase()));
        return copy;
    }

    public static void main(String[] args) {
        Main manager = new Main();
        manager.add(new Contact("Alice", "111-222", "alice@example.com"));
        manager.add(new Contact("Bob", "333-444", "bob@example.com"));
        manager.add(new Contact("Charlie", "555-666", "charlie@work.com"));

        System.out.println("-- All Contacts (insertion order) --");
        manager.contacts.forEach(System.out::println);

        System.out.println("\n-- Search Bob --");
        System.out.println(manager.search("Bob"));

        System.out.println("\n-- Sort by name --");
        manager.sortByName().forEach(System.out::println);

        System.out.println("\n-- Sort by email --");
        manager.sortByEmail().forEach(System.out::println);

        System.out.println("\n-- Remove Alice --");
        manager.remove("Alice");
        manager.contacts.forEach(System.out::println);
    }
}
