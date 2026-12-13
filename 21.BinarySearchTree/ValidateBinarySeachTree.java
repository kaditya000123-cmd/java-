public class ValidateBinarySeachTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }
    public static boolean isvalidbst(Node root ,  Node min, Node max) {
        if(root == null ) {
            return true;
        }
        if(min != null && root.data <= min.data) {
            return false;
        }else if(max != null && root.data >= max.data) {
            return false;
        }
        return isvalidbst(root.left, min, root) && isvalidbst(root.right, root, max);
    }
    public static void main(String[] args) {

        // Creating a valid BST

        Node root = new Node(8);

        root.left = new Node(5);
        root.right = new Node(10);

        root.left.left = new Node(3);
        root.left.right = new Node(6);

        root.right.right = new Node(11);


        if(isvalidbst(root, null, null)) {
            System.out.println("Valid Binary Search Tree");
        } else {
            System.out.println("Not a Valid Binary Search Tree");
        }
    }
}
    
