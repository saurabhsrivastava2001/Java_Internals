package backtrackHome;

import java.util.LinkedHashMap;
import java.util.Map;


public class Test {
	public static void main(String[] args) {
//		String string= "aa";
//		String string2= "bb";
//		Integer code = 10;
//		System.out.println(string.hashCode());
//		System.out.println(string2.hashCode());
//		System.out.println( code.hashCode());
		Map <String, Integer> mpMap = new LinkedHashMap<String, Integer>(3,.75f,true);
		mpMap.put("a", 10);
		mpMap.put("b", 15);
		mpMap.put("c", 20);
		mpMap.put("d", 30);
		mpMap.get("a"); 
		System.out.println(mpMap);
		
		// 1. Default: Insertion Order (accessOrder = false)
        Map<String, Integer> insertionMap = new LinkedHashMap<>(16, 0.75f, false);
        insertionMap.put("A", 1);
        insertionMap.put("B", 2);
        insertionMap.put("C", 3);

        insertionMap.get("A"); // Reading "A" does NOT change order
        System.out.println("Insertion order: " + insertionMap.keySet());

        // 2. Access Order (accessOrder = true)
        Map<String, Integer> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        accessMap.put("A", 1);
        accessMap.put("B", 2);
        accessMap.put("C", 3);

        accessMap.get("A");    // Moves "A" to the tail (most recently used)
        accessMap.put("B", 20); // Updating "B" also counts as an access -> moves "B" to tail
        System.out.println("Access order:    " + accessMap.keySet());
	}
}
