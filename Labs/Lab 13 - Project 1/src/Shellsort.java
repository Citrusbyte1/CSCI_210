/**
 * <h2>Shellsort - Implements the Shellsort algorithm.</h2>
 * <p>The Shellsort algorithm uses smaller and smaller internal subarrays
 *    to sort using an insertion sort algorithm.  The initial "gap' is set to
 *    approximately half of the array, so only two elements are being compared
 *    at a time.  The algorithm runs through each pair of elements separated by
 *    the gap.  The gap is then decreased by 2.2 and the process is repeated.
 *    The gap is continually decreased by 2.2 until finally it is 1, meaning
 *    that each the Shellsort effectively performs an insertion sort on the
 *    final iteration, but with many fewer comparisons and exchanges.</p>
 * <p><b>Changes for Lab 13</b> (also marked in the code with ADDED, CHANGED, or FIXED):</p>
 * <ul style="margin-left: 25px;">
 *    <li>ADDED: the counters numberOfComparisons and numberOfUpdates, and the methods that get and reset them</li>
 *    <li>CHANGED: insert() is no longer static, so that it can update the counters</li>
 *    <li>ADDED: the counting itself - one comparison for each call to compareTo, 1 update for each element moved down, and 1 update for the final placement (only when something moved)</li>
 *    <li>ADDED: a guard so that an array of 2 elements is sorted (2 / 2.2 rounds down to a gap of 0, so the loop never ran)</li>
 *    <li>FIXED: the description in this comment was missing its closing &lt;/p&gt;</li>
 *    <li>FILLED IN: the author and version, which were placeholders</li>
 * </ul>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */
public class Shellsort implements SortAlgorithm {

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
     * <p>Sort the table using the Shellsort algorithm.</p>
     * * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        // Gap between adjacent elements.
        int gap = (int) (table.length / 2.2);
        
        // ADDED (Lab 13): for an array of 2 elements, 2 / 2.2 rounds down to 0, so the
        // loop below would never run and the array would be left unsorted
        if (gap == 0 && table.length > 1) {
            gap = 1;
        }

        while (gap > 0) {
            for (int nextPos = gap; nextPos < table.length; nextPos++) {

                // Insert element at this position in the array
                insert(table, nextPos, gap);
            }

            // Reset gap for next pass.
            if (gap == 2) {
                gap = 1;
            } else {
                gap = (int) (gap / 2.2);
            }
        }
    }

    /**
     * Inserts element at position where it belongs in array, shifting
     * other elements down.
     */
    // CHANGED (Lab 13): no longer static, so that it can update the counters
    private <E extends Comparable<E>> void insert(E[] table,
                                                         int nextPos, int gap) {

        E nextVal = table[nextPos];               // Element to insert.
        boolean moves = false;                    // true if any elements are moved

        // Shift all values > nextVal in subarray down by gap.
        while (nextPos > gap - 1) {
            numberOfComparisons++;                         // ADDED (Lab 13): one call to compareTo
            if (nextVal.compareTo(table[nextPos - gap]) >= 0) {
                break;
            }
            table[nextPos] = table[nextPos - gap];     // Shift down.
            numberOfUpdates++;                             // ADDED (Lab 13): one element of the array changed
            nextPos -= gap;                            // Check next position in array.
            moves = true;
        }

        // Move this element into its new position if something moved up
        if (moves) {
            table[nextPos] = nextVal;
            numberOfUpdates++;                             // ADDED (Lab 13): one element of the array changed
        }
    }
}

