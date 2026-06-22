package Day13;

import java.util.*;

public class LinkedHashSetDemo {
    public static void main(String[] args) {

        Set<String> lhs = new LinkedHashSet<>();

        lhs.add("Java");
        lhs.add("Python");
        lhs.add("C");
        lhs.add("Java"); // duplicate

        System.out.println(lhs); // insertion order preserved

        // contains
        System.out.println(lhs.contains("Python"));

        // remove
        lhs.remove("C");

        // foreach traversal
        for(String s : lhs) {
            System.out.println(s + " ");
        }

        // clear
        lhs.clear();
        System.out.println(lhs);
    }
}

