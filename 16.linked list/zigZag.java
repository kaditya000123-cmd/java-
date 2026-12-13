// import java.util.LinkedList;
// public class zigZag {
//     public void zigzag() {
//         // find mid 
//         Node slow = head;
//         Node fast = head.next;

//         while(fast != null && fast.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         Node mid = slow;
//         // reverse 2nd haff
//          Node curr = mid.next;
//          mid.next=null;
//          Node Next;
//     }
//     Node left =  head;
//     Node right = prev;
//     Node NextL,NextR;
//     // alt merge - zig zag merge

//     while(left != null && right != null) {
//         nextL=left.next;
//         left.next=right;
//         nextR = right.next;
//         right.next=NextL;
//         left = NextL;
//         right = NextR;
//     }
//     public static void main(String[] args) {
//         LinkedList ll = new LinkedList<>();
//         ll.addLast(1);
//          ll.addLast(2);
//           ll.addLast(3);
//            ll.addLast(4);
//             ll.addLast(5);
//             ll.print();
//             ll.zigzag();
//             ll.print();
//     }
// }

public class zigZag {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;

    // find middle
    public Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // reverse linked list
    public Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    // zigzag reorder
    public void zigzag() {

        if (head == null || head.next == null) {
            return;
        }

        // step 1: find mid
        Node mid = getMid(head);

        // step 2: reverse second half
        Node right = reverse(mid.next);
        mid.next = null;

        Node left = head;
        Node nextL, nextR;

        // step 3: merge alternately
        while (left != null && right != null) {

            nextL = left.next;
            nextR = right.next;

            left.next = right;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }

    // add last
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // print list
    public void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        zigZag ll = new zigZag();

        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

        System.out.println("Original List:");
        ll.print();

        ll.zigzag();

        System.out.println("ZigZag List:");
        ll.print();
    }
}