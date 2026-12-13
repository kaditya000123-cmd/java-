
public class AddFirst {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    // addFirst method
    public void addFirst(int data) {

        // Step 1: Create new node
        Node newNode = new Node(data);

        // If linked list is empty
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // Step 2: newNode next = head
        newNode.next = head;

        // Step 3: head = newNode
        head = newNode;
    }

    // Print linked list
    public void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        AddFirst ll = new AddFirst();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);

        ll.print();
    }
}

