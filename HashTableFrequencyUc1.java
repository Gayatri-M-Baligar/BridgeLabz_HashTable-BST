// This program finds the frequency of each word in a sentence
// using a Hash Table implemented with Linked List.
package com.bridgeLabz.HashTable_BST;
class MyMapNode {

    String key;
    int value;
    MyMapNode next;

    // Constructor to initialize key and value.
    public MyMapNode(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

// Linked List implementation for storing nodes.
class MyLinkedList {

    MyMapNode head;

    // Adds a new node or updates the existing node.
    public void add(String key) {

        MyMapNode temp = head;

        while (temp != null) {

            if (temp.key.equals(key)) {
                temp.value++;
                return;
            }

            temp = temp.next;
        }

        MyMapNode newNode = new MyMapNode(key, 1);
        newNode.next = head;
        head = newNode;
    }

    // Displays all key-value pairs.
    public void display() {

        MyMapNode temp = head;

        while (temp != null) {

            System.out.println(temp.key + " : " + temp.value);

            temp = temp.next;
        }
    }
}

// Hash Table implementation.
class HashTable {

    private MyLinkedList[] table;
    private int size;

    // Constructor to initialize hash table.
    public HashTable(int size) {

        this.size = size;

        table = new MyLinkedList[size];

        for (int i = 0; i < size; i++) {
            table[i] = new MyLinkedList();
        }
    }

    // Generates index using hash function.
    private int getHashIndex(String key) {

        return Math.abs(key.hashCode()) % size;
    }

    // Adds word into the hash table.
    public void addWord(String word) {

        int index = getHashIndex(word);

        table[index].add(word);
    }

    // Displays the word frequencies.
    public void displayFrequency() {

        System.out.println("\nWord Frequency");

        System.out.println("---------------------");

        for (int i = 0; i < size; i++) {

            table[i].display();
        }
    }
}

// Driver class.
public class HashTableFrequencyUc1 {

    public static void main(String[] args) {

        String sentence = "To be or not to be";

        sentence = sentence.toLowerCase();

        String[] words = sentence.split(" ");

        HashTable hashTable = new HashTable(10);

        // Add every word into the hash table.
        for (int i = 0; i < words.length; i++) {

            hashTable.addWord(words[i]);
        }

        hashTable.displayFrequency();
    }
}