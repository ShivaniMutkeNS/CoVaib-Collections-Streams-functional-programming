import java.util.*;

public class Main {
    private final Map<String, Set<String>> friends = new HashMap<>();

    public void addUser(String user) {
        friends.putIfAbsent(user, new HashSet<>());
    }

    public void addFriend(String user, String friend) {
        addUser(user); addUser(friend);
        friends.get(user).add(friend);
        friends.get(friend).add(user);
    }

    public void removeFriend(String user, String friend) {
        Optional.ofNullable(friends.get(user)).ifPresent(set -> set.remove(friend));
        Optional.ofNullable(friends.get(friend)).ifPresent(set -> set.remove(user));
    }

    public Set<String> mutualFriends(String a, String b) {
        Set<String> fa = friends.getOrDefault(a, Collections.emptySet());
        Set<String> fb = friends.getOrDefault(b, Collections.emptySet());
        Set<String> res = new HashSet<>(fa);
        res.retainAll(fb);
        return res;
    }

    public void printNetwork() {
        friends.forEach((u, fs) -> System.out.println(u + " -> " + fs));
    }

    public static void main(String[] args) {
        Main sn = new Main();
        sn.addFriend("Alice", "Bob");
        sn.addFriend("Alice", "Charlie");
        sn.addFriend("Bob", "Dana");

        System.out.println("-- Network --");
        sn.printNetwork();

        System.out.println("\nMutual(Alice, Bob): " + sn.mutualFriends("Alice", "Bob"));
        System.out.println("Remove friendship Alice-Charlie");
        sn.removeFriend("Alice", "Charlie");
        sn.printNetwork();
    }
}
