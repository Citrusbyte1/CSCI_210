/**
 * <h2>SelectionSort - Implements the selection sort algorithm.</h2>
 * <p>Sorts an array by finding the smallest element in the array and moving
 *    into the first slot in the array, then performing the next for each
 *    successive slot until the array is sorted.</p>
 * <p><b>Changes for Lab 13</b> (also marked in the code with ADDED, CHANGED, or FIXED):</p>
 * <ul style="margin-left: 25px;">
 *    <li>ADDED: the counters numberOfComparisons and numberOfUpdates, and the methods that get and reset them</li>
 *    <li>ADDED: the counting itself - one comparison for each call to compareTo, and 2 updates for each swap</li>
 *    <li>FIXED: the heading of this comment was closed with &lt;/p&gt; instead of &lt;/h2&gt;</li>
 *    <li>FILLED IN: the author and version, which were placeholders</li>
 * </ul>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */

public class SelectionSort implements SortAlgorithm {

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
     * <p>Sort the array using selection sort algorithm.</p>
     * @param table The array to be sorted (must implement Comparable<E>)
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        int size = table.length;

        for (int fill = 0; fill < size - 1; fill++) {

            // Find the smallest element in the array starting
            // at index "fill", then swap with that element
            int posMin = fill;
            for (int next = fill + 1; next < size; next++) {
                numberOfComparisons++;                  // ADDED (Lab 13): one call to compareTo
                if (table[next].compareTo(table[posMin]) < 0) {
                    posMin = next;
                }
            }

            // Swap table[fill] and table[posMin], if different
            // (counts as 2 updates)
            if (fill != posMin) {
                E temp = table[posMin];
                table[posMin] = table[fill];
                table[fill] = temp;
                numberOfUpdates += 2;                    // ADDED (Lab 13): a swap changes two elements
            }
        }
    }
}
