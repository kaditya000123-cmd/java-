// // public class doublyLinkedlist {
// //    int data;
// //    int next;
// //    int prev;
// //    public Node (int data) {
// //     this.data=data;
// //     this.next=null;
// //     this.prev=null;
// //    }
// // }
// // public static Node head;
// // public static Node tail;
// // public static int size;

// // // add
// // public void AddFirst(int data) {
// //     Node newNode = new node(data);
// //     size++;
// //     if(head==null) {
// //         head = tail= new Node;
// //         return;
// //     }
// //     //print
// //     public void print() {
// //         Node temp=head;
// //         while(temp!=null) {
// //             System.out.print(temp.daat+ "<->");
// //             temp= temp.next;
// //         }
// //         System.out.println("null");
// //     }
// //     //remove
// //     public int removeFirst() {
// //         if(head==null) {
// //             System.out.println("dLL is empty");
// //             return Integer.MIN_VALUE;
// //         }
// //         if(size ==1) {
// //             int val=head.data;
// //             head=tail=null;
// //             size--;
// //             return val;
// //         }
// //         int val = head.data;
// //         head .prev=null;
// //         size--;
// //         return val;
// //     }
// //     public static void main(String[] args) {
// //         DoubleLL dll = new doublyLinkedlist();
// //         dll.addFisrt(3);
// //         dll.addFisrt(2);
// //         dll.addFisrt(1);
// //         dll.removeFirst();
// //         dll.print();
// //         System.out.println(dll.size);
// //     }
// // }

// public class DoublyLinkedList {

//     public static class Node {
//         int data;
//         Node next;
//         Node prev;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//             this.prev = null;
//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public static int size;

//     // Add First
//     public void addFirst(int data) {
//         Node newNode = new Node(data);
//         size++;

//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }

//         newNode.next = head;
//         head.prev = newNode;
//         head = newNode;
//     }

//     // Print
//     public void print() {
//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " <-> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     // Remove First
//     public int removeFirst() {

//         if (head == null) {
//             System.out.println("DLL is empty");
//             return Integer.MIN_VALUE;
//         }

//         int val = head.data;

//         if (size == 1) {
//             head = tail = null;
//             size = 0;
//             return val;
//         }

//         head = head.next;
//         head.prev = null;
//         size--;

//         return val;
//     }

//     public static void main(String[] args) {

//         DoublyLinkedList dll = new DoublyLinkedList();

//         dll.addFirst(3);
//         dll.addFirst(2);
//         dll.addFirst(1);

//         dll.print();

//         dll.removeFirst();

//         dll.print();

//         System.out.println("Size = " + size);
//     }
// }