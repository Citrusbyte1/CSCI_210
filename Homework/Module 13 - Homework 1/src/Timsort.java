/**
 * <h2>Timsort - Implements the Timsort algorithm.</p>
 * <p>Sorts an array by a combination of insertion sorts for small
 *    arrays and subarrays, and a merge sort for larger arrays
 *    and subarrays.</p>
 * @author Chris Merrill
 * @version Module 13, Demonstration
 */
public class Timsort {

    // Minimum size of a insertion sort run (typically 32 or 64 in production)
    static final int MIN_MERGE = 32;
    private int comparisons = 0;
    private int updates = 0;

    public int getComparisons() { return comparisons; }

    public int getUpdates() { return updates; }

    // 1. Insertion Sort for small sub-arrays (runs)
    public <E extends Comparable<E>> void insertionSort(E[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            E temp = arr[i];
            int j = i - 1;
            while (j >= left && (arr[j].compareTo(temp) > 0)) {
                arr[j + 1] = arr[j];
                j--;
                comparisons++;
                updates++;
            }
            arr[j + 1] = temp;
            comparisons++;
            updates++;
        }
    }

    // 2. Merge function to combine two sorted runs
    public <E extends Comparable<E>> void merge(E[] arr, int left, int mid, int right) {
        int len1 = mid - left + 1;
        int len2 = right - mid;

        @SuppressWarnings("unchecked")
        E[] leftArr = (E[]) new Comparable[len1];
        @SuppressWarnings("unchecked")
        E[] rightArr = (E[]) new Comparable[len2];

        // Copy data to temporary arrays
        System.arraycopy(arr, left, leftArr, 0, len1);
        System.arraycopy(arr, mid + 1, rightArr, 0, len2);

        int i = 0, j = 0;
        int k = left;

        // Merge the temporary arrays back into arr[left...right]
        while (i < len1 && j < len2) {
            if (leftArr[i].compareTo(rightArr[j]) <= 0) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
            comparisons++;
            updates++;
        }

        // Copy remaining elements, if any
        while (i < len1) {
            arr[k++] = leftArr[i++];
            updates++;
        }
        while (j < len2) {
            arr[k++] = rightArr[j++];
            updates++;
        }
    }

    // 3. Main Timsort method
    public <E extends Comparable<E>> void sort(E[] arr) {
        int n = arr.length;
        comparisons = updates = 0;

        // Sort individual subarrays of size MIN_MERGE using insertion sort
        for (int i = 0; i < n; i += MIN_MERGE) {
            insertionSort(arr, i, Math.min((i + MIN_MERGE - 1), (n - 1)));
        }

        // Start merging from size MIN_MERGE (32), doubling the size each iteration
        for (int size = MIN_MERGE; size < n; size = 2 * size) {
            for (int left = 0; left < n; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min((left + 2 * size - 1), (n - 1));

                // Only merge if there is anything left in the right side
                if (mid < right) {
                    merge(arr, left, mid, right);
                }
            }
        }
    }
}
