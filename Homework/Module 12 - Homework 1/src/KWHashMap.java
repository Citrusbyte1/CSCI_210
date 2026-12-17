/**
 * An interface for HashMap
 * @author Koffman and Wolfgang
 * @version Module 12, Homework
 */

public interface KWHashMap<K, V> {

    V get(Object key);

    V put(K key, V value);

    V remove(Object key);

    int size();

    boolean isEmpty();
}
