/**
 * <h2>ShakerSort - Implements the shaker sort algorithm.</h2>
 * <p>The shaker sort alternates the direction of each pass through the array. Each pass can
 *    skip the elements already in their final positions, so the sort works toward the middle
 *    from both ends.</p>
 * @author Brian Nguyen
 * @version Lab 13, Project 2
 */
public class ShakerSort implements SortAlgorithm {

    // The counters hold the work done by the sort method. A comparison is one
    // call to compareTo(), and an update is one change to an element of the array
    private int numberOfComparisons = 0;
    private int numberOfUpdates = 0;

    /**
     * Tells how many calls to compareTo have been made since the last reset.
     * @return the number of comparisons
     */
    public int getNumberOfComparisons() {

        return numberOfComparisons;
    }

    /**
     * Tells how many changes to an element of the array have been made since the last reset.
     * @return the number of updates
     */
    public int getNumberOfUpdates() {

        return numberOfUpdates;
    }

    //Sets the number of comparisons back to 0.
    public void resetNumberOfComparisons() {

        numberOfComparisons = 0;
    }

    // Sets the number of updates back to 0.
    public void resetNumberOfUpdates() {

        numberOfUpdates = 0;
    }


    /**
     * <p>Sort the array using the shaker sort algorithm.</p>
     * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        int first = 0;                       // the first pair examined by a pass
        int last = table.length - 2;         // the last pair examined starts at this index
        boolean madeExchanges = true;        // set to true when a swap is made

        // Keep going until the two ends meet or until a pass makes no exchanges
        while (madeExchanges && first <= last) {

            // Pass from the front to the back
            madeExchanges = false;

            for (int i = first; i <= last; i++) {

                numberOfComparisons++;

                if (table[i].compareTo(table[i + 1]) > 0) {

                    swap(table, i);

                    madeExchanges = true;
                }
            }

            // Makes the element at the back go to the correct spot
            last--;

            // If nothing was exchanged on the way up, the array is already in order
            if (!madeExchanges) {

                break;
            }

            // Pass from the back to the front
            madeExchanges = false;

            for (int i = last; i >= first; i--) {

                numberOfComparisons++;

                if (table[i].compareTo(table[i + 1]) > 0) {

                    swap(table, i);

                    madeExchanges = true;
                }
            }
            // Makes the element at the front go to the correct spot
            first++;                         
        }
    }

    // Swaps table[i] and table[i + 1]
    private <E extends Comparable<E>> void swap(E[] table, int i) {

        E temp = table[i];

        table[i] = table[i + 1];

        table[i + 1] = temp;

        numberOfUpdates += 2;
    }
}
