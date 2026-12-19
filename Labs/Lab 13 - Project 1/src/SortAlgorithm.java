/**
 * <p>Interface to define sort algorithms.</p>
 * <p><b>Changes for Lab 13</b> (also marked in the code with ADDED or FIXED):</p>
 * <ul style="margin-left: 25px;">
 *    <li>ADDED: the four methods that get and reset the counts of comparisons and updates</li>
 *    <li>FIXED: the comment on sort() was missing the @ in front of its param tags, and the
 *        generic type in it was not escaped</li>
 * </ul>
 * @author Paul Wolfgang, with changes by Brian Nguyen
 * @version Lab 13, Project 1
 */
public interface SortAlgorithm {

    // FIXED (Lab 13): the two param tags in this comment were missing their @, and Comparable<E> was not escaped
    /** Sort an array of Comparable objects
     * @param <E> the type to be sorted, must implement Comparable&lt;E&gt;
     * @param table The array of items to sort
     */
    <E extends Comparable<E>>  void sort(E[] table);

    // ---------- ADDED for Lab 13 (begin): counting the work done by a sort ----------

    /** Tells how many comparisons (calls to compareTo) have been made since the count was last reset.
     * @return the number of comparisons
     */
    int getNumberOfComparisons();

    /** Tells how many updates (changes to an element of the array) have been made since the count was last reset.
     * @return the number of updates
     */
    int getNumberOfUpdates();

    /** Sets the number of comparisons back to 0. */
    void resetNumberOfComparisons();

    /** Sets the number of updates back to 0. */
    void resetNumberOfUpdates();

    // ---------- ADDED for Lab 13 (end) ----------
}
