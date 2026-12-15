import java.util.Iterator;
import java.util.Random;

/**
 * <h2>NumberQueueDemo.java - Puts random numbers into a PriorityQueue and takes them out in order.</h2>
 *
 * <p><b>Problem Statement:</b> Show that a PriorityQueue of Integers stores its
 *    items in heap order, and returns them in ascending order.</p>
 *
 * <p><b>Algorithm:</b></p>
 * <ol>
 *   <li>Create a PriorityQueue of Integers with the default ordering.</li>
 *   <li>Add 20 random integers between 1 and 100, inclusive.</li>
 *   <li>Display the size of the queue, then use its iterator to display the
 *       items in heap order.</li>
 *   <li>Repeatedly call remove() and display each item, in ascending order.</li>
 * </ol>
 *
 * @author Brian Nguyen
 * @version Module 10, Homework 1
 */
public class NumberQueueDemo {

    public static void main(String[] args) {

        // Priority queue of Integers, with default ordering
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // Add 20 random integers from 1 to 100
        Random random = new Random();
        for (int i = 0; i < 20; i++) {
            queue.add(random.nextInt(100) + 1);
        }

        // Display the size and items in the order they're stored
        IO.println("The queue holds " + queue.size() + " numbers.");
        IO.println();
        IO.println("In heap order (UNsorted):");
        Iterator<Integer> iterator = queue.iterator();
        while (iterator.hasNext()) {
            IO.print(iterator.next() + " ");
        }
        IO.println();
        IO.println();

        // Repeatedly remove the item at the top of the heap. The smallest
        // number is always at the top, it becomes ascending order.
        IO.println("Removed one at a time (ascending order):");
        while (!queue.isEmpty()) {
            IO.print(queue.remove() + " ");
        }
        IO.println();
    }
}
