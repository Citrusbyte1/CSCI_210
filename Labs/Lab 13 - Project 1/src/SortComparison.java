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

        // Test 1: 10 Character objects
        Character[] characters = {'M', 'x', 'J', '$', '8', '=', '2', '&', 'p', '\\'};
        
        IO.println("Test a set of 10 characters");
        runTests(characters);

        // Test 2: 1,000 Integer objects in ascending order
        Integer[] ascending = new Integer[1000];

        for (int i = 0; i < ascending.length; i++) {

            ascending[i] = i + 1;
        }

        IO.println("Test a set of 1,000 integers in ascending order");
        runTests(ascending);

        // Test 3: 1,000 Integer objects in descending order
        Integer[] descending = new Integer[1000];

        for (int i = 0; i < descending.length; i++) {

            descending[i] = 1000 - i;
        }

        IO.println("Test a set of 1,000 integers in descending order");
        runTests(descending);

        // Test 4: 1,000 Integer objects in random order, with values from 1 to 1,000
        Integer[] randomIntegers = new Integer[1000];

        for (int i = 0; i < randomIntegers.length; i++) {

            randomIntegers[i] = random.nextInt(1000) + 1;
        }
        
        IO.println("Test a set of 1,000 integers in random order");
        runTests(randomIntegers);

        // Test 5: 10,000 Double objects in random order
        Double[] randomDoubles = new Double[10000];

        for (int i = 0; i < randomDoubles.length; i++) {

            randomDoubles[i] = random.nextDouble();
        }

        IO.println("Test a set of 10,000 doubles in random order");
        runTests(randomDoubles);
    }

    // Sorts a copy of the array with each of the algorithms, then displays the name, the
    // number of comparisons/updates it needed, and if the result was in order
    private static <E extends Comparable<E>> void runTests(E[] initialArray) {

        IO.println(String.format("%-15s %14s %14s", "--Algorithm--", "Comparisons", "Updates"));

        for (SortAlgorithm algorithm : algorithms) {

            // Start counting from 0 for this sort
            algorithm.resetNumberOfComparisons();
            algorithm.resetNumberOfUpdates();

            // Sort a COPY, so every algorithm starts w/ the same arrayu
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
    private static <E extends Comparable<E>> boolean verify(E[] test) {

        for (int i = 0; i < test.length - 1; i++) {

            if (test[i].compareTo(test[i + 1]) > 0) {

                return false;
            }
        }

        return true;
    }
}
