package Day13;

import java.util.*;

public class VectorDemo {
    public static void main(String[] args) {

        Vector<String> v = new Vector<>();

        // add
        v.add("A");
        v.add("B");
        v.add("C");

        // legacy add
        v.addElement("D");
        System.out.println(v);

        // get
        System.out.println(v.get(1));

        // elementAt
        System.out.println(v.elementAt(2));

        // set
        v.set(1, "BB");

        // remove
        v.remove("C");

        // size & capacity
        System.out.println(v.size());
        System.out.println(v.capacity()); //default capacity 10 if u add 11th elemnt it gives 20 capacity

        // enumeration
        Enumeration<String> e = v.elements();
        while(e.hasMoreElements()) {
            System.out.print(e.nextElement() + " ");
        }
        System.out.println();

        // clear
        v.clear();
        System.out.println(v);
    }
}

