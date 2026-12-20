/**
 * <h2>MergeSort.java - Implements the recursive merge sort algorithm.</h2>
 * <p>Use the merge sort which copies subtables (left and right) into new
 *    arrays, sorts then (recursively), then merges them back into a sorted
 *    array.</p>
 * @author Koffman & Wolfgang, updates by Chris Merrill
 * @version Module 13, Demonstration
 */
public class MergeSort {

    private int comparisons = 0;
    private int updates = 0;

    /**
     * <p>Returns the number of comparisons made the last time
     *    the <code>sort</code> method was run.</p>
     * @return The number of comparisons made during the last
     *    call to the sort method.
     */
    public int getComparisons() {
        return comparisons;
    }

    /**
     * <p>Returns the number of comparisons made the last time
     *    the <code>sort</code> method was run.</p>
     * @return The number of comparisons made during the last
     *    call to the sort method.
     */
     public int getUpdates() {
        return updates;
    }

    /**
     * <p>Sort the array using the merge sort algorithm.</p>
     * @param table The array to be sorted
     */

    /**
     * <p>Reset counts (needed to avoid recursive reset</p>
     */
    public void resetCounts() {
        comparisons = updates = 0;
    }

    public <E extends Comparable<E>> void sort(E[] table) {

        // Base case, table of length 0 or 1 is already sorted
        if (table.length <= 1) {
            return;
        }

        // Divide this table into two (almost) equals halves, then sort them
        // and merge them back into this table in sorted order.
        int halfSize = table.length / 2;

        @SuppressWarnings("unchecked")
        E[] leftTable = (E[]) new Comparable[halfSize];
        @SuppressWarnings("unchecked")
        E[] rightTable = (E[]) new Comparable[table.length - halfSize];
        System.arraycopy(table, 0, leftTable, 0, halfSize);
        System.arraycopy(table, halfSize, rightTable, 0,
                                            table.length - halfSize);
        updates += table.length;

        // Sort and then merge the two subtables.
        sort(leftTable);
        sort(rightTable);
        merge(table, leftTable, rightTable);
    }

    /**
     * Merge two sub-tables into the original table.
     */
     private <E extends Comparable<E>> void merge(E[] original,
                                                  E[] left, E[] right) {
        int leftIndex = 0;        // Index into the left subarray.
        int rightIndex = 0;       // Index into the right subarray.
        int origIndex = 0;        // Index into the merging array.

        // While there is data in both the left and right arrays
        while (leftIndex < left.length && rightIndex < right.length) {

            // Determine which is smaller, then add it to the merging array
            comparisons++;
            updates++;
            if (left[leftIndex].compareTo(right[rightIndex]) < 0) {
                original[origIndex++] = left[leftIndex++];
            } else {
                original[origIndex++] = right[rightIndex++];
            }
        }
        // assert: One of the sequences may have more items to copy.
        // Copy remaining elements from left subtable into the output table.
        while (leftIndex < left.length) {
            original[origIndex++] = left[leftIndex++];
            updates++;
        }
        // Copy remaining elements from right subtable into output table.
        while (rightIndex < right.length) {
            original[origIndex++] = right[rightIndex++];
            updates++;
        }
    }
}
