
public class revesre {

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

    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public void reverse() {
        Node prev = null;
        Node curr =  tail=head;
        Node next;

        tail = head;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    public void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "  ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        revesre ll = new revesre();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);

        System.out.println("Original List:");
        ll.print();

        ll.reverse();

        System.out.println("Reversed List:");
        ll.print();
    }
}