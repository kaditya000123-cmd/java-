// // public void reverse() {
// //     Node curr =head;
// //     Node prev=null;
// //     Node next;
// //     while(curr !=null) {
// //         next=curr.next;
// //         curr.next=prev;
// //         curr.prev=head;
// //         prev=curr;
// //         curr=next;
// //     }
// //     head = prev;
// // }
// // public static void main(String[] args) {
// //     DoubleLL dll =new doubleLL();
// //     dll.addFirst(3);
// //      dll.addFirst(3);
// //       dll.addFirst(3);
// //      dll.print();
// //      dll.reverse();
// //      dll.print();
     
     

// // }
// public class DoublyLinkedList {

//     public static class Node {
//         int data;
//         Node next;
//         Node prev;

//         Node(int data) {
//             this.data = data;
//             this.next = null;
//             this.prev = null;
//         }
//     }

//     public static Node head;
//     public static Node tail;

//     public void addFirst(int data) {
//         Node newNode = new Node(data);

//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }

//         newNode.next = head;
//         head.prev = newNode;
//         head = newNode;
//     }

//     public void print() {
//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " <-> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     // correct reverse
//     public void reverse() {

//         Node curr = head;
//         Node prev = null;
//         Node next;

//         while (curr != null) {

//             next = curr.next;

//             curr.next = prev;
//             curr.prev = next;

//             prev = curr;
//             curr = next;
//         }

//         tail = head;
//         head = prev;
//     }

//     public static void main(String[] args) {

//         DoublyLinkedList dll = new DoublyLinkedList();

//         dll.addFirst(3);
//         dll.addFirst(2);
//         dll.addFirst(1);

//         System.out.println("Original List:");
//         dll.print();

//         dll.reverse();

//         System.out.println("Reversed List:");
//         dll.print();
//     }
// }