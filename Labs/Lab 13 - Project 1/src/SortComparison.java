import java.util.Arrays;
import java.util.Random;

/**
 * <h2>SortComparison.java - Compares the work done by five quadratic sorting algorithms.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   Sorts five different arrays with the selection, bubble, insertion, Shellsort, and shaker
 *   sorts. For each sort, displays the number of comparisons (calls to compareTo) and the
 *   number of updates (changes to an element of the array), and checks that the array really
 *   was sorted.</p>
 * <p><b>New class for Lab 13, Projects 1 and 2:</b> nothing in this file came from the given files (the verify method is from the lab's instructions, with its changes marked).</p>
 * @author Brian Nguyen
 * @version Lab 13, Projects 1 and 2
 */
public class SortComparison {

    /* Array of SortAlgorithms */
    private final static SortAlgorithm[] algorithms = {
        new SelectionSort(),
        new BubbleSort(),
        new InsertionSort(),
        new Shellsort(),
        new ShakerSort()
    };

    public static void main(String[] args) {

        Random random = new Random();

        // Test 1: ten Character objects
        Character[] characters = {'M', 'x', 'J', '$', '8', '=', '2', '&', 'p', '\\'};
        IO.println("Test a set of 10 characters");
        runTests(characters);

        // Test 2: one thousand Integer objects in ascending order
        Integer[] ascending = new Integer[1000];
        for (int i = 0; i < ascending.length; i++) {
            ascending[i] = i + 1;
        }
        IO.println("Test a set of 1,000 integers in ascending order");
        runTests(ascending);

        // Test 3: one thousand Integer objects in descending order
        Integer[] descending = new Integer[1000];
        for (int i = 0; i < descending.length; i++) {
            descending[i] = 1000 - i;
        }
        IO.println("Test a set of 1,000 integers in descending order");
        runTests(descending);

        // Test 4: one thousand Integer objects in random order, with values from 1 to 1,000
        // ADAPTED from MergeLists.java (populate method): the same "random.nextInt(range) + lowest" idiom
        Integer[] randomIntegers = new Integer[1000];
        for (int i = 0; i < randomIntegers.length; i++) {
            randomIntegers[i] = random.nextInt(1000) + 1;
        }
        IO.println("Test a set of 1,000 integers in random order");
        runTests(randomIntegers);

        // Test 5: ten thousand Double objects in random order
        Double[] randomDoubles = new Double[10000];
        for (int i = 0; i < randomDoubles.length; i++) {
            randomDoubles[i] = random.nextDouble();
        }
        IO.println("Test a set of 10,000 doubles in random order");
        runTests(randomDoubles);
    }

    // Sorts a copy of the array with each of the algorithms, then displays the name of the algorithm,
    // the number of comparisons and updates it needed, and whether the result was in order
    private static <E extends Comparable<E>> void runTests(E[] initialArray) {

        IO.println(String.format("%-15s %14s %14s", "--Algorithm--", "Comparisons", "Updates"));

        for (SortAlgorithm algorithm : algorithms) {

            // Start counting from 0 for this sort
            algorithm.resetNumberOfComparisons();
            algorithm.resetNumberOfUpdates();

            // Sort a COPY, so every algorithm starts with exactly the same array
            E[] copy = Arrays.copyOf(initialArray, initialArray.length);
            algorithm.sort(copy);

            String result = verify(copy) ? "Verified" : "NOT SORTED";
            IO.println(String.format("%-15s %,14d %,14d  %s", algorithm.getClass().getSimpleName(),
                       algorithm.getNumberOfComparisons(), algorithm.getNumberOfUpdates(), result));
        }
        IO.println();
    }

    /** Verify elements in array "test" are sorted.
     * @param test The array to verify
     * @return true only if elements are in increasing order
     */
    // CHANGED from the version in the lab's instructions: that loop stopped at test.length - 2, so it
    // never compared the last two elements, and its heading wouldn't compile with the compareTo call.
    private static <E extends Comparable<E>> boolean verify(E[] test) {
        for (int i = 0; i < test.length - 1; i++) {
            if (test[i].compareTo(test[i + 1]) > 0) {
                return false;
            }
        }
        return true;
    }

    /*
     * WHAT I NOTICED (the numbers are from one run; the random arrays change a little each time)
     *
     * Arrays 2, 3 and 4 (1,000 integers: ascending, descending, and random order)
     *
     *   - The order of the data matters a great deal to the bubble, insertion and shaker sorts.
     *     Ascending is their best case: only n - 1 = 999 comparisons and 0 updates. Descending is
     *     their worst case: n(n-1)/2 = 499,500 comparisons, and for the bubble and shaker sorts
     *     999,000 updates (one swap, which is 2 updates, for each of the 499,500 pairs which are out
     *     of order). Random data falls in between: about half of the pairs are out of order, so the
     *     updates are about half of the descending case (about 490,000 for bubble and shaker, and
     *     about 246,000 for insertion).
     *   - The selection sort ignores the order of the data. It always makes n(n-1)/2 = 499,500
     *     comparisons. Only its updates change (0, 1,000, and about 2,000), and they can never
     *     be more than 2(n-1).
     *   - The bubble sort makes almost as many comparisons on random data (about 498,000) as on
     *     descending data, because even a random array needs almost n passes.
     *   - The shaker sort makes exactly the same number of updates as the bubble sort, because
     *     every swap in both sorts fixes exactly one pair that is out of order. But on random data
     *     it makes about 25% fewer comparisons (about 369,000 against 498,000), since it moves the
     *     "turtles" (small values near the back) to the front quickly.
     *   - Shellsort needs far less work than the others in every case (about 7,000 to 13,000
     *     comparisons). Its one weakness is the ascending array, where it makes more comparisons
     *     (7,174) than the bubble, insertion or shaker sorts (999), because it makes a pass for
     *     every gap size even though nothing needs to move.
     *
     * Arrays 4 and 5 (random order: 1,000 integers, then 10,000 doubles)
     *
     *   - Ten times as many items took about 100 times as much work from the quadratic sorts. The
     *     selection sort's comparisons went from 499,500 to 49,995,000, the bubble sort's from about
     *     498,000 to 49.9 million, the insertion sort's from about 246,000 to 25 million, and the shaker
     *     sort's from about 369,000 to 37.5 million. Their updates grew about 100 times too. That
     *     factor of 100 is the signature of an O(n squared) algorithm.
     *   - The selection sort's updates grew only about 10 times (about 2,000 to 20,000), so they
     *     are linear in n.
     *   - Shellsort grew only about 15 times (about 13,000 to 194,000 comparisons), so its advantage
     *     over the insertion sort gets bigger as the array gets bigger: about 19 times fewer
     *     comparisons at 1,000 items, and about 129 times fewer at 10,000.
     *   - It makes no visible difference that array 4 holds Integers (with some duplicates) and
     *     array 5 holds Doubles. The work depends on how far out of order the items are, not on
     *     what type they are.
     */
}
