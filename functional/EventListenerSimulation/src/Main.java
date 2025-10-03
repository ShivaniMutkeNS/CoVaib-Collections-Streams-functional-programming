import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    static class EventBus {
        private final List<Consumer<String>> listeners = new ArrayList<>();
        public void subscribe(Consumer<String> listener) { listeners.add(listener); }
        public void publish(String message) { listeners.forEach(l -> l.accept(message)); }
    }

    public static void main(String[] args) {
        EventBus bus = new EventBus();

        Consumer<String> logger = msg -> System.out.println("LOG: " + msg);
        Consumer<String> auditor = msg -> System.out.println("AUDIT: " + msg.toUpperCase());

        bus.subscribe(logger);
        bus.subscribe(auditor);

        bus.publish("user_signed_in: alice");
        bus.publish("file_uploaded: report.pdf");
    }
}
