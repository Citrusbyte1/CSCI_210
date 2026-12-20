/**
 * <h2>BubbleSort - Implements the bubble sort algorithm.</h2>
 * <p>The bubble sort works by comparing adjacent pair of items in an
 *    array, putting each element into the proper order relative to
 *    the other.  Passes are made through the array until a pass
 *    is made without any exchanges.</p>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */

public class BubbleSort implements SortAlgorithm {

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
     * <p>Sort the array using bubble sort algorithm.</p>
     * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        int pass = 1;
        boolean madeExchanges = false;

        // Make at least one pass through the array
        do {
            madeExchanges = false;           // Set to true when a swap is made

            // After each pass, the "i"-th element from the back of the array
            // is in the correct position.
            for (int i = 0; i < table.length - pass; i++) {

            // Swap elements in the array if out of sequence
            // (counts as 2 updates)
                numberOfComparisons++;

                if (table[i].compareTo(table[i + 1]) > 0) {
                    E temp = table[i];
                    table[i] = table[i + 1];
                    table[i + 1] = temp;
                    numberOfUpdates += 2;
                    
                    madeExchanges = true;    // Need to loop again
                }
            }
            pass++;

        } while (madeExchanges);
    }
}
