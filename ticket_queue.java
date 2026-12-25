import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

class TicketQueue {

    static final int CAPACITY = 5;

    private final List<String> tickets = new ArrayList<>();

    void add(String ticket) {

        if (ticket == null || ticket.isBlank()) {
            throw new IllegalArgumentException("Ticket text is required");
        }

        if (tickets.size() >= CAPACITY) {
            throw new IllegalStateException("Queue is full");
        }

        tickets.add(ticket);
    }

    String next() {

        if (tickets.isEmpty()) {
            throw new NoSuchElementException("No tickets are waiting");
        }

        return tickets.remove(0);
    }

    int size() {
        return tickets.size();
    }

    boolean isEmpty() {
        return tickets.isEmpty();
    }
}