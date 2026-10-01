
// // public class DiameterOfATree {
// //     static class Node{
// //         int data;
// //         Node left,right;
// //         public Node (int data) {
// //             this.data=data;
// //             this.left=null;
// //             this.right=null;

// //         }
// //     }
// //     public static int height(Node root) {
// //         if(root == null) {
// //             return 0;
// //         }
// //         int leftheight=height(root.left);
// //         int rightheight=height(root.right);
// //         return Math.max(leftheight, leftheight)+1;
// //     }

// //     public static int count (Node root) {
// //         if(root == null) {
// //             return 0;
// //         }
// //         int leftCount = count(root.left);
// //         int rightCount = count(root.right);
// //         return leftCount+rightCount+1;
// //     }
// //     public static int diameter(Node root) {
// //     if (root == null) {
// //         return 0;
// //     }

// //     int leftDiam = diameter(root.left);
// //     int rightDiam = diameter(root.right);

// //     int leftHeight = height(root.left);
// //     int rightHeight = height(root.right);

// //     int selfDiam = leftHeight + rightHeight + 1;

// //     return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
// // }
// //     public static void main(String args[]) {
// //         Node root = new Node(1);
// //         root.left = new Node(2);
// //         root.right = new Node(3);
// //         root.left.left =new Node(4);
// //         root.left.right = new Node(5);
// //         root.right.left = new Node(6);
// //         root.right.right = new Node(7);
// //         System.out.println(diameter(root));
// //     }
// // }








// public class DiameterOfATree {

//     static class Node {
//         int data;
//         Node left, right;

//         Node(int data) {
//             this.data = data;
//         }
//     }

//     static class info {
//         int diam;
//         int height;

//         public info(int diam, int height) {
//             this.diam = diam;
//             this.height = height;
//         }
//     }

//     public static info diameter(Node root) {
//         if (root == null) {
//             return new info(0, 0);
//         }

//         info leftinfo = diameter(root.left);
//         info rightinfo = diameter(root.right);

//         int height = Math.max(leftinfo.height, rightinfo.height) + 1;

//         int selfDiam = leftinfo.height + rightinfo.height + 1;

//         int diam = Math.max(
//                 selfDiam,
//                 Math.max(leftinfo.diam, rightinfo.diam)
//         );

//         return new info(diam, height);
//     }

//     public static void main(String args[]) {
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         System.out.println(diameter(root).diam);
//     }
// }