// // import java.util.LinkedList;
// // public class mergeSort {
// //     public Node getMid(Node head) {
// //         Node slow = head; 
// //         Node fast = head.next;
// //         while(fast != null && fast.next != null) {
// //             slow=slow.next;
// //             fast=fast.next.next;
// //         }
// //         return slow;
// //     }
// //     private Node merge(Node head1 , Node head2) {
// //         Node mergeLL = new node (-1);
// //         Node temp = mergeLL; 
// //         while (Node  head1 !=null && Node head2 ) {
// //             if(head1 != null && head2 != null) {
// //               temp.next=head1;
// //               head1 = head1.next;
// //             }else{
// //                 temp.next=head2;
// //                 head2=head2.next;
// //                 temp=temp.next;
// //             }return mergeLL.next;
// //         }
// //         public Node mergesort(Node head) {
// //             if(head == null || head.next == null) {
// //                 return head;
// //             }
// //             // find mid
// //             Node mid = getMid(head);
// //             //lefts right ms 
// //              Node righthead = mid.next;
// //              mid.next=null;
// //              Node Newleft = mergesort(head);
// //              Node Newright = mergesort(righthead);
// //              //merge
// //              return merge(Newleft, Newright);
// //         }
// //         public static void main(String[] args) {
// //             LinkedList ll = new LinkedList<>();
// //             ll.addFirst(1);
// //              ll.addFirst(2);
// //               ll.addFirst(3);
// //                ll.addFirst(4);
// //                 ll.addFirst(5);
// //                 ll.print();
// //                 ll.head= ll.mergesort(ll.head);
// //                 ll.print();
// //         }
// //     }
    
// // }


// public class mergeSort {

//     public static class Node {
//         int data;
//         Node next;

//         Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static Node head;

//     // Find middle
//     public Node getMid(Node head) {
//         Node slow = head;
//         Node fast = head.next;

//         while (fast != null && fast.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;
//         }

//         return slow;
//     }

//     // Merge two sorted lists
//     private Node merge(Node head1, Node head2) {

//         Node dummy = new Node(-1);
//         Node temp = dummy;

//         while (head1 != null && head2 != null) {

//             if (head1.data <= head2.data) {
//                 temp.next = head1;
//                 head1 = head1.next;
//             } else {
//                 temp.next = head2;
//                 head2 = head2.next;
//             }

//             temp = temp.next;
//         }

//         while (head1 != null) {
//             temp.next = head1;
//             head1 = head1.next;
//             temp = temp.next;
//         }

//         while (head2 != null) {
//             temp.next = head2;
//             head2 = head2.next;
//             temp = temp.next;
//         }

//         return dummy.next;
//     }

//     // Merge Sort
//     public Node mergeSort(Node head) {

//         if (head == null || head.next == null) {
//             return head;
//         }

//         // find mid
//         Node mid = getMid(head);

//         Node rightHead = mid.next;
//         mid.next = null;

//         Node left = mergeSort(head);
//         Node right = mergeSort(rightHead);

//         return merge(left, right);
//     }

//     // Add last
//     public void addLast(int data) {
//         Node newNode = new Node(data);

//         if (head == null) {
//             head = newNode;
//             return;
//         }

//         Node temp = head;
//         while (temp.next != null) {
//             temp = temp.next;
//         }

//         temp.next = newNode;
//     }

//     // Print list
//     public void print(Node head) {
//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     public static void main(String[] args) {

//         mergeSort ll = new mergeSort();

//         ll.addLast(5);
//         ll.addLast(3);
//         ll.addLast(4);
//         ll.addLast(1);
//         ll.addLast(2);

//         System.out.println("Original List:");
//         ll.print(head);

//         head = ll.mergeSort(head);

//         System.out.println("Sorted List:");
//         ll.print(head);
//     }
// }