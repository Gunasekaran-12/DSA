package Collections.Set;

import java.util.*;

public class HashSet1 {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        // 1. ADD
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate ignored

        // 2. REMOVE
        set.remove(20);

        // 3. SEARCH
        System.out.println(set.contains(10));

        // 4. SIZE
        System.out.println(set.size());

        // 5. CHECK EMPTY
        System.out.println(set.isEmpty());

        // 6. LOOP
        for (int x : set) {
            System.out.println(x);
        }
        
        // 7. ADD ALL
        HashSet<Integer> set2 = new HashSet<>();
        set2.add(30);
        set2.add(40);
        set2.add(50);
        
        set.addAll(set2);
        
        // 6. LOOP
        for (int x : set) {
            System.out.println(x);
        }
        
    }
}
