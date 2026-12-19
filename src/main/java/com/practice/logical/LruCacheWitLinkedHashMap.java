package com.practice.logical;


import java.util.LinkedHashMap;
import java.util.Map;

public class LruCacheWitLinkedHashMap {
    
    static final class LruCache<K, V> {

        private final int capacity;
        private final Map<K, V> entries;

        LruCache(int capacity) {

            // A cache must retain at least one entry.
            if (capacity < 1) {
                throw new IllegalArgumentException("capacity");
            }

            this.capacity = capacity;

            /*
             * Access-order mode true makes get() move an entry to the end
             * of the map, so the least recently used entry remains at the
             * beginning.
             */
            entries = new LinkedHashMap<>(16, 0.75f, true) {

                @Override
                protected boolean removeEldestEntry(
                        Map.Entry<K, V> eldest) {

                    // Remove the first entry after the cache exceeds capacity.
                    return size() > LruCache.this.capacity;
                }
            };
        }

        V get(K key) {
            // Reading an entry also updates its position in the LRU order.
            return entries.get(key);
        }

        void put(K key, V value) {
            // Adding or updating a key makes it the most recently used entry.
            entries.put(key, value);
        }

        void display() {
            System.out.println(entries);
        }
    }

    public static void main(String[] args) {

        LruCache<Integer, Integer> cache = new LruCache<>(3);

        cache.put(1, 100);
        cache.put(2, 200);
        cache.put(3, 300);

        cache.display();

        cache.get(1);

        cache.display();

        cache.put(4, 400);

        cache.display();
    }
}

