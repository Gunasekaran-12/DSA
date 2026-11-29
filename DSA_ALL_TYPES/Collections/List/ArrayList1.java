package Collections.List;

import java.util.*;

public class ArrayList1 {
    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        // int n = s.nextInt();
        // for (int i = 0; i < n; i++) {
        //     list.add(s.nextInt());
        // }

        // ADD

        list.add(10);
        list.add(10);
        list.add(40);
        list.add(20);
        list.add(50);
        list.add(30);

        list.sort((a, b) -> Integer.compare(a, b)); // sort Ascending

        list.add(50);

        // list.add(1,70);
        // list.remove(Integer.valueOf(70));

        list.add(1,70);
        list.remove(1);

        // list.set(5,70);
        // list.set(5,60);

        System.out.println(list.contains(60));

        System.out.println(list.indexOf(50));
        System.out.println(list.lastIndexOf(50));

        System.out.println(list.isEmpty());

        for(int x : list) {
            System.out.println(x);
        }

        Collections.sort(list);
        Collections.sort(list, Collections.reverseOrder());
        Collections.reverse(list);


        System.out.println(list.get(2));

         // 12. FIRST AND LAST
        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        // clear
        // list.clear();

        System.out.println(list);

    }
}
