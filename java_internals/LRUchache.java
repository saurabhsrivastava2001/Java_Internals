package java_internals;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUchache {
public static void main(String[] args) {
	int maxCapacity = 3;

    Map<String, Integer> lruCache = new LinkedHashMap<>(16, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
            return size() > maxCapacity; // Eviction is now ON
        }
    };

    lruCache.put("A", 1);
    lruCache.put("B", 2);
    lruCache.put("C", 3);

    lruCache.get("A");      // Order: [B, C, A]
    lruCache.put("B", 20);  // Order: [C, A, B] -> "C" is now the eldest (head)

    // Inserting a 4th item makes size() == 4 (> 3), triggering eviction of "C"
    lruCache.put("D", 4);

    System.out.println("After adding D: " + lruCache.keySet());
}
}
