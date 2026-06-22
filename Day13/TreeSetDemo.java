package Day13;

import java.util.*;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(40);
        ts.add(10);
        ts.add(30);
        ts.add(20);

        System.out.println(ts); // sorted output

        // contains
        System.out.println(ts.contains(20));

        // remove
        ts.remove(30);

        // TreeSet specific methods
        System.out.println(ts.first());  //small number
        System.out.println(ts.last());   //large number
        System.out.println(ts.higher(20)); //next imediate higher number than 10
        System.out.println(ts.lower(40));  ////next imediate lower number than 20

        // iterator
        Iterator<Integer> it = ts.iterator();
        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }

        ts.clear();
        System.out.println(ts);
    }
}

