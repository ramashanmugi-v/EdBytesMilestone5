# EdBytes Task JVD 04
## Self-checking a Class Without JUnit

### Project Description
This project tests a fictional help-desk ticket queue using plain Java checks without using JUnit.

### Files
1. ticket_queue.java
2. self_check.java
3. README.txt
4. output.txt

### Bug Found

The original next() method used:

tickets.remove(tickets.size() - 1);

This removed the last ticket instead of the first ticket.

The queue was expected to follow FIFO (First In, First Out) order.

### Bug Fixed

Changed the statement to:

tickets.remove(0);

Now the queue serves the first added ticket first.

### Checks Performed

1. A new queue is empty.
2. Size is 1 after one add.
3. First added ticket is served first.
4. Size decreases after next().
5. Adding a sixth ticket to a full queue throws IllegalStateException.
6. Blank ticket throws IllegalArgumentException.
7. next() on an empty queue throws NoSuchElementException.

### How to Compile and Run

Compile:

javac ticket_queue.java self_check.java

Run:

java SelfCheck

### What I Learned

I learned how to write plain Java checks without JUnit, identify a planted bug using a failing check, handle exceptions and generate a pass/fail summary.