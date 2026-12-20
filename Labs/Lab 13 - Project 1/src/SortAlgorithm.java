/**
 * <p>Interface to define sort algorithms.</p>
 * @author Paul Wolfgang
 * @version Lab 13, Project 1
 */

public interface SortAlgorithm {

    /** Sort an array of Comparable objects
     * @param <E> the type to be sorted, must implement Comparable&lt;E&gt;
     * @param table The array of items to sort
     */
    <E extends Comparable<E>>  void sort(E[] table);


    /** Tells how many calls to compareTo have been made since the last reset.
     * @return the number of comparisons
     */
    int getNumberOfComparisons();

    /** Tells how many changes to an element of the array have been made since the last reset.
     * @return the number of updates
     */
    int getNumberOfUpdates();

    // Resets the number of comparisons.
    void resetNumberOfComparisons();

    // Resets the number of updates.
    void resetNumberOfUpdates();
}
