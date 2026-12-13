// import java.util.LinkedList;
// public class javaCollectionFramework {
//     public static void main(String[] args) {
//         //create 
//         LinkedList<Integer> ll = new LinkedList<>();
//         // add
//         ll.addLast(1);
//         ll.addLast(2);
//         ll.addFirst(0);
//         System.out.println(ll);
//         // remove
//         ll.removeLast();
//         ll.removeFirst();
//         System.out.println(ll);
//     }
// }

import java.util.LinkedList;
public class javaCollectionFramework{
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(1);
        ll.add(2);
        ll.add(3);
        System.out.println(ll);
        ll.removeFirst();
        System.out.println(ll);
    }
}