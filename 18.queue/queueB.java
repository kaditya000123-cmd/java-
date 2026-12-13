// // import java.util.Queue;

// // public class QueueUsingLinkedList {
// //     static class  Node{
// //         int data;
// //         Node next;
// //         Node (int data) {
// //             this.data=data;
// //             this.next=null;
// //             Node(int data) {
// //                 this.data=data;
// //                 this.next=null;
// //             }
// //         }
// //         static class queue{
// //             static Node head = null;
// //             static Node tail = null;
// //             public static boolean isEmpty() {
// //                 return head == null & tail == null;
// //             }
// //             //add 
// //             public static void add(int data) {
// //                 Node newNode = new Node(data);
// //                 if(head == null) {
// //                     head = tail=newNode;
// //                     return;
// //                 }
// //                 tail.next = newNode;
// //                 return;
// //             }
// //             tail.next = newNode;
// //             tail= newNode;
// //         }
// //         //remove
// //         public static int remove () {
// //             if(isEmpty()) {
// //                 System.out.println("empty queue");
// //                 return -1;
// //             }
// //             int front = head.data;
// //             //single element 
// //             if(tail == head) {
// //                 tail = head= null;
// //             }else{
// //                 head = head.next;
// //             }
// //             return front;
// //         }
// //         //peek
// //     }
// // }



// // public class QueueUsingLinkedList {

// //     static class Node {
// //         int data;
// //         Node next;

// //         Node(int data) {
// //             this.data = data;
// //             this.next = null;
// //         }
// //     }

// //     static class Queue {
// //         static Node head = null;
// //         static Node tail = null;

// //         public static boolean isEmpty() {
// //             return head == null && tail == null;
// //         }

// //         // Add
// //         public static void add(int data) {
// //             Node newNode = new Node(data);

// //             if (isEmpty()) {
// //                 head = tail = newNode;
// //                 return;
// //             }

// //             tail.next = newNode;
// //             tail = newNode;
// //         }

// //         // Remove
// //         public static int remove() {
// //             if (isEmpty()) {
// //                 System.out.println("Queue is empty");
// //                 return -1;
// //             }

// //             int front = head.data;

// //             if (head == tail) { // single element
// //                 head = tail = null;
// //             } else {
// //                 head = head.next;
// //             }

// //             return front;
// //         }

// //         // Peek
// //         public static int peek() {
// //             if (isEmpty()) {
// //                 System.out.println("Queue is empty");
// //                 return -1;
// //             }

// //             return head.data;
// //         }
// //     }

// //     public static void main(String[] args) {
// //         Queue q = new Queue();

// //         q.add(1);
// //         q.add(2);
// //         q.add(3);

// //         while (!q.isEmpty()) {
// //             System.out.println(q.peek());
// //             q.remove();
// //         }
// //     }
// // }












// // import java.util.Queue;
// // import java.util.Stack;
// // import java.util.LinkedList;
// // public class queueB{
// //     static class stack {
// //         static Queue<Integer> q1 = new LinkedList();
// //         static Queue<Integer> q2 = new LinkedList();
// //         public static boolean isEmpty() {
// //             return q1.isEmpty() && q2.isEmpty();
// //         }
// //         public static void push (int data) {
// //             if(! q1.isEmpty()) {
// //                 q1.add(data);
// //             }else{
// //                 q2.add(data);
// //             }
// //         }
// //         public static void pop() {
// //             if(isEmpty()) {
// //                 System.out.println("empty stack");
// //                 return;
// //             }
// //             int top=-1;
// //             //case 1
// //             if(!q1.isEmpty()) {
// //                 while(!q1.isEmpty()) {
// //                     top= q1.remove();
// //                     if(q1.isEmpty()) {
// //                         break;
// //                     }
// //                     q2.add(top);
// //                 }
// //                 //case 2
// //                 while(!q2.isEmpty()) {
// //                     top = q2.remove();
// //                     if(q2.isEmpty()) {
// //                         break;
// //                     }
// //                     q1.add(top);
// //                 }
                
// //             }
// //             return top;
// //         }

// //         public static int peek() {
// //             if(isEmpty()) {
// //                 System.out.println("empty stack");
// //                 return  -1;
// //             }
// //             int top=-1;
// //             // case 1
// //             if(!q1.isEmpty()) {
// //                 top=q1.remove();
// //                 q2.add(top);
// //             }else{
// //                 //case 2
// //                 while (!q2.remove()) {
// //                     top=q2.remove();
// //                     q1.add(top);
// //                 }
// //             }
// //         }
// //         public static void main(String[] args) {
// //             Stack s = new Stack<>();
// //             s.push(1);
// //             s.push(2);
// //             s.push(3);
// //             while(!s.isEmpty()) {
// //                 System.out.println(s.peek());
// //                 s.pop();
// //             }
// //         }
// //     }
// // }
// import java.util.LinkedList;
// import java.util.Queue;

// public class queueB {
//     // Renamed to 'Stack' (capitalized) to follow convention
//     static class Stack {
//         // Corrected capitalization to Queue
//         static Queue<Integer> q1 = new LinkedList<>();
//         static Queue<Integer> q2 = new LinkedList<>();

//         // Check if the stack is empty
//         public static boolean isEmpty() {
//             return q1.isEmpty() && q2.isEmpty();
//         }

//         // Push data to the non-empty queue (O(1) time complexity)
//         public static void push(int data) {
//             if (!q1.isEmpty()) {
//                 q1.add(data);
//             } else {
//                 q2.add(data);
//             }
//         }

//         // Corrected from main to pop() (O(N) time complexity)
//         public static int pop() {
//             if (isEmpty()) {
//                 System.out.println("Empty stack");
//                 return -1;
//             }
//             int top = -1;

//             // Case 1: Elements are in q1, shift all but the last to q2
//             if (!q1.isEmpty()) {
//                 while (!q1.isEmpty()) {
//                     top = q1.remove(); // Added missing parentheses
//                     if (q1.isEmpty()) {
//                         break; // 'top' holds the last inserted element
//                     }
//                     q2.add(top);
//                 }
//             } else { 
//                 // Case 2: Elements are in q2, shift all but the last to q1
//                 while (!q2.isEmpty()) {
//                     top = q2.remove();
//                     if (q2.isEmpty()) {
//                         break; // 'top' holds the last inserted element
//                     }
//                     q1.add(top);
//                 }
//             }
//             return top; 
//         }

//         // Peek the top element without removing it (O(N) time complexity)
//         public static int peek() {
//             if (isEmpty()) {
//                 System.out.println("Empty stack");
//                 return -1;
//             }
//             int top = -1;

//             // Case 1: Elements are in q1, shift all to q2 and record the last one
//             if (!q1.isEmpty()) {
//                 while (!q1.isEmpty()) {
//                     top = q1.remove();
//                     q2.add(top);
//                 }
//             } else { 
//                 // Case 2: Elements are in q2, shift all to q1 and record the last one
//                 while (!q2.isEmpty()) {
//                     top = q2.remove();
//                     q1.add(top);
//                 }
//             }
//             return top;
//         }
//     }

//     public static void main(String[] args) {
//         // Instantiating our custom static Stack class
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         // Expected print out order: 3, 2, 1 (Last In, First Out)
//         while (!s.isEmpty()) {
//             System.out.println("Top element: " + s.peek());
//             System.out.println("Popped element: " + s.pop());
//             System.out.println("-----------------");
//         }
//     }
// }
