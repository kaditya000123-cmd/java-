// priority queue in jcf
// add ()  0(logn)
//remove () olog(n)
//peek() 0(1)

// priority queue <Integer> pq = new priority queue <> ()
// priority queue <Integer> pq = new priority queue <> (comparator.reverseKOrder)

// import java.util.PriorityQueue;
// public class Heaps{
//     public static void main(String[] args) {
//         PriorityQueue<Integer> pq = new PriorityQueue<>();
//         pq.add(3);
//         pq.add(4);
//         pq.add(1);
//         pq.add(7);

//         while (!pq.isEmpty()) {
//             System.out.print(pq.peek());
//             pq.remove();
//         }
//     }
// }



// import java.util.Comparator;
// import java.util.PriorityQueue;
// public class Heaps{
//     public static void main(String[] args) {
//         PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
//         pq.add(3);
//         pq.add(4);
//         pq.add(1);
//         pq.add(7);

//         while (!pq.isEmpty()) {
//             System.out.print(pq.peek());
//             pq.remove();
//         }
//     }
// }




// import java.util.PriorityQueue;
// public class Heaps{
//     public class student implements Comparable<student> {
//         String name;
//         int rank;
//         public student (String name,int rank) {
//             this.name=name;
//             this.rank=rank;
//         }
//         @Override
//         public int compareTo(student s2) {
//             return this.rank - s2.rank;
//         }
//     }
//     public static void main(String[] args) {
        
//         PriorityQueue<Integer> pq = new PriorityQueue<>();
//         pq.add(3);
//         pq.add(4);
//         pq.add(1);
//         pq.add(7);
//         while (!pq.isEmpty()) {
//              System.out.print(pq.peek());
//            pq.remove();

//     }
// }
// }

// import java.util.PriorityQueue;

// public class Heaps {

//     static class Student implements Comparable<Student> {
//         String name;
//         int rank;

//         public Student(String name, int rank) {
//             this.name = name;
//             this.rank = rank;
//         }

//         @Override
//         public int compareTo(Student s2) {
//             return this.rank - s2.rank; // ascending order
//         }
//     }

//     public static void main(String[] args) {

//         PriorityQueue<Student> pq = new PriorityQueue<>();

//         pq.add(new Student("A", 4));
//         pq.add(new Student("B", 5));
//         pq.add(new Student("C", 2));
//         pq.add(new Student("D", 12));

//         while (!pq.isEmpty()) {
//             System.out.println(pq.peek().name + " -> " + pq.peek().rank);
//             pq.remove();
//         }
//     }
// }




import java.util.Comparator;
import java.util.PriorityQueue;

public class Heaps {

    static class Student implements Comparable<Student> {
        String name;
        int rank;

        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) {
            return this.rank - s2.rank; // ascending order
        }
    }

    public static void main(String[] args) {

        PriorityQueue<Student> pq = new PriorityQueue<>(Comparator.reverseOrder());

        pq.add(new Student("A", 4));
        pq.add(new Student("B", 5));
        pq.add(new Student("C", 2));
        pq.add(new Student("D", 12));

        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name + " -> " + pq.peek().rank);
            pq.remove();
        }
    }
}


