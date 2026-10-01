
// public class search {
//     public static class node {
//         int data;
//         node next;

//         public node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static node head;
//     public static node tail;
//     public static int size;

//     // Add at beginning
//     public void addFirst(int data) {
//         node newNode = new node(data);
//         size++;

//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }

//         newNode.next = head;
//         head = newNode;
//     }

//     // Add at end
//     public void addLast(int data) {
//         node newNode = new node(data);
//         size++;

//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }

//         tail.next = newNode;
//         tail = newNode;
//     }

//     // Add at index
//     public void add(int idx, int data) {
//         if (idx == 0) {
//             addFirst(data);
//             return;
//         }

//         node newNode = new node(data);
//         size++;

//         node temp = head;
//         int i = 0;

//         while (i < idx - 1) {
//             temp = temp.next;
//             i++;
//         }

//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     // Remove first
//     public int removeFirst() {
//         if (size == 0) {
//             System.out.println("Linked List is empty");
//             return Integer.MIN_VALUE;
//         }

//         if (size == 1) {
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }

//         int val = head.data;
//         head = head.next;
//         size--;

//         return val;
//     }

//     // Remove last
//     public int removeLast() {
//         if (size == 0) {
//             System.out.println("Linked List is empty");
//             return Integer.MIN_VALUE;
//         }

//         if (size == 1) {
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }

//         node prev = head;

//         for (int i = 0; i < size - 2; i++) {
//             prev = prev.next;
//         }

//         int val = tail.data;
//         prev.next = null;
//         tail = prev;
//         size--;

//         return val;
//     }

//     // Print list
//     public void print() {
//         if (head == null) {
//             System.out.println("null");
//             return;
//         }

//         node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }
//     public int search(int key) {
//     node temp = head;
//     int index = 0;

//     while (temp != null) {
//         if (temp.data == key) {
//             return index; // key found
//         }

//         temp = temp.next;
//         index++;
//     }

//     return -1; // key not found
// }

//    public static void main(String[] args) {

//     search ll = new search();

//     ll.addFirst(2);
//     ll.addFirst(1);
//     ll.addLast(4);
//     ll.addLast(5);
//     ll.add(2, 3);

//     ll.print();

//     System.out.println("Index of 3 = " + ll.search(3));
//     System.out.println("Index of 10 = " + ll.search(10));
// }
// }