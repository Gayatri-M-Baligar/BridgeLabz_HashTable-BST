package com.bridgeLabz.BST;

// This program creates a Binary Search Tree and
// finds the total number of nodes using the size() method.

// Interface for Binary Search Tree Node.
interface INode1<T> {

    T getKey();

    void setLeft(INode1<T> left);

    void setRight(INode1<T> right);

    INode1<T> getLeft();

    INode1<T> getRight();
}

// Binary Node implementation.
class MyBinaryNode1<T extends Comparable<T>> implements INode1<T> {

    private T key;
    private INode1<T> left;
    private INode1<T> right;

    // Constructor to initialize the node.
    public MyBinaryNode1(T key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }

    @Override
    public T getKey() {
        return key;
    }

    @Override
    public void setLeft(INode1<T> left) {
        this.left = left;
    }

    @Override
    public void setRight(INode1<T> right) {
        this.right = right;
    }

    @Override
    public INode1<T> getLeft() {
        return left;
    }

    @Override
    public INode1<T> getRight() {
        return right;
    }
}

// Binary Search Tree implementation.
class MyBinarySearchTree1<T extends Comparable<T>> {

    private INode1<T> root;

    // Adds a node into the BST.
    public void add(T key) {

        root = addRecursive(root, key);
    }

    // Recursive method to insert a node.
    private INode1<T> addRecursive(INode1<T> current, T key) {

        if (current == null) {
            return new MyBinaryNode1<>(key);
        }

        if (key.compareTo(current.getKey()) < 0) {

            current.setLeft(addRecursive(current.getLeft(), key));

        } else if (key.compareTo(current.getKey()) > 0) {

            current.setRight(addRecursive(current.getRight(), key));
        }

        return current;
    }

    // Returns the total number of nodes.
    public int size() {

        return size(root);
    }

    private int size(INode1<T> node) {

        if (node == null) {
            return 0;
        }

        return 1 + size(node.getLeft()) + size(node.getRight());
    }

    // Displays the tree using inorder traversal.
    public void display() {

        System.out.println("Inorder Traversal");

        inorder(root);

        System.out.println();
    }

    private void inorder(INode1<T> node) {

        if (node == null) {
            return;
        }

        inorder(node.getLeft());

        System.out.print(node.getKey() + " ");

        inorder(node.getRight());
    }
}

// Driver class.
public class BinarySearchTreeUc2 {

    public static void main(String[] args) {

        MyBinarySearchTree1<Integer> bst = new MyBinarySearchTree1<>();

        // Adding all the nodes into the tree.
        bst.add(56);
        bst.add(30);
        bst.add(70);
        bst.add(22);
        bst.add(40);
        bst.add(60);
        bst.add(95);
        bst.add(11);
        bst.add(25);
        bst.add(65);

        // Display the tree.
        bst.display();

        // Print total number of nodes.
        System.out.println("Size of Binary Search Tree : " + bst.size());
    }
}