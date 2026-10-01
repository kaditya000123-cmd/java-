// class Node {
//     int data;
//     Node next;

//     Node(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }

// public class AddMiddle {

//     Node head;

//     // add at beginning
//     public void addFirst(int data) {

//         Node newNode = new Node(data);

//         newNode.next = head;
//         head = newNode;
//     }

//     // add in middle
//     public void addMiddle(int idx, int data) {

//         if (idx == 0) {
//             addFirst(data);
//             return;
//         }

//         Node newNode = new Node(data);
//         Node temp = head;

//         int i = 0;

//         while (i < idx - 1) {
//             temp = temp.next;
//             i++;
//         }

//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     // print list
//     public void print() {

//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     public static void main(String[] args) {

//         AddMiddle ll = new AddMiddle();

//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addFirst(3);

//         ll.addMiddle(1, 9);

//         ll.print();
//     }
// }