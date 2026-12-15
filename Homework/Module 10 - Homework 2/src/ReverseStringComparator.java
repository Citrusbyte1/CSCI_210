import java.util.Comparator;

/**
 * <h2>ReverseStringComparator.java - Orders Strings in reverse lexicographic order.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   Gives a PriorityQueue of Strings a different orders: the last String alphabetically
 *   has the highest priority, so it is the first one removed.</p>
 * @author Brian Nguyen
 * @version Module 10, Homework 2
 */
public class ReverseStringComparator implements Comparator<String> {

    /**
     * Compares two Strings, putting it in reverse lexicographic order.
     * This is the comparison with the two Strings swapped.
     * @param first the first String to compare
     * @param second the second String to compare
     * @return a negative number if first should come before second,
     *         0 if they are equal, or a positive number if first
     *         comes after the second.
     */
    @Override
    public int compare(String first, String second) {
        return second.compareTo(first);
    }
}
