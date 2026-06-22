package Day13;

import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {

        List<Integer> al = new ArrayList<>();

        // add
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(20);
        System.out.println(al);

        // add at index
        al.add(2, 25);

        System.out.println(al);

        // get
        System.out.println(al.get(1));

        // set
        al.set(1, 99);
        System.out.println(al);

        // remove by index
        al.remove(2);
        System.out.println(al);

        // remove by object
        al.remove(Integer.valueOf(20));
        System.out.println(al);

        // contains
        System.out.println(al.contains(30));

        // indexOf & lastIndexOf
        System.out.println(al.indexOf(20));
        System.out.println(al.lastIndexOf(20));

        // size
        System.out.println(al.size());

        // iterator
     //   10 20 30 40
    //              ^ 
        Iterator<Integer> it = al.iterator();
        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // subList
        System.out.println(al.subList(0, 2));

        // clear
        al.clear();
        System.out.println(al);
    }
}
