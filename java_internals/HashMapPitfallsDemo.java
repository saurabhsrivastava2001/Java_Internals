package java_internals;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashMapPitfallsDemo {

    // 1. Mutable key: overrides both equals() and hashCode(), but id can change
    static class MutableEmployee {
        int id;

        MutableEmployee(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MutableEmployee)) return false;
            return this.id == ((MutableEmployee) o).id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    // 2. Broken contract: overrides equals() without hashCode()
    static class LeakyEmployee {
        final int id;

        LeakyEmployee(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof LeakyEmployee)) return false;
            return this.id == ((LeakyEmployee) o).id;
        }
        // Missing hashCode() -> inherits Object.hashCode() (identity-based)
    }

    // 3. Java Record: implicitly final fields + auto-generated equals() and hashCode()
    record SafeEmployee(int id) {}

    public static void main(String[] args) {
        System.out.println("=== 1. Lost Key (Mutable Field) ===");
        Map<MutableEmployee, String> mutableMap = new HashMap<>();
        MutableEmployee emp = new MutableEmployee(101);

        mutableMap.put(emp, "Engineering");
        emp.id = 202; // Mutate key after insertion

        System.out.println("map.get(emp): " + mutableMap.get(emp));   // null
        System.out.println("map.size():   " + mutableMap.size());     // 1 (trapped in old bucket)

        System.out.println("\n=== 2. HashMap Leak (equals without hashCode) ===");
        Map<LeakyEmployee, String> leakyMap = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            // Logically identical keys, but each gets a different identity hashCode
            leakyMap.put(new LeakyEmployee(101), "Engineering");
        }

        System.out.println("Expected size: 1");
        System.out.println("Actual size:   " + leakyMap.size()); // Piles up instead of overwriting
        System.out.println("Lookup new key: " + leakyMap.get(new LeakyEmployee(101))); // Usually null

        System.out.println("\n=== 3. Java Record (Immutable Key) ===");
        Map<SafeEmployee, String> safeMap = new HashMap<>();
        SafeEmployee safeEmp = new SafeEmployee(101);

        safeMap.put(safeEmp, "Engineering");
        // safeEmp.id = 202; // Compile-time error: cannot assign a value to final variable

        // Putting a logically identical key overwrites cleanly; lookup succeeds
        safeMap.put(new SafeEmployee(101), "Platform Engineering");
        System.out.println("map.get(new SafeEmployee(101)): " + safeMap.get(new SafeEmployee(101)));
        System.out.println("map.size():                     " + safeMap.size()); // 1
    }
}