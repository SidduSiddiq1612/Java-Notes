package Day14;

import java.util.*;

public class HashTableAllMethods {

    public static void main(String[] args) {

        Map<Integer, String> map = new Hashtable<>();

        // ===== put() =====
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C");
        map.put(2, "Spring");   // overwrite duplicate key
        map.put(4, "C#");

        // map.put(null, "HTML"); //  null key not allowed
        // map.put(4, null);      //  null value not allowed

        System.out.println("Map: " + map);

        // ===== get() =====
        System.out.println("Get key 1: " + map.get(1));

        // ===== contains =====
        System.out.println("Contains key 3: " + map.containsKey(3));
        System.out.println("Contains value Java: " + map.containsValue("Java"));

        // ===== remove() =====
        map.remove(3);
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

