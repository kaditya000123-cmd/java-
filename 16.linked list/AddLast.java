class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class AddLast {

    Node head = null;
    Node tail = null;

    // Add node at last
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    // Print linked list
    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        AddLast ll = new AddLast();

        ll.addLast(2);
        ll.addLast(1);
        ll.addLast(3);
        ll.addLast(4);

        ll.printList();
    }
}