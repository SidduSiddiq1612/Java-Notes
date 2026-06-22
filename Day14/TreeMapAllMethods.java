package Day14;

import java.util.*;

public class TreeMapAllMethods {

    public static void main(String[] args) {

        Map<Integer, String> map = new TreeMap<>();

        // ===== put() =====
        map.put(30, "Java");
        map.put(10, "Python");
        map.put(20, "C");
        map.put(10, "Spring");   // overwrite duplicate key
        // map.put(null, "HTML"); //  null key not allowed in TreeMap
        map.put(40, null);       // null value allowed

        System.out.println("Map: " + map);

        // ===== get() =====
        System.out.println("Get key 20: " + map.get(20));

        // ===== contains =====
        System.out.println("Contains key 10: " + map.containsKey(10));
        System.out.println("Contains value Java: " + map.containsValue("Java"));

        // ===== remove() =====
        map.remove(40);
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
