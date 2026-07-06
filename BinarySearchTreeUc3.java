package com.bridgeLabz.BST;

// This program creates a Binary Search Tree
// and searches for a given value using recursion.

// Interface for Binary Tree Node.
interface INode2<T> {

    T getKey();

    void setLeft(INode2<T> left);

    void setRight(INode2<T> right);

    INode2<T> getLeft();

    INode2<T> getRight();
}

// Binary Node implementation.
class MyBinaryNode2<T extends Comparable<T>> implements INode2<T> {

    private T key;
    private INode2<T> left;
    private INode2<T> right;

    // Constructor to initialize the node.
    public MyBinaryNode2(T key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }

    @Override
    public T getKey() {
        return key;
    }

    @Override
    public void setLeft(INode2<T> left) {
        this.left = left;
    }

    @Override
    public void setRight(INode2<T> right) {
        this.right = right;
    }

    @Override
    public INode2<T> getLeft() {
        return left;
    }

    @Override
    public INode2<T> getRight() {
        return right;
    }
}

// Binary Search Tree implementation.
class MyBinarySearchTree2<T extends Comparable<T>> {

    private INode2<T> root;

    // Adds a node into the tree.
    public void add(T key) {
        root = addRecursive(root, key);
    }

    // Recursive method to insert nodes.
    private INode2<T> addRecursive(INode2<T> current, T key) {

        if (current == null) {
            return new MyBinaryNode2<>(key);
        }

        if (key.compareTo(current.getKey()) < 0) {

            current.setLeft(addRecursive(current.getLeft(), key));

        } else if (key.compareTo(current.getKey()) > 0) {

            current.setRight(addRecursive(current.getRight(), key));
        }

        return current;
    }

    // Searches for a value in the tree.
    public boolean search(T key) {

        return searchRecursive(root, key);
    }

    // Recursive search method.
    private boolean searchRecursive(INode2<T> current, T key) {

        if (current == null) {
            return false;
        }

        if (current.getKey().compareTo(key) == 0) {
            return true;
        }

        if (key.compareTo(current.getKey()) < 0) {

            return searchRecursive(current.getLeft(), key);

        } else {

            return searchRecursive(current.getRight(), key);
        }
    }
}

// Driver class.
public class BinarySearchTreeUc3 {

    public static void main(String[] args) {

        MyBinarySearchTree2<Integer> bst = new MyBinarySearchTree2<>();

        // Creating the Binary Search Tree.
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

        int searchValue = 63;

        // Search for the given value.
        if (bst.search(searchValue)) {
            System.out.println(searchValue + " is present in the Binary Search Tree.");
        } else {
            System.out.println(searchValue + " is not present in the Binary Search Tree.");
        }
    }
}