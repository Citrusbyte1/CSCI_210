import java.util.Iterator;
import java.util.StringTokenizer;

/**
 * <h2>WordQueueDemo.java - Sorts the words of a song in reverse order using a PriorityQueue.</h2>
 *
 * <p><b>Problem Statement:</b> Use a PriorityQueue of Strings, configured for reverse
 *    lexicographic order, to put the words of a song in descending order.</p>
 *
 * <p><b>Algorithm:</b></p>
 * <ol>
 *   <li>Create a PriorityQueue of Strings which uses a ReverseStringComparator.</li>
 *   <li>Split the first 20 words of the song into separate words and add
 *       each one to the queue.</li>
 *   <li>Display the size of the queue, then use the iterator to display the
 *       words in heap order.</li>
 *   <li>Repeatedly call remove() and display each word. They come out in
 *       descending lexicographic order.</li>
 * </ol>
 *
 * @author Brian Nguyen
 * @version Module 10, Homework 2
 */
public class WordQueueDemo {

    public static void main(String[] args) {

        // Queue of Strings, 20 is the starting capacity of the underlying list,
        // and the comparator reverses the order.
        PriorityQueue<String> queue = new PriorityQueue<>(20, new ReverseStringComparator());

        // The first 20 words are written in lowercase so that capital letters
        // don't sort ahead of every lowercase letter
        String song = "twinkle twinkle little star how i wonder what you are "
                    + "up above the world so high like a diamond in";

        // Split the song into words and add each word to the queue
        StringTokenizer words = new StringTokenizer(song);
        while (words.hasMoreTokens()) {
            queue.add(words.nextToken());
        }

        // Display the size then the words in the order they're stored
        IO.println("The queue holds " + queue.size() + " words.");
        IO.println();
        IO.println("In heap order (Unsorted):");
        Iterator<String> iterator = queue.iterator();
        while (iterator.hasNext()) {
            IO.print(iterator.next() + " ");
        }
        IO.println();
        IO.println();

        // Repeatedly remove the word at the top of the heap. The LAST word
        // is the highest priority, so they come out in descending order.
        IO.println("Removed one at a time (descending  order):");
        while (!queue.isEmpty()) {
            IO.print(queue.remove() + " ");
        }
        IO.println();
    }
}
