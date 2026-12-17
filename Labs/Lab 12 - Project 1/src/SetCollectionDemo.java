import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TreeSet;

/**
 * <h2>SetCollectionDemo.java - Tests the addAll() and containsAll() methods of the Set class.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   For four sets and four different kinds of Java collections (an ArrayList, a
 *   HashSet, a LinkedList, and a TreeSet), adds all of the collection's elements
 *   to the set with addAll(), then uses containsAll() to verify that the set
 *   now contains every element of the collection.</p>
 * @author Brian Nguyen
 * @version Lab 12, Project 2
 */
public class SetCollectionDemo {

    public static void main(String[] args) {

        // Case 1: every element of the collection is already in the set
        Set<String> set1 = new Set<>();
        set1.addAll(Arrays.asList("A", "B", "C", "D", "E"));
        ArrayList<String> coll1 = new ArrayList<>(Arrays.asList("C", "E"));
        showAddAll("Case 1: set = {A, B, C, D, E} and an ArrayList = {C, E}", set1, coll1);

        // Case 2: only one element of the collection is already in the set
        Set<String> set2 = new Set<>();
        set2.addAll(Arrays.asList("Carlos", "John", "Alice"));
        HashSet<String> coll2 = new HashSet<>(Arrays.asList("John", "Henry", "Maria"));
        showAddAll("Case 2: set = {Carlos, John, Alice} and a HashSet = {John, Henry, Maria}", set2, coll2);

        // Case 3: integers, with a LinkedList
        Set<Integer> set3 = new Set<>();
        set3.addAll(Arrays.asList(1, 3, 5, 7, 9));
        LinkedList<Integer> coll3 = new LinkedList<>(Arrays.asList(9, 11, 5));
        showAddAll("Case 3: set = {1, 3, 5, 7, 9} and a LinkedList = {9, 11, 5}", set3, coll3);

        // Case 4: integers, with a TreeSet (which keeps its elements sorted)
        Set<Integer> set4 = new Set<>();
        set4.addAll(Arrays.asList(9, 1, 5));
        TreeSet<Integer> coll4 = new TreeSet<>(Arrays.asList(1, 3, 5, 7, 9));
        showAddAll("Case 4: set = {9, 1, 5} and a TreeSet = {1, 3, 5, 7, 9}", set4, coll4);
    }

    // Displays a set and a collection, adds the collection to the set with addAll(), then
    // displays the updated set, the result of addAll(), and the result of containsAll()
    private static <E> void showAddAll(String heading, Set<E> set, Collection<E> collection) {

        // Save the original contents now, because addAll() changes the set
        String original = set.toString();

        boolean added = set.addAll(collection);            // true if at least one new element was added
        boolean containsAll = set.containsAll(collection); // should always be true after addAll()

        IO.println(heading);
        IO.println("   The calling set:              " + original);
        IO.println("   The collection:               " + collection);
        IO.println("   The addAll set:               " + set);
        IO.println("   Result of addAll test:        " + added);
        IO.println("   Result of containsAll test:   " + containsAll);
        IO.println();
    }
}
