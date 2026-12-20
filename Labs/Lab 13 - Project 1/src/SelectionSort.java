/**
 * <h2>SelectionSort - Implements the selection sort algorithm.</p>
 * <p>Sorts an array by finding the smallest element in the array and moving
 *    into the first slot in the array, then performing the next for each
 *    successive slot until the array is sorted.</p>
 * @author Brian Nguyen
 * @version Lab 13, Project 1
 */

public class SelectionSort implements SortAlgorithm {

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
                numberOfComparisons++;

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
                numberOfUpdates += 2;
                
            }
        }
    }
}
