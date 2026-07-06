package com.bridgeLabz.BST;


interface INode<T> {
// This program creates a Binary Search Tree by
// inserting 56, 30 and 70.
// Interface for Binary Search Tree Node.
    T getKey();

    void setLeft(INode<T> left);

    void setRight(INode<T> right);

    INode<T> getLeft();

    INode<T> getRight();
}

// Binary Node implementation.
class MyBinaryNode<T extends Comparable<T>> implements INode<T> {

    private T key;
    private INode<T> left;
    private INode<T> right;

    // Constructor to initialize the node.
    public MyBinaryNode(T key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }

    @Override
    public T getKey() {
        return key;
    }

    @Override
    public void setLeft(INode<T> left) {
        this.left = left;
    }

    @Override
    public void setRight(INode<T> right) {
        this.right = right;
    }

    @Override
    public INode<T> getLeft() {
        return left;
    }

    @Override
    public INode<T> getRight() {
        return right;
    }
}

// Binary Search Tree implementation.
class MyBinarySearchTree<T extends Comparable<T>> {

    private INode<T> root;

    // Adds a node into the BST.
    public void add(T key) {

        root = addRecursive(root, key);
    }

    // Recursive method to insert a node.
    private INode<T> addRecursive(INode<T> current, T key) {

        if (current == null) {
            return new MyBinaryNode<>(key);
        }

        if (key.compareTo(current.getKey()) < 0) {

            current.setLeft(addRecursive(current.getLeft(), key));

        } else if (key.compareTo(current.getKey()) > 0) {

            current.setRight(addRecursive(current.getRight(), key));
        }

        return current;
    }

    // Prints the tree using Inorder Traversal.
    public void display() {

        System.out.println("Inorder Traversal");

        inorder(root);

        System.out.println();
    }

    private void inorder(INode<T> node) {

        if (node == null) {
            return;
        }

        inorder(node.getLeft());

        System.out.print(node.getKey() + " ");

        inorder(node.getRight());
    }
}

// Driver class.
public class BinarySearchTreeUc1 {

    public static void main(String[] args) {

        MyBinarySearchTree<Integer> bst = new MyBinarySearchTree<>();

        // Adding root node.
        bst.add(56);

        // Adding left child.
        bst.add(30);

        // Adding right child.
        bst.add(70);

        // Display the tree.
        bst.display();
    }
}