

// class Node {
//     int data;
//     Node next;

//     Node(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }

// public class Print {

//     Node head;

//     // add at beginning
//     public void addfirst(int data) {

//         Node newNode = new Node(data);

//         if (head == null) {
//             head = newNode;
//             return;
//         }

//         newNode.next = head;
//         head = newNode;
//     }

//     // print linked list
//     public void print() {

//         Node temp = head;

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     public static void main(String[] args) {

//         Print ll = new Print();

//         ll.addfirst(2);
//         ll.print();

//         ll.addfirst(1);
//         ll.print();

//         ll.addfirst(3);
//         ll.print();

//         ll.addfirst(4);
//         ll.print();
//     }
// }