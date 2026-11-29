package Collections.List;

import java.util.*;


// javac -d . Collections\List\LinkedList1.java
// java Collections.List.LinkedList1

public class LinkedList1 {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // ADD
        list.add(10);
        list.add(20);
        list.add(30);

        // ADD FIRST AND LAST
        list.addFirst(5);
        list.addLast(40);

        // GET
        System.out.println(list.get(2));
        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        // UPDATE
        list.set(1, 15);

        // REMOVE
        // list.remove();          // Remove first
        // list.removeFirst();
        // list.removeLast();
        // list.remove(Integer.valueOf(30));

        // SEARCH
        System.out.println(list.contains(20));
        System.out.println(list.indexOf(20));

         // SIZE
        System.out.println("Size : " + list.size());

        //  // LOOP
        // for (int x : list) {
        //     System.out.println(x);
        // }


        // QUEUE OPERATIONS
        list.offer(50);
        list.offer(60);

        System.out.println(list.peek()); // Look at first element and won't remove it
        System.out.println(list.poll()); // Look at first element and remove it

        System.out.println(list);

    }
}
