/**
 * <h2>Shellsort - Implements the Shellsort algorithm.</h2>
 * <p>The Shellsort algorithm uses smaller and smaller internal subarrays
 *    to sort using an insertion sort algorithm.  The initial "gap' is set to
 *    approximately half of the array, so only two elements are being compared
 *    at a time.  The algorithm runs through each pair of elements separated by
 *    the gap.  The gap is then decreased by 2.2 and the process is repeated.
 *    The gap is continually decreased by 2.2 until finally it is 1, meaning
 *    that each the Shellsort effectively performs an insertion sort on the
 *    final iteration, but with many fewer comparisons and exchanges.
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */
public class Shellsort implements SortAlgorithm {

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
     * <p>Sort the table using the Shellsort algorithm.</p>
     * * @param table The array to be sorted
     */
    public <E extends Comparable<E>> void sort(E[] table) {

        // Gap between adjacent elements.
        int gap = (int) (table.length / 2.2);
        
        // For an array of 2 elements, 2 / 2.2 rounds down to 0, so the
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
    // Not static, so that it can update the counters
    private <E extends Comparable<E>> void insert(E[] table,
                                                         int nextPos, int gap) {

        E nextVal = table[nextPos];               // Element to insert.
        boolean moves = false;                    // true if any elements are moved

        // Shift all values > nextVal in subarray down by gap.
        while (nextPos > gap - 1) {
            numberOfComparisons++;
            
            if (nextVal.compareTo(table[nextPos - gap]) >= 0) {
                break;
            }
            table[nextPos] = table[nextPos - gap];     // Shift down.
            numberOfUpdates++;
            
            nextPos -= gap;                            // Check next position in array.
            moves = true;
        }

        // Move this element into its new position if something moved up
        if (moves) {
            table[nextPos] = nextVal;
            numberOfUpdates++;
            
        }
    }
}

