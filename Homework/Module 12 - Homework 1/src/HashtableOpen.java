import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/**
 * Hash table implementation using open addressing.
 * <p>Changes for Homework 12: the put and remove methods are completed, the find
 * method counts the probes it makes (see resetProbes and getProbes), and the
 * toString methods of the table and of its Entry class are completed.</p>
 *
 * @author Koffman and Wolfgang, with changes by Brian Nguyen
 * @version Module 12, Homework 12
 */
public class HashtableOpen<K, V> extends AbstractMap<K, V> implements KWHashMap<K, V> {
    // Data Fields

    private Entry<K, V>[] table;
    private static final int START_CAPACITY = 101;
    private static final double LOAD_THRESHOLD = 0.75;
    private int numKeys;
    private int numDeletes;
    private int numProbes;                 // total number of probes made by the find method
    private final Entry<K, V> DELETED = new Entry<>(null, null);

    @SuppressWarnings("unchecked")
    public HashtableOpen() {
        table = (Entry<K, V>[]) new Entry[START_CAPACITY];
    }

    /**
     * Contains key-value pairs for a hash table.
     */
    public static class Entry<K, V> implements Map.Entry<K, V> {

        /**
         * The key
         */
        private K key;
        /**
         * The value
         */
        private V value;

        /**
         * Creates a new key-value pair.
         *
         * @param key   The key
         * @param value The value
         */
        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        /**
         * Retrieves the key.
         *
         * @return The key
         */
        @Override
        public K getKey() {
            return key;
        }

        /**
         * Retrieves the value.
         *
         * @return The value
         */
        @Override
        public V getValue() {
            return value;
        }

        /**
         * Sets the value.
         *
         * @param val The new value
         * @return The old value
         */
        @Override
        public V setValue(V val) {
            V oldVal = value;
            value = val;
            return oldVal;
        }

        /**
         * Returns a String with the element's key and value
         * @return a String with the element's key and value
         */
        public String toString() {
            return "Key: " + key + ", Value: " + value;
        }
    }

    /**
     * Returns true if empty
     */
    @Override
    public boolean isEmpty() {
        return numKeys == 0;
    }

    /**
     * Resets the count of probes back to 0.
     */
    public void resetProbes() {
        numProbes = 0;
    }

    /**
     * Returns the number of probes made by the find method since the table was
     * created or since resetProbes was last called.
     * @return the total number of probes
     */
    public int getProbes() {
        return numProbes;
    }

    /**
     * Finds either the target key or the first empty slot in the
     * search chain using linear probing.
     * pre The table is not full.
     *
     * @param key The key of the target object
     * @return The position of the target or the first empty slot if
     * the target is not in the table.
     */
    private int find(Object key) {

        // Calculate the starting index.
        int index = key.hashCode() % table.length;
        if (index < 0) {
            index += table.length; // Make it positive.
        }
        // The first index examined is a probe.
        numProbes++;
        // Increment index until an empty slot is reached
        // or the key is found.
        while ((table[index] != null)
                && (!key.equals(table[index].key))) {
            index++;
            // Check for wraparound.
            if (index >= table.length) {
                index = 0; // Wrap around.
            }
            // Every further index examined is another probe.
            numProbes++;
        }
        return index;
    }

    /**
     * Method get for class HashtableOpen.
     *
     * @param key The key being sought
     * @return the value associated with this key if found;
     * otherwise, null
     */
    @Override
    public V get(Object key) {
        // Find the first table element that is empty
        // or the table element that contains the key.
        int index = find(key);

        // If the search is successful, return the value.
        if (table[index] != null) {
            return table[index].value;
        } else {
            return null; // key not found.
        }
    }

    /**
     * Method put for class HashtableOpen.
     * post This key-value pair is inserted in the
     * table and numKeys is incremented. If the key is already
     * in the table, its value is changed to the argument
     * value and numKeys is not changed. If the LOAD_THRESHOLD
     * is exceeded, the table is expanded.
     *
     * @param key   The key of item being inserted
     * @param value The value for this key
     * @return Old value associated with this key if found;
     * otherwise, null
     */
    @Override
    public V put(K key, V value) {

        // Find the first table element that is empty or the table element
        // that contains the key.
        int index = find(key);

        // If an empty element was found, insert the new entry.
        if (table[index] == null) {
            table[index] = new Entry<>(key, value);
            numKeys++;

            // Check whether the table needs to be expanded. A deleted entry still
            // takes up a slot as far as probing is concerned, so deleted entries
            // are counted along with the keys. (Counting only the keys could let
            // the table fill up with deleted entries, leaving no empty slot for
            // find to stop at.)
            double loadFactor = (double) (numKeys + numDeletes) / table.length;
            if (loadFactor >= LOAD_THRESHOLD) {
                rehash();
            }
            return null;
        }

        // The key was already in the table, so replace its value and
        // return the old value. The number of keys doesn't change.
        V oldValue = table[index].value;
        table[index].value = value;
        return oldValue;
    }

    /**
     * Removes the key-value pair with the given key from the table. The slot
     * isn't set back to empty. It is marked as DELETED, so that searches for
     * other keys will keep probing past it.
     * post If the key was in the table, its entry is replaced by the DELETED
     * marker, numKeys is decreased by 1 and numDeletes is increased by 1.
     *
     * @param key The key of the entry to be removed
     * @return The value that was associated with the key; null if the key
     * wasn't in the table
     */
    @Override
    public V remove(Object key) {

        // Find the table element that contains the key, or an empty element.
        int index = find(key);

        // An empty element means the key isn't in the table.
        if (table[index] == null) {
            return null;
        }

        // The key was found, so save its value and mark the slot as deleted.
        V oldValue = table[index].value;
        table[index] = DELETED;
        numKeys--;
        numDeletes++;
        return oldValue;
    }

    /**
     * Expands table size when loadFactor exceeds LOAD_THRESHOLD
     * post The size of table is doubled and is an odd integer.
     * Each undeleted entry from the original table is
     * reinserted into the expanded table.
     * The value of numKeys is reset to the number of items
     * actually inserted; numDeletes is reset to 0.
     */
    @SuppressWarnings("unchecked")
    private void rehash() {
        // Save a reference to oldTable.
        Entry<K, V>[] oldTable = table;
        // Double capacity of this table.
        table = (Entry<K, V>[]) new Entry[2 * oldTable.length + 1];

        // Reinsert all items in oldTable into expanded table.
        numKeys = 0;
        numDeletes = 0;
        for (Entry<K, V> kvEntry : oldTable) {
            if ((kvEntry != null) && (kvEntry != DELETED)) {
                // Insert entry in expanded table
                put(kvEntry.key, kvEntry.value);
            }
        }
    }

    /**
     * Returns a listing of the key-value pairs in the hash table
     * @return a listing of the key-value pairs in the hash table
     */
    public String toString() {

        StringBuilder listing = new StringBuilder();

        // Use the set iterator to visit every entry, one line per entry
        Set<Map.Entry<K, V>> set = this.entrySet();
        Iterator<Map.Entry<K, V>> iter = set.iterator();
        while (iter.hasNext()) {
            listing.append(iter.next()).append("\n");      // uses the Entry's toString method
        }
        return listing.toString();
    }

    /**
     * Returns a set view of the entries in the Map
     * @return a Set view of the entries in the Map
     */
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        return new EntrySet();
    }

    /**
     * Inner class to implement the set view.
     */
    private class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /**
         * Return the size of the set.
         */
        @Override
        public int size() {
            return numKeys;
        }

        /**
         * Return an iterator over the set.
         */
        @Override
        public Iterator<Map.Entry<K, V>> iterator() {
            return new SetIterator();
        }
    }

    private class SetIterator implements Iterator<Map.Entry<K, V>> {

        //Data Field
        /**
         * Index into array containing the hash table
         */
        int index = -1;
        int indexOfLastReturned = -1;

        //Methods
        public SetIterator() {
            advanceIndex();
        }

        @Override
        public boolean hasNext() {
            return index < table.length;
        }

        @Override
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            Map.Entry<K, V> returnValue = table[index];
            indexOfLastReturned = index;
            advanceIndex();
            return returnValue;
        }

        @Override
        public void remove() {
            if (indexOfLastReturned == -1) {
                throw new IllegalStateException();
            }
            table[indexOfLastReturned] = DELETED;
            numDeletes++;
            numKeys--;        // ADDED (not in the original file): the entry is no longer a key in the table
            indexOfLastReturned = -1;
        }

        private void advanceIndex() {
            do {
                index++;
            } while ((index < table.length) &&
                    ((table[index] == null) || (table[index] == DELETED)));
        }
    }
}

