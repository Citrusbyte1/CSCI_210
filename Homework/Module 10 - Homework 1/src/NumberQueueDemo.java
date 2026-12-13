import java.util.Iterator;
import java.util.Random;

/**
 * <h2>NumberQueueDemo.java - Puts random numbers into a PriorityQueue and takes them out in order.</h2>
 *
 * <p><b>Problem Statement:</b> Show that a PriorityQueue of Integers (using the
 *    default, natural ordering) stores its items in heap order, but hands them
 *    back in ascending order.</p>
 *
 * <p><b>Algorithm:</b></p>
 * <ol>
 *   <li>Create a PriorityQueue of Integers with the default ordering.</li>
 *   <li>Add 20 random integers between 1 and 100, inclusive.</li>
 *   <li>Display the size of the queue, then use its iterator to display the
 *       items in heap order, which isn't necessarily sorted.</li>
 *   <li>Repeatedly call remove() and display each item. They come out in
 *       ascending order.</li>
 * </ol>
 *
 * @author Brian Nguyen
 * @version Module 10, Homework 10, Project 1
 */
public class NumberQueueDemo {

    public static void main(String[] args) {

        // Step 1: a priority queue of Integers, using the default (natural) ordering
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // Step 2: add 20 random integers from 1 to 100 (add() calls the queue's offer method)
        // ADAPTED from MergeLists.java (populate method): the same
        // "random.nextInt(range) + lowest" idiom, here giving 1 - 100
        Random random = new Random();
        for (int i = 0; i < 20; i++) {
            queue.add(random.nextInt(100) + 1);
        }

        // Step 3: display the size, then the items in the order they're stored in the heap
        IO.println("The queue holds " + queue.size() + " numbers.");
        IO.println();
        IO.println("In heap order (the order the iterator returns them, not sorted):");
        Iterator<Integer> iterator = queue.iterator();
        while (iterator.hasNext()) {
            IO.print(iterator.next() + " ");
        }
        IO.println();
        IO.println();

        // Step 4: repeatedly remove the item at the top of the heap. The smallest
        // number is always at the top, so they come out in ascending order.
        IO.println("Removed one at a time (ascending order):");
        while (!queue.isEmpty()) {
            IO.print(queue.remove() + " ");
        }
        IO.println();
    }
}
