/**
 * <h2>InsertionSort - Implements the insertion sort algorithm.</h2>
 * <p>Performs the insertion sort in place, looking at each item in the array,
 *    and moving it "down" in the array until it is larger than the elements
 *    below it in the array.</p>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */
public class InsertionSort implements SortAlgorithm {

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
    // Not static, so that it can update the counters
    private <E extends Comparable<E>>  void insert(E[] table,
                                                          int nextPos) {

        // Move this element into its correction position in the array
        // by moving it in front of elements that occur before it in the
        // array and that are greater than the element being moved.
        E nextVal = table[nextPos];
        boolean moves = false;                            // true if elements are moved up
        while (nextPos > 0) {
            numberOfComparisons++;

            if (nextVal.compareTo(table[nextPos - 1]) >= 0) {
                break;
            }
            // move this element up in the array to make room
            table[nextPos] = table[nextPos - 1];
            numberOfUpdates++;

            nextPos--;
            moves = true;                                 // element was moved up in the array
        }

        // Insert the element into its correct position.
        if (moves) {
            table[nextPos] = nextVal;
            numberOfUpdates++;
            
        }
    }
}

