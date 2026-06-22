package Day14;

import java.util.*;

public class HashMapAllMethods {

    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        // ===== put() =====
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C");
        map.put(2, "React");   // duplicate key (overwrites value)
        map.put(null, "HTML"); // one null key allowed
        map.put(4, null); 
        map.put(8,"science");     // multiple null values allowed
        map.put(5, null);
        //map.put(null,"hi");

        System.out.println("Map: " + map);

        // ===== get() =====
        System.out.println("Get key 1: " + map.get(1));

        // ===== containsKey & containsValue =====
        System.out.println("Contains key 3: " + map.containsKey(3));
        System.out.println("Contains value Java: " + map.containsValue("Java"));

        // ===== remove() =====
        map.remove(4);
        System.out.println("After remove: " + map);

        // ===== size() =====
        System.out.println("Size: " + map.size());

        // ===== keySet() =====
        System.out.println("Keys: " + map.keySet());

        // ===== values() =====
        System.out.println("Values: " + map.values());

        // ===== entrySet() =====
        System.out.println("Entries:");
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        // ===== isEmpty() =====
        System.out.println("Is empty: " + map.isEmpty());

        // ===== clear() =====
        map.clear();
        System.out.println("After clear: " + map);
    }
}

