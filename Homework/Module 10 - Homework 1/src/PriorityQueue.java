import java.util.Queue;                        // specifies the requirements of a queue
import java.util.AbstractQueue;                // fills in missing methods from Queue
import java.util.ArrayList;                    // the underlying data structure
import java.util.Iterator;                     // delegated to ArrayList's iterator
import java.util.Comparator;                   // optional for changing sequencing
import java.util.NoSuchElementException;       // for "remove" exception

/**
 * <h2>Implements a priority queue as described in the lecture.</h2>
 * <p><b>Description:</b> The class uses the descriptions of a heap's insert
 *     and remove methods to mimic the offer and poll methods.  It uses an
 *     underlying data structure of an ArrayList (instead of an array).</p>
 * <p>In this implementation, an optional Comparator is allowed which can change
 *    sequencing of items in the queue in various ways.</p>
 * <p>In this homework, the following methods were completed:</p>
 * <ul style="margin-left: 25px;">
 *   <li>size()</li>
 *   <li>iterator()</li>
 *   <li>swap(int, int)</li>
 *   <li>peek()</li>
 *   <li>remove()</li>
 * </ul>
 * <p>Place your new methods at the bottom of this class</p>
 * @author Brian Nguyen
 * @version Module 10, Homework 10
 */

// AbstractQueue fills in some methods missing from this class, but are required by Queue

public class PriorityQueue<E> extends AbstractQueue<E> implements Queue<E> {

    // Instance variables
    private ArrayList<E> list = null;          // holds the data elements in the queue
    Comparator<E> comparator = null;           // optional comparator to control sequencing

    // Constructors
    /**
     * Creates a new ArrayList with a default capacity and no comparator
     */
    public PriorityQueue() {
        list = new ArrayList<>();
    }

    /**
     * Creates  new ArrayList with a specified capacity and a comparator that will provide
     * a "compare" method to determine the ordering of items on the heap.  If null,
     * use the "natural" ordering of the elements as defined by the "compareTo" method
     * @param capacity the initial capacity for the underlying ArrayList
     * @param comparator the comparator object that provides the "compare" method
     *             to sequence the items in the list (or null if no comparator).
     */
    public PriorityQueue(int capacity, Comparator<E> comparator) {
        list = new ArrayList<>(capacity);
        this.comparator = comparator;
    }

    /**
     * Uses the "insert" algorithm from the heap data structure to add an item into
     * the priority queue so that the item with the highest priority is at the
     * top of a heap (a tree being simulated in an ArrayList).  The item is added to the
     * end of the list, then moves up the heap until it is in the correct position.
     * @param item The item to be inserted
     */
    public boolean offer(E item) {

        list.add(item);                           // add the item to the end of the ArrayList
        int child = list.size() - 1;              // the index of the new item
        int parent = (child - 1) / 2;             // its parent's index

        // Move the item up the heap until it is in the right position
        while (child > 0 && compare(list.get(parent), list.get(child)) > 0) {
            swap(parent, child);                  // move up the tree
            child = parent;                       // do we need to move up one more level?
            parent = (child - 1) / 2;
        }
        return true;
    }

    /* Uses the "remove" algorithm from the heap structure to remove the item at the top
     * of the heap (with the highest priority).  That item is returned, then replaced with
     * the item at the end of the heap.  The algorithm them moves that item "down" the tree
     * until it is in the correct position.
     * @return The highest priority (smallest value) on the heap (or null if empty)
     */
    public E poll() {

        // If the list is empty, return null
        if (isEmpty()) {
            return null;
        }

        E toReturn = list.get(0);                          // The item to be returned

        // If there is only one item in the list, clear the list and return it
        if (list.size() == 1) {
            list.remove(0);
            return toReturn;
        }

        // Move the last item in the list to the top of the heap
        list.set(0, list.remove(list.size() - 1));

        // Swap that item with "the" to either the left or the right child if needed, and
        // continue moving it down the heap until it is in the correct position (everything
        // above it on the heap is smaller, and all of its children are greater).
        int parent = 0;

        while (true) {

            // Calculate the indices of the left and right children of this item
            int leftChild = 2 * parent + 1;
            int rightChild = leftChild + 1;

            // If there is no left child, then this node has no children, so
            // we're done.
            if (leftChild >= list.size()) {
                break;
            }

            // Determine whether the left child or the right child holds the smaller
            // data element
            int smallerChild = leftChild;
            if (rightChild < list.size() && compare(list.get(leftChild),
                list.get(rightChild)) > 0) {
                smallerChild = rightChild;
            }

            // If the data element in the smaller child is greater than the data
            // element in its parent, then we're done.  Otherwise, swap those two
            // elements in the ArrayList and restart the loop, moving one level
            // down on the heap
            if (compare(list.get(parent), list.get(smallerChild)) < 0) {
                break;
            }
            swap(parent, smallerChild);
            parent = smallerChild;

        }

        return toReturn;
    }

    /**
     * Compare two items using either a Comparator object provided by the constructor or
     * the compareTo method of the objects in the ArrayList.
     * @param left the item to be compared on the "left" of compare or compareTo.
     * @param right the item to be compared on the "right" of compare or compareTo.
     * @return a negative number if the "left" item precedes the "right" item, a 0 if
     *         the two items are equal, or a positive number if the "left" item follows
     *         the right item.
     */
    @SuppressWarnings("unchecked")
    private int compare(E left, E right) {

        // If a comparator is defined, then use its "compare" method to order the two items
        if (comparator != null) {
            return comparator.compare(left, right);
        }

        // No comparator provided, so use the "compareTo" method of the object on the left.
        // Typecast to Comparable, which may throw an exception if the left object's class
        // doesn't extend the Comparable interface
        return ((Comparable<E>) left).compareTo(right);
    }

    //****************************** Methods Implemented for Homework **************************/

    /**
     * Tells how many items are in the priority queue. The work is delegated to
     * the underlying ArrayList, since every item in the queue is an element of it.
     * @return the number of items in the queue
     */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Provides an iterator over the items in the queue by delegating to the
     * ArrayList's iterator. The items come out in the order they are stored in
     * the heap, which is NOT necessarily sorted order.
     * @return an iterator over the items in the heap, in heap order
     */
    @Override
    public Iterator<E> iterator() {
        return list.iterator();
    }

    /**
     * Exchanges the items at two positions in the ArrayList. The offer and poll
     * methods use it to move an item up or down the heap.
     * @param first the index of one of the items to exchange
     * @param second the index of the other item to exchange
     */
    private void swap(int first, int second) {
        E temp = list.get(first);
        list.set(first, list.get(second));
        list.set(second, temp);
    }

    /**
     * Looks at the item at the top of the heap (the one with the highest
     * priority) without removing it. The top of the heap is always at index 0.
     * @return the item at the top of the heap, or null if the queue is empty
     */
    @Override
    public E peek() {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /**
     * Removes the item at the top of the heap (the one with the highest
     * priority) and returns it, using the poll method to do the work. Unlike
     * poll, this method reports an empty queue with an exception.
     * @return the item that was at the top of the heap
     * @throws NoSuchElementException if the queue is empty
     */
    @Override
    public E remove() {
        E item = poll();
        if (item == null) {
            throw new NoSuchElementException();
        }
        return item;
    }

}

