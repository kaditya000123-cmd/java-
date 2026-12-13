public class findAndRemoveNthNodeFromEnd {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    // delete Nth node from end
    public void deleteNthFromEnd(int n) {

        // step 1: calculate size
        int size = 0;
        Node temp = head;

        while (temp != null) {
            temp = temp.next;
            size++;
        }

        // step 2: if first node to delete
        if (n == size) {
            head = head.next;
            return;
        }

        // step 3: find previous node
        int i = 1;
        int idxToFind = size - n;

        Node prev = head;

        while (i < idxToFind) {
            prev = prev.next;
            i++;
        }

        // step 4: delete node
        prev.next = prev.next.next;
    }

    // add last for testing
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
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

        findAndRemoveNthNodeFromEnd ll = new findAndRemoveNthNodeFromEnd();

        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

        System.out.println("Original List:");
        ll.print();

        ll.deleteNthFromEnd(2);

        System.out.println("After removing 2nd node from end:");
        ll.print();
    }
}