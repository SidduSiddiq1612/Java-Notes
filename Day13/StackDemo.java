package Day13;

import java.util.*;

public class StackDemo {
    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();

        // push
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(30);

        System.out.println(s);

        // peek
        System.out.println(s.peek());

        // pop
        System.out.println(s.pop());

        // search -- gives position of element
        System.out.println(s.search(20));

        // empty
        System.out.println(s.empty());

        // clear
        s.clear();
        System.out.println(s);
    }
}

