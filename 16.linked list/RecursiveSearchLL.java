public class RecursiveSearchLL {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // Add First
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    // Add Last
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    // Add at Index
    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;

        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Print Linked List
    public void print() {
        if (head == null) {
            System.out.println("null");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Recursive Helper Function
    private int helper(Node head, int key) {

        // Base Case
        if (head == null) {
            return -1;
        }

        // Key Found
        if (head.data == key) {
            return 0;
        }

        // Recursive Call
        int idx = helper(head.next, key);

        if (idx == -1) {
            return -1;
        }

        return idx + 1;
    }

    // Recursive Search Function
    public int recSearch(int key) {
        return helper(head, key);
    }

    public static void main(String[] args) {

        RecursiveSearchLL ll = new RecursiveSearchLL();

        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.add(2, 3);

        System.out.println("Linked List:");
        ll.print();

        System.out.println("Index of 3 = " + ll.recSearch(3));
        System.out.println("Index of 5 = " + ll.recSearch(5));
        System.out.println("Index of 10 = " + ll.recSearch(10));
    }
}