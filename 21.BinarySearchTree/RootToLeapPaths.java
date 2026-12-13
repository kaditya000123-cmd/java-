import java.util.ArrayList;

public class RootToLeapPaths {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }


    public static void printpath(ArrayList<Integer> path) {

        for(int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + " -> ");
        }

        System.out.println("null");
    }


    public static void printRoot2leaf(Node root, ArrayList<Integer> path) {

        if(root == null) {
            return;
        }

        path.add(root.data);


        // leaf node
        if(root.left == null && root.right == null) {
            printpath(path);
        }


        printRoot2leaf(root.left, path);
        printRoot2leaf(root.right, path);


        // backtracking
        path.remove(path.size()-1);
    }


    public static void main(String[] args) {

        // Creating tree

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);


        printRoot2leaf(root, new ArrayList<>());
    }
}