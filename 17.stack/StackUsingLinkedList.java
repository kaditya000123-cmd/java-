public class StackUsingLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Stack class
    static class Stack {
        private Node head = null;

        // Check if stack is empty
        public boolean isEmpty() {
            return head == null;
        }

        // Push operation
       public void push(int data) {
    Node newNode = new Node(data);

    if (isEmpty()) {
        head = newNode;
        return;
    }

    newNode.next = head;
    head = newNode;
}
        // Pop operation
        public int pop() {
            if (isEmpty()) {
                return -1;
            }

            int top = head.data;
            head = head.next;
            return top;
        }

        // Peek operation
        public int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty!");
                return -1;
            }

            return head.data;
        }
    }

    // Driver code
    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        while (! s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
        }
    }
