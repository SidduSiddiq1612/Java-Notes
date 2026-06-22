package Day14;
import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // ===== Insertion =====
        pq.add(30);
        pq.offer(10);
        pq.add(20);
        pq.offer(40);

        System.out.println("PriorityQueue: " + pq);

        // ===== Access methods =====
        System.out.println("peek(): " + pq.peek());
        System.out.println("element(): " + pq.element());

        // ===== Removal methods =====
        System.out.println("poll(): " + pq.poll());
        System.out.println("PriorityQueue: " + pq);

        System.out.println("remove(): " + pq.remove());
        

        System.out.println("After removals: " + pq);

        // ===== Collection methods =====
        System.out.println("Contains 20? " + pq.contains(20));
        System.out.println("Size: " + pq.size());
        System.out.println("Is Empty? " + pq.isEmpty());

        // remove specific object
        pq.remove(20);
        System.out.println("After remove(20): " + pq);

        // ===== Iterator =====
        Iterator<Integer> it = pq.iterator();           
        System.out.print("Iterator output: ");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // ===== Convert to Array =====
        Object[] arr = pq.toArray();
        System.out.print("Array: ");
        for (Object o : arr) {
            System.out.print(o + " ");
        }
        System.out.println();

        // ===== Clear =====
        pq.clear();
        System.out.println("After clear: " + pq);
    }
}
