import java.util.Arrays;

/**
 * <h2>SetDifferenceDemo.java - Tests the minus() and equals() methods.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   For four pairs of sets A and B, displays A, B, A - B, intersection of A
 *   and B, and (A - B) U (A intersect B), then uses equals() to check that the
 *   last set contains exactly the same elements.</p>
 * @author Brian Nguyen
 * @version Lab 12, Project 1
 */
public class SetDifferenceDemo {

    public static void main(String[] args) {

        // Case 1: strings, with some elements in both sets
        Set<String> a1 = new Set<>();
        
        a1.addAll(Arrays.asList("C", "E", "G", "A"));
        
        Set<String> b1 = new Set<>();
        
        b1.addAll(Arrays.asList("E", "C", "F"));
        
        showDifference("Case 1: A = {C, E, G, A} and B = {E, C, F}", a1, b1);

        // Case 2: names, with only one element in both sets
        Set<String> a2 = new Set<>();
        
        a2.addAll(Arrays.asList("Carlos", "John", "Alice"));
        
        Set<String> b2 = new Set<>();
        
        b2.addAll(Arrays.asList("John", "Henry", "Maria"));
        
        showDifference("Case 2: A = {Carlos, John, Alice} and B = {John, Henry, Maria}", a2, b2);

        // Case 3: integers, where B contains all of A (A - B is empty)
        Set<Integer> a3 = new Set<>();
        
        a3.addAll(Arrays.asList(5, 1, 3));
        
        Set<Integer> b3 = new Set<>();
        
        b3.addAll(Arrays.asList(1, 3, 5, 7, 9));
        
        showDifference("Case 3: A = {5, 1, 3} and B = {1, 3, 5, 7, 9}", a3, b3);

        // Case 4: B is an empty set (nothing is added)
        Set<Integer> a4 = new Set<>();
        
        a4.addAll(Arrays.asList(5));
        
        Set<Integer> b4 = new Set<>();
        
        showDifference("Case 4: A = {5} and B = { }", a4, b4);
    }

    // Displays the sets A and B, displays A, B, A - B, intersection of A and B,
    // and (A - B) U (A intersect B), then uses equals() to check that the last
    // set contains exactly the same elements.
    private static <E> void showDifference(String heading, Set<E> a, Set<E> b) {

        Set<E> aMinusB = a.minus(b);                      // elements of A that aren't in B
        Set<E> aAndB = a.intersection(b);                 // elements in both
        Set<E> rebuilt = aMinusB.union(aAndB);

        IO.println(heading);
        IO.println("   Set A:                           { " + a + "}");
        IO.println("   Set B:                           { " + b + "}");
        IO.println("   A - B:                           { " + aMinusB + "}");
        IO.println("   A intersect B:                   { " + aAndB + "}");
        IO.println("   (A - B) U (A intersect B):       { " + rebuilt + "}");
        IO.println("   Does it equal A (equals())?      " + rebuilt.equals(a));
        IO.println();
    }
}
