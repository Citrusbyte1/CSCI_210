 /**
 * <h2>Heapsort.java - Implementation of the heapsort algorithm.</p>
 * <p>Uses an underlying array as a binary tree, which in turn is used as
 *    both a max-heap (building the heap) and another heap to perform
 *    the sorting.
 * @author Koffman & Wolfgang, updates by Chris Merrill
 * @version Module 13, Demonstration
 */


public class Heapsort {

    int comparisons = 0;
    int updates = 0;// number of comparisons made

     /**
      * <p>Returns the number of comparisons made the last time
      * the <code>sort</code> method was run.</p>
      * @return The number of comparisons made during the last
      * call to the sort method.
      */
     public int getComparisons() {
         return comparisons;
     }

     /**
      * <p>Returns the number of array updates made the last time
      * the <code>sort</code> method was run.</p>
      * @return The number of updates made during the last
      * call to the sort method.
      */
     public int getUpdates() { return updates; }

    /**
     * Build a max-heap one-by-one, then remove each top item and
     * place at the end of the array until the heap is gone.
     */
    public <E extends Comparable<E>>  void sort(E[] table) {

        // Build an inverted heap, where every parent's data is larger than
        // every node's data in its subtrees.
        buildHeap(table);

        // Now change it into a sorted list by placing every node at the top
        // of the heap to the end of the heap (array), then shrinking the
        // heap size by 1 (reheaping).
        shrinkHeap(table);
    }

    /**
     * buildHeap transforms the table into a heap.
     * @param table The array to be transformed into a heap
     */
    private <E extends Comparable<E>> void buildHeap(E[] table) {

        comparisons = updates = 0;
        int size = 1;                        // items on the heap

        while (size < table.length) {

            // "Add" a new item to the bottom of the heap by increasing the
            // size of the heap by 1, then re-arrange until it's a heap
            size++;
            int child = size - 1;
            int parent = (child - 1) / 2;

            // Ensure that all parents are greater than any element in either
            // of their subtrees.
            comparisons++;
            while (parent >= 0 && table[parent].compareTo(table[child]) < 0) {
                swap(table, parent, child);
                child = parent;
                parent = (child - 1) / 2;
                comparisons++;
                updates += 2;
            }
        }
    }

    /**
     * <p>shrinkHeap transforms a heap into a sorted array.</p>
     * @param table The array to be sorted
     */
    private <E extends Comparable<E>> void shrinkHeap(E[] table) {

        int length = table.length;     // the heap size decreases until 0

        // For each iteration, the array from 0 to "n" is still a heap, but.
        // the rest of the elements in the array are in their right (sorted)
        // spot.
        while (length > 0) {
            length--;
            swap(table, 0, length);
            // table[1 . . . n - 1] form a heap.
            // table[n . . . table.length - 1] is sorted.
            int parent = 0;
            while (true) {

                int leftChild = 2 * parent + 1;
                if (leftChild >= length) {
                    break; // No more children.
                }

                // Find the larger of the two children.
                int rightChild = leftChild + 1;
                int maxChild = leftChild;
                comparisons++;
                if (rightChild < length // There is a right child.
                      && table[leftChild].compareTo(table[rightChild]) < 0) {
                    maxChild = rightChild;
                    comparisons++;
                }
                // If the parent is smaller than the larger child, then swap
                // and continue down the tree
                comparisons++;
                if (table[parent].compareTo(table[maxChild]) < 0) {
                    swap(table, parent, maxChild);
                    updates +=2;
                    parent = maxChild;
                } else {
                    break;       // The heap's structure is now intact.
                }
            }
        }
    }

    /**
     * Swap the items in table[i] and table[j].
     */
    private <E extends Comparable<E>> void swap(E[] table,
                                                       int i, int j) {
        E temp = table[i];
        table[i] = table[j];
        table[j] = temp;
        updates += 2;
    }
}

