public class PrintInRange {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }


    public static Node insert(Node root, int val) {

        if (root == null) {
            return new Node(val);
        }

        if (root.data > val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }


    public static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }


    public static void printinrange(Node root, int k1, int k2) {

        if (root == null) {
            return;
        }


        if (root.data >= k1 && root.data <= k2) {

            printinrange(root.left, k1, k2);

            System.out.println(root.data);

            printinrange(root.right, k1, k2);

        } 
        else if (root.data < k1) {

            printinrange(root.right, k1, k2);

        } 
        else {

            printinrange(root.left, k1, k2);
        }
    }


    public static void main(String[] args) {

        int values[] = {5, 1, 3, 4, 2, 7};

        Node root = null;


        // Creating BST
        for (int value : values) {
            root = insert(root, value);
        }


        System.out.print("BST: ");
        inorder(root);

        System.out.println();


        System.out.println("Values between 2 and 5:");

        printinrange(root, 2, 5);
    }
}