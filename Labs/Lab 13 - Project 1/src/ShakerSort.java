/**
 * <h2>ShakerSort - Implements the shaker (cocktail shaker) sort algorithm.</h2>
 * <p>The shaker sort is a slight change to the bubble sort. It alternates the direction of each
 *    pass through the array: one pass goes from the front to the back, carrying the largest
 *    remaining element to its correct position at the back, then the next goes from the back to the
 *    front, carrying the smallest remaining element to its correct position at the front. Each
 *    pass can skip the elements already in their final positions, so the sort works toward the
 *    middle from both ends. It stops when the two ends meet, or as soon as a pass makes no
 *    exchanges.</p>
 * <p><b>New class for Lab 13, Project 2:</b> nothing in this file came from the given files.</p>
 * @author Brian Nguyen
 * @version Lab 13, Project 2
 */
public class ShakerSort implements SortAlgorithm {

    // Counts of the work done by the sort method. A "comparison" is one call to compareTo(),
    // and an "update" is one change to an element of the array (so a swap is 2 updates).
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

    /**
     * <p>Sort the array using the shaker sort algorithm.</p>
     * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        int first = 0;                       // the first pair examined by a pass starts at this index
        int last = table.length - 2;         // the last pair examined starts at this index (it is compared with last + 1)
        boolean madeExchanges = true;        // set to true when a swap is made

        // Keep going until the two ends meet, or until a pass makes no exchanges
        while (madeExchanges && first <= last) {

            // Pass from the front to the back: the largest remaining element ends up at last + 1
            madeExchanges = false;
            for (int i = first; i <= last; i++) {
                numberOfComparisons++;
                if (table[i].compareTo(table[i + 1]) > 0) {
                    swap(table, i);
                    madeExchanges = true;
                }
            }
            last--;                          // the element at the back is now in its correct spot

            // If nothing was exchanged on the way up, the array is already in order
            if (!madeExchanges) {
                break;
            }

            // Pass from the back to the front: the smallest remaining element ends up at first
            madeExchanges = false;
            for (int i = last; i >= first; i--) {
                numberOfComparisons++;
                if (table[i].compareTo(table[i + 1]) > 0) {
                    swap(table, i);
                    madeExchanges = true;
                }
            }
            first++;                         // the element at the front is now in its correct spot
        }
    }

    // Swaps table[i] and table[i + 1] (counts as 2 updates)
    private <E extends Comparable<E>> void swap(E[] table, int i) {
        E temp = table[i];
        table[i] = table[i + 1];
        table[i + 1] = temp;
        numberOfUpdates += 2;
    }
}
