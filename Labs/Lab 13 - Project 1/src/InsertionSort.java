/**
 * <h2>InsertionSort - Implements the insertion sort algorithm.</h2>
 * <p>Performs the insertion sort in place, looking at each item in the array,
 *    and moving it "down" in the array until it is larger than the elements
 *    below it in the array.</p>
 * <p><b>Changes for Lab 13</b> (also marked in the code with ADDED, CHANGED, or FIXED):</p>
 * <ul style="margin-left: 25px;">
 *    <li>ADDED: the counters numberOfComparisons and numberOfUpdates, and the methods that get and reset them</li>
 *    <li>CHANGED: insert() is no longer static, so that it can update the counters</li>
 *    <li>ADDED: the counting itself - one comparison for each call to compareTo, 1 update for each element moved up, and 1 update for the final placement (only when something moved)</li>
 *    <li>FILLED IN: the author and version, which were placeholders</li>
 * </ul>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */
public class InsertionSort implements SortAlgorithm {

    // ---------- ADDED for Lab 13 (begin): counters, and the methods that get and reset them ----------
    // The counters hold the work done by the sort method. A "comparison" is one
    // call to compareTo(), and an "update" is one change to an element of the array
    // (so a swap is 2 updates).
    private int numberOfComparisons = 0;
    private int numberOfUpdates = 0;

    /**
     * Tells how many comparisons (calls to compareTo) have been made since the count was last reset.
     * @return the number of comparisons
     */
    public int getNumberOfComparisons() {
        return numberOfComparisons;
    }

    /**
     * Tells how many updates (changes to an element of the array) have been made since the count was last reset.
     * @return the number of updates
     */
    public int getNumberOfUpdates() {
        return numberOfUpdates;
    }

    /**
     * Sets the number of comparisons back to 0.
     */
    public void resetNumberOfComparisons() {
        numberOfComparisons = 0;
    }

    /**
     * Sets the number of updates back to 0.
     */
    public void resetNumberOfUpdates() {
        numberOfUpdates = 0;
    }
    // ---------- ADDED for Lab 13 (end) ----------

    /**
     * <p>Sort the table using insertion sort algorithm.</p>
     * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {
        for (int i = 1; i < table.length; i++) {
            insert(table, i);
        }
    }

    /*
     * Insert the element where it belongs
     */
    // CHANGED (Lab 13): no longer static, so that it can update the counters
    private <E extends Comparable<E>>  void insert(E[] table,
                                                          int nextPos) {

        // Move this element into its correction position in the array
        // by moving it in front of elements that occur before it in the
        // array and that are greater than the element being moved.
        E nextVal = table[nextPos];
        boolean moves = false;                            // true if elements are moved up
        while (nextPos > 0) {
            numberOfComparisons++;                        // ADDED (Lab 13): one call to compareTo
            if (nextVal.compareTo(table[nextPos - 1]) >= 0) {
                break;
            }
            // move this element up in the array to make room
            table[nextPos] = table[nextPos - 1];
            numberOfUpdates++;                            // ADDED (Lab 13): one element of the array changed
            nextPos--;
            moves = true;                                 // element was moved up in the array
        }

        // Insert the element into its correct position.
        if (moves) {
            table[nextPos] = nextVal;
            numberOfUpdates++;                            // ADDED (Lab 13): one element of the array changed
        }
    }
}

