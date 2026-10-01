/*

Binary search tree (Bst)
a. left subtree nodes < Root
b. right subtree nodes > Root 
c. left & right subtree are also BST WITH NO dublicates.

special property 
Inorder traversal of bst gives a sorted sequences


strategy
most problem will be solved using recursion that is by dividing into subproblem handing recursive calls on subtrees.



for (int i = 0; i < values.length; i++) {
    root = insert(root, values[i]);
}


for (int value : values) {
    root = insert(root, value);
}

*/