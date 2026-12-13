

public class sizeofarray  {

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
     public static int size;

    // Add node at first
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

    // Add node at last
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

    // Add node at middle / given index
    public void addMiddle(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
  Node newnode = new Node(data);
  size++;
  Node temp = head;
  int  i = 0 ;
  while(i < idx-1) {
    temp = temp.next;
    i++;
  }
  newnode.next = temp.next;
  temp.next=newnode;
        
        
    }

    // Print linked list
    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

           sizeofarray ll = new sizeofarray();


        ll.addFirst(2);
        ll.addFirst(1);

        ll.addLast(3);
        ll.addLast(4);

       
        ll.addMiddle(1, 5);

        ll.printList();
        System.out.println("Size = " + size);
    }
}