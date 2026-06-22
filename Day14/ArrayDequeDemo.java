package Day14;

import java.util.*;

public class ArrayDequeDemo {

    public static void main(String[] args) {

        ArrayDeque<Integer> dq = new ArrayDeque<>();

        // ===== Collection methods =====
        dq.add(10);
        dq.add(20);
        dq.add(30);

        System.out.println("Initial: " + dq);
        System.out.println("Contains 20? " + dq.contains(20));
        System.out.println("Size: " + dq.size());
        System.out.println("Is Empty? " + dq.isEmpty());

        // ===== Queue methods =====
        dq.offer(40);
        System.out.println("After poll: " + dq);
        System.out.println("Peek(): " + dq.peek());
        System.out.println("Poll(): " + dq.poll());
        System.out.println("After poll: " + dq);

        // ===== Deque insertion =====
        dq.addFirst(5);
        dq.addLast(50);
        dq.offerFirst(1);
        dq.offerLast(60);

        System.out.println("After addFirst/addLast: " + dq);

        // ===== Deque access =====
        System.out.println("getFirst(): " + dq.getFirst());
        System.out.println("getLast(): " + dq.getLast());
        System.out.println("peekFirst(): " + dq.peekFirst());
        System.out.println("peekLast(): " + dq.peekLast());

        // ===== Deque removal =====
        dq.removeFirst();
        dq.removeLast();
        dq.pollFirst();
        dq.pollLast();

        System.out.println("After removals: " + dq);

        // ===== Occurrence removal =====
        dq.add(20);
        dq.add(20);
        dq.removeFirstOccurrence(20);
        dq.removeLastOccurrence(20);

        System.out.println("After occurrence removal: " + dq);

        // ===== Stack behavior =====
        dq.push(100); // addFirst
        System.out.println("After push: " + dq);

        dq.pop(); // removeFirst
        System.out.println("After pop: " + dq);

        // ===== Iterator =====
        Iterator<Integer> it = dq.iterator();
        System.out.print("Iterator output: ");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // ===== Convert to Array =====
        Object[] arr = dq.toArray();
        System.out.print("Array output: ");
        for (Object o : arr) {
            System.out.print(o + " ");
        }
        System.out.println();

        // ===== Clear =====
        dq.clear();
        System.out.println("After clear: " + dq);
    }
}

