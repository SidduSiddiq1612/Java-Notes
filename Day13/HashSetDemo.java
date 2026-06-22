package Day13;

import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) {

        Set<Integer> hs = new HashSet<>();

        // add
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(10); // duplicate ignored

        System.out.println(hs);

        // size
        System.out.println(hs.size());

        // contains
        System.out.println(hs.contains(20));

        // remove
        hs.remove(30);
        System.out.println(hs);

        // addAll
        Set<Integer> hs2 = new HashSet<>();
        hs2.add(40);
        hs2.add(50);
        System.out.println("now hs is" +hs);
        hs.addAll(hs2);

        System.out.println("present hs is" +hs);

        // iterator
        Iterator<Integer> it = hs.iterator();
        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // isEmpty
        System.out.println(hs.isEmpty());

        // clear
        hs.clear();
        System.out.println(hs);
    }
}

