import java.util.LinkedList;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private LinkedList<Entry<K, V>>[] buckets;
    private int size;
    
    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = new LinkedList[16];
        for (int i = 0; i < buckets.length; i++) {
        buckets[i] = new LinkedList<>();
        }
        size = 0;
    }
    
    private int getBucketIndex(K key) {
        return key.hashCode() % buckets.length;
    }
    
    @Override
    public void clear() {
        for (LinkedList<Entry<K, V>> bucket : buckets) {
        bucket.clear();
        }
        size = 0;
    }
    
    @Override
    public boolean containsKey(K key) {
        int index = getBucketIndex(key);
        for (Entry<K, V> entry : buckets[index]) {
        if (entry.getKey().equals(key)) {
            return true;
        }
        }
        return false;
    }
    
    @Override
    public boolean containsValue(V value) {
        for (LinkedList<Entry<K, V>> bucket : buckets) {
        for (Entry<K, V> entry : bucket) {
            if (entry.getValue().equals(value)) {
            return true;
            }
        }
        }
        return false;
    }
    
}
        


