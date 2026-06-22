package Day13;

import java.util.*;

public class LinkedListAllMethods {
    public static void main(String[] args) {

        LinkedList<Integer> ll = new LinkedList<>();

        // add
        ll.add(10);
        ll.add(20);
        ll.add(30);

        // addFirst / addLast
        ll.addFirst(5);
        ll.addLast(40);

        // add at index
        ll.add(2, 15);

        System.out.println("LinkedList: " + ll);

        // get methods
        System.out.println("Get index 2: " + ll.get(2));
        System.out.println("Get First: " + ll.getFirst());
        System.out.println("Get Last: " + ll.getLast());
        System.out.println(ll);

        // remove methods
        ll.remove();           // removes first
        ll.removeFirst();
        ll.removeLast();
        ll.removeFirstOccurrence(20);

        System.out.println("After remove: " + ll);

        // offer / poll / peek (Queue methods)
        ll.offer(100);
        ll.offerFirst(1);
        ll.offerLast(200);

        System.out.println("After offer: " + ll);

        System.out.println("Poll: " + ll.poll()); //take and remove
        System.out.println("Peek: " + ll.peek()); //return first element but doesnot remove

        // size
        System.out.println("Size: " + ll.size());

        // iterator
        Iterator<Integer> it = ll.iterator();
        while(it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // clear
        ll.clear();
        System.out.println("After clear: " + ll);
    }
}

