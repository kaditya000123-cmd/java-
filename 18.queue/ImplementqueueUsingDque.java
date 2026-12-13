// import java.util.*;
// public class ImplementqueueUsingDque {
//     Deque<Integer> deque = new LinkedList<>();
//     public void add(int data) {
//         deque.addLast(data);
//     }
//     public int remove () {
//         return deque.removeFirst();

//     }
//     public int peek () {
//         return deque.getFirst();
//     }
//     public static void main(String[] args) {
//        Queue q = new Queue();
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         System.out.println("peek= "+q.peek());
//         System.out.println("peek= "+q.remove());
//     System.out.println("peek= "+q.remove());
//     System.out.println("peek= "+q.remove());
    
//     }

    
// }

import java.util.*;

public class ImplementqueueUsingDque {

    Deque<Integer> deque = new LinkedList<>();

    public void add(int data) {
        deque.addLast(data);
    }

    public int remove() {
        return deque.removeFirst();
    }

    public int peek() {
        return deque.getFirst();
    }

    public static void main(String[] args) {

        ImplementqueueUsingDque q = new ImplementqueueUsingDque();

        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println("peek = " + q.peek());
        System.out.println("remove = " + q.remove());
        System.out.println("remove = " + q.remove());
        System.out.println("remove = " + q.remove());
    }
}