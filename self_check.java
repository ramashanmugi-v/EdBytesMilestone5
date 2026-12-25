import java.util.NoSuchElementException;

class SelfCheck {

    private static int passed = 0;
    private static int failed = 0;

    static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    static void checkThrows(
        String name,
        Class<? extends Throwable> expected,
        Runnable action
    ) {

        try {
            action.run();
            failed++;
            System.out.println("FAIL  " + name + " (no exception)");

        } catch (Throwable thrown) {

            if (expected.isInstance(thrown)) {
                passed++;
                System.out.println("PASS  " + name);
            } else {
                failed++;
                System.out.println("FAIL  " + name);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Self-check for TicketQueue");
        System.out.println();

        // Check 1
        TicketQueue empty = new TicketQueue();
        check("A new queue is empty", empty.isEmpty());

        // Check 2
        TicketQueue one = new TicketQueue();
        one.add("T-101 Printer offline");
        check("Size is 1 after one add", one.size() == 1);

        // Check 3: Serving order
        TicketQueue order = new TicketQueue();

        order.add("T-101");
        order.add("T-102");
        order.add("T-103");

        check("First added ticket is served first",
              order.next().equals("T-101"));

        // Check 4: Size after next()
        TicketQueue sizeQueue = new TicketQueue();

        sizeQueue.add("T-201");
        sizeQueue.add("T-202");

        sizeQueue.next();

        check("Size decreases after next()",
              sizeQueue.size() == 1);

        // Check 5: Full queue
        TicketQueue full = new TicketQueue();

        for (int i = 1; i <= 5; i++) {
            full.add("T-" + i);
        }

        checkThrows(
            "Adding sixth ticket to full queue",
            IllegalStateException.class,
            () -> full.add("T-106")
        );

        // Check 6: Blank ticket
        TicketQueue blank = new TicketQueue();

        checkThrows(
            "Blank ticket is rejected",
            IllegalArgumentException.class,
            () -> blank.add("   ")
        );

        // Check 7: Empty queue
        TicketQueue emptyQueue = new TicketQueue();

        checkThrows(
            "next() on empty queue",
            NoSuchElementException.class,
            () -> emptyQueue.next()
        );

        // Summary
        System.out.println();
        System.out.println(
            passed + " passed, " +
            failed + " failed, " +
            (passed + failed) + " checks in total."
        );

        if (failed > 0) {
            System.exit(1);
        }
    }
}