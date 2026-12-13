import java.util.*;
import java.util.LinkedList;

public class StackAndQueueUSingDqueue {
    static class Stack {
        Deque<Integer> deque = new LinkedList<>();

        public void push(int data) {
            deque.addFirst(data);
        }

        public int pop() {
            return deque.removeFirst();
        }

        public int peek() {
            return deque.getFirst();
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(1);
        s.push(2);
        s.push(3);

        System.out.println("peek = " + s.peek());
        System.out.println("pop = " + s.pop());
        System.out.println("pop = " + s.pop());
        System.out.println("pop = " + s.pop());
    }
}