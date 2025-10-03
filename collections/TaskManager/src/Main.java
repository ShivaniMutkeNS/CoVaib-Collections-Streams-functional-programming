import java.util.*;

class Task {
    final String name;
    final int priority; // lower means higher priority

    Task(String name, int priority) { this.name = name; this.priority = priority; }

    @Override
    public String toString() { return String.format("Task{name='%s', priority=%d}", name, priority); }
}

public class Main {
    private final PriorityQueue<Task> queue = new PriorityQueue<>(Comparator.comparingInt(t -> t.priority));

    public void addTask(Task t) { queue.offer(t); }
    public Task nextTask() { return queue.poll(); }
    public int size() { return queue.size(); }

    public static void main(String[] args) {
        Main tm = new Main();
        tm.addTask(new Task("Fix bug", 1));
        tm.addTask(new Task("Write docs", 3));
        tm.addTask(new Task("Refactor", 2));

        System.out.println("-- Processing by priority --");
        while (tm.size() > 0) {
            System.out.println("Next: " + tm.nextTask());
        }
    }
}
