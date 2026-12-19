/**
 * <h2>BubbleSort - Implements the bubble sort algorithm.</h2>
 * <p>The bubble sort works by comparing adjacent pair of items in an
 *    array, putting each element into the proper order relative to
 *    the other.  Passes are made through the array until a pass
 *    is made without any exchanges.</p>
 * <p><b>Changes for Lab 13</b> (also marked in the code with ADDED, CHANGED, or FIXED):</p>
 * <ul style="margin-left: 25px;">
 *    <li>ADDED: the counters numberOfComparisons and numberOfUpdates, and the methods that get and reset them</li>
 *    <li>ADDED: the counting itself - one comparison for each call to compareTo, and 2 updates for each swap</li>
 *    <li>FIXED: a compile error - the variable was declared as exchanges, but the code uses madeExchanges</li>
 *    <li>FILLED IN: the author and version, which were placeholders</li>
 * </ul>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */

public class BubbleSort implements SortAlgorithm {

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
     * <p>Sort the array using bubble sort algorithm.</p>
     * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        int pass = 1;
        boolean madeExchanges = false;       // FIXED (Lab 13): this was declared as "exchanges", but the code below uses madeExchanges

        // Make at least one pass through the array
        do {
            madeExchanges = false;           // Set to true when a swap is made

            // After each pass, the "i"-th element from the back of the array
            // is in the correct position.
            for (int i = 0; i < table.length - pass; i++) {

            // Swap elements in the array if out of sequence
            // (counts as 2 updates)
                numberOfComparisons++;               // ADDED (Lab 13): one call to compareTo
                if (table[i].compareTo(table[i + 1]) > 0) {
                    E temp = table[i];
                    table[i] = table[i + 1];
                    table[i + 1] = temp;
                    numberOfUpdates += 2;                 // ADDED (Lab 13): a swap changes two elements
                    madeExchanges = true;    // Need to loop again
                }
            }
            pass++;

        } while (madeExchanges);
    }
}
