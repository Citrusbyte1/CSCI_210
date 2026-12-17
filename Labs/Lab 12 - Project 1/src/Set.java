import java.util.Collection;
import java.util.Iterator;

/**
 * <h2>Set.java - Set class</h2>
 * <p><b>Description:</b>  This set implements the add, contains, union, and intersection
 *    methods, implementing the Set template by using a singly-linked list.  It also
 *    implements the size, minus, equals, containsAll, and addAll methods.</p>
 * <p><b>Instance variables:</b></p>
 * <ul style="margin-left: 25px;">
 *    <li>head - the front of the LinkedList</li>
 * </ul>
 * <p><b>Inner class:</b></p>
 * <ul style="margin-left: 25px;">
 *    <li>Node&lt;E&gt;</li>
 * </ul>
 * @author Chris Merrill, with changes by Brian Nguyen
 * @version Lab 12, Projects 1 and 2
 */
public class Set<E> {

    // Instance variable
    private Node<E> head;

    /**
     * Constructor just creates an empty list
     */
    public Set() {
        head = null;
    }

    /**
     * Add a new item to the set.  If the item is already in the set, false
     * is returned, otherwise true is returned.
     * @param newItem the item to be added to the set
     */
    public boolean add(E newItem) {
        if (!contains(newItem)) {
            head = new Node<>(newItem, head);
            return true;
        }
        return false;
    }

    /**
     * Returns true if an object is in list
     * @param obj the item to be searched for in the list
     * @return true if the item is already in the list, false otherwise
     */
    public boolean contains(Object obj) {
        Node<E> position = head;
        E itemAtPosition;
        while (position != null) {
            itemAtPosition = position.data;
            if (itemAtPosition.equals(obj))
                return true;
            position = position.link;
        }
        return false; // not found
    }

    /**
     * Returns the intersection of this set with the set passed as a parameter
     * Note: an item is in the intersection of sets A and B if and only if it is
     * in both sets A and B
     * @param paramSet the set to be intersected to the calling set
     * @return a new set which is the intersection of the calling set with the
     *         parameter set.
     */
    public Set<E> intersection(Set<E> paramSet)  {

        // Create a new set
        Set<E> intersectionSet = new Set<>();
        Node<E> position = head;

        // Add an element into the new set only if it is in both this set and
        // in the paramSet.
        while (position != null) {
            if (paramSet.contains(position.data))
                intersectionSet.add(position.data);
            position = position.link;
        }
        return intersectionSet;
    }

    /**
     * Returns the union of this set with the set passed as a parameter
     * Note: an item is in the union of sets A and B iff it is in set A, in
     * set B, or in both sets A and B
     * @param paramSet the second set to be combined with the calling set
     * @return the union of the calling set with the parameter set
     */
    public Set<E> union(Set<E> paramSet) {

        // Create a new set
        Set<E> unionSet = new Set<>();
        Node<E> position = head;

        // Add the contents of this set into the new set
        while (position != null) {
            unionSet.add(position.data);
            position = position.link;
        }

        // Add the elements of the "paramSet", avoid duplicates
        position = paramSet.head;
        while (position != null) {
            unionSet.add(position.data);
            position = position.link;
        }
        return unionSet;
    }

    /**
     * toString returns a list of the elements in the set
     * @return a String with the elements in the set (uses toString)
     */
    public String toString() {

        // Traverse the list adding the contents of each
        // node to a String
        StringBuilder returnString = new StringBuilder();

        Node<E> position = head;
        while (position != null) {
            returnString.append(position.data.toString()).append(" ");
            position = position.link;
        }
        return returnString.toString();
    }

    /* *********************** Add your new methods below this line *************************/

    /**
     * Counts the elements in the set. The set doesn't keep a count, so the
     * list is traversed, counting each node.
     * @return the number of elements in the calling set
     */
    public int size() {
        int count = 0;
        Node<E> position = head;
        while (position != null) {
            count++;
            position = position.link;
        }
        return count;
    }

    /**
     * Returns the difference of this set and the set passed as a parameter
     * (written A - B). An item is in the difference if and only if it is in
     * this set, but not in the parameter set. Neither of the original sets is
     * changed.
     * @param otherSet the set whose elements are to be left out
     * @return a new set containing every element of the calling set which is
     *         not also in otherSet
     */
    public Set<E> minus(Set<E> otherSet) {

        // Create a new set to hold the result
        Set<E> difference = new Set<>();

        // Same traversal as the intersection and union methods above: add an
        // element of this set to the new set only if it is NOT in otherSet
        Node<E> position = head;
        while (position != null) {
            if (!otherSet.contains(position.data)) {
                difference.add(position.data);
            }
            position = position.link;
        }
        return difference;
    }

    /**
     * Tells whether two sets contain exactly the same elements, whatever
     * order they are stored in. Note: this is NOT the equals(Object) method
     * inherited from Object (it takes a Set, not an Object, so it overloads
     * that method instead of overriding it).
     * @param otherSet the set to compare with the calling set
     * @return true if the two sets have exactly the same elements
     */
    public boolean equals(Set<E> otherSet) {

        // Sets of different sizes can't have the same elements
        if (otherSet == null || size() != otherSet.size()) {
            return false;
        }

        // The sizes match, so if every element of this set is also in the other
        // set, then the two sets must have exactly the same elements
        Node<E> position = head;
        while (position != null) {
            if (!otherSet.contains(position.data)) {
                return false;
            }
            position = position.link;
        }
        return true;
    }

    /**
     * Tells whether every element of a collection is also in this set (that is,
     * whether the collection is a subset of this set).
     * @param coll the collection whose elements are to be checked
     * @return true if every element of coll is in the calling set, false as
     *         soon as one is found which isn't
     */
    public boolean containsAll(Collection<E> coll) {
        Iterator<E> iterator = coll.iterator();
        while (iterator.hasNext()) {
            if (!contains(iterator.next())) {
                return false;                       // found an element which isn't in this set
            }
        }
        return true;
    }

    /**
     * Adds every element of a collection to this set. Elements which are
     * already in the set aren't added again. Unlike union, this method
     * changes the calling set.
     * @param coll the collection whose elements are to be added
     * @return true if at least one new element was added to the set, false if
     *         the set already contained all of them
     */
    public boolean addAll(Collection<E> coll) {
        boolean changed = false;
        Iterator<E> iterator = coll.iterator();
        while (iterator.hasNext()) {
            if (add(iterator.next())) {            // add returns false for an element already in the set
                changed = true;
            }
        }
        return changed;
    }


    /* **********************  Add your new methods above this line ************************/

    /****************************************************************
     * Inner class (private) which contains a data element of type E,
     * and a link to the next node in the (linked list) set
     ****************************************************************/
    private static class Node<E> {

        // Instance variables
        private E data;
        private Node<E> link;

        // No-arg and full constructors
        public Node() {
            data = null;
            link = null;
        }

        public Node(E newData, Node<E> linkValue) {
            data = newData;
            link = linkValue;
        }
    }
}