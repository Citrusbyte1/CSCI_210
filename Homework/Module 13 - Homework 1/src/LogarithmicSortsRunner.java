import java.util.Arrays;
import java.util.Random;

/**
 * <h2>LogarithmicSortsRunner.java - Runs and compares logarithmic sorting algorithms.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   Executes MergeSort, Heapsort, Quicksort, and Timsort on identical copies of
 *   test arrays and displays sorted output along with comparison and update counts
 *   from each algorithm.</p>
 * @author Brian Nguyen
 * @version Module 13, Homework 13 (Project 1)
 */
public class LogarithmicSortsRunner {

    private static final int DEFAULT_SIZE = 30;
    private static final int MAX_VALUE = 9999;

    /**
     * Runs all four logarithmic sorts on independent copies of the given array
     * and prints the results and operation counts.
     * @param source the original unsorted array of Comparable elements
     * @param runNumber the 1-based test case index for display
     */
    public static <E extends Comparable<E>> void runAllSorts(E[] source, int runNumber) {
        IO.println("Test #" + runNumber + ":");
        IO.println("Unsorted: " + formatArray(source));

        // 1. MergeSort
        E[] mergeData = Arrays.copyOf(source, source.length);
        MergeSort mergeSort = new MergeSort();
        mergeSort.resetCounts();
        mergeSort.sort(mergeData);
        printResult("MergeSort", mergeData, mergeSort.getComparisons(), mergeSort.getUpdates());

        // 2. Heapsort
        E[] heapData = Arrays.copyOf(source, source.length);
        Heapsort heapsort = new Heapsort();
        heapsort.sort(heapData);
        printResult("Heapsort", heapData, heapsort.getComparisons(), heapsort.getUpdates());

        // 3. Quicksort
        E[] quickData = Arrays.copyOf(source, source.length);
        Quicksort<E> quicksort = new Quicksort<>();
        quicksort.resetCounts();
        quicksort.sort(quickData);
        printResult("Quicksort", quickData, quicksort.getComparisons(), quicksort.getUpdates());

        // 4. Timsort
        E[] timData = Arrays.copyOf(source, source.length);
        Timsort timsort = new Timsort();
        timsort.sort(timData);
        printResult("Timsort", timData, timsort.getComparisons(), timsort.getUpdates());

        IO.println();
    }

    // Prints sorted values and instrumentation counts for one algorithm
    private static <E> void printResult(String name, E[] sorted, int comparisons, int updates) {
        IO.println(name + " (" + comparisons + " comparisons, " + updates + " updates): "
                + formatArray(sorted));
    }

    // Joins array elements with single spaces matching assignment output formatting
    private static <E> String formatArray(E[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(arr[i]);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Random rng = new Random();

        // Run three test sets of 30 random integers (0..9999)
        for (int run = 1; run <= 3; run++) {
            Integer[] sample = new Integer[DEFAULT_SIZE];
            for (int i = 0; i < sample.length; i++) {
                sample[i] = rng.nextInt(MAX_VALUE + 1);
            }
            runAllSorts(sample, run);
        }
    }
}
