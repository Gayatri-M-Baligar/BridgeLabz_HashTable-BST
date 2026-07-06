package com.bridgeLabz.HashTable_BST;


class MyMapNodeUc2 {
// This program finds the frequency of each word in a paragraph
// using a Hash Table implemented with Linked List.
// Node class to store word and its frequency.
    String key;
    int value;
    MyMapNodeUc2 next;

    // Constructor to initialize key and value.
    public MyMapNodeUc2(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

// Linked List implementation.
class MyLinkedListUc2 {

    MyMapNodeUc2 head;

    // Adds a word or increases its frequency.
    public void add(String key) {

        MyMapNodeUc2 temp = head;

        while (temp != null) {

            if (temp.key.equals(key)) {
                temp.value++;
                return;
            }

            temp = temp.next;
        }

        MyMapNodeUc2 newNode = new MyMapNodeUc2(key, 1);
        newNode.next = head;
        head = newNode;
    }

    // Displays all words and their frequencies.
    public void display() {

        MyMapNodeUc2 temp = head;

        while (temp != null) {

            System.out.println(temp.key + " : " + temp.value);

            temp = temp.next;
        }
    }
}

// Hash Table implementation.
class HashTableUc2 {

    private MyLinkedListUc2[] table;
    private int size;

    // Constructor to create hash table.
    public HashTableUc2(int size) {

        this.size = size;

        table = new MyLinkedListUc2[size];

        for (int i = 0; i < size; i++) {

            table[i] = new MyLinkedListUc2();
        }
    }

    // Returns the hash index of a word.
    private int getHashIndex(String key) {

        return Math.abs(key.hashCode()) % size;
    }

    // Adds a word into the hash table.
    public void addWord(String word) {

        int index = getHashIndex(word);

        table[index].add(word);
    }

    // Displays the frequency of all words.
    public void displayFrequency() {

        System.out.println("\nWord Frequency Report");
        System.out.println("----------------------------");

        for (int i = 0; i < size; i++) {

            table[i].display();
        }
    }
}

// Driver class.
public class HashTableFrequencyUc2 {

    public static void main(String[] args) {

        String paragraph =
                "Paranoids are not paranoid because they are paranoid "
                        + "but because they keep putting themselves deliberately "
                        + "into paranoid avoidable situations";

        // Convert paragraph to lowercase.
        paragraph = paragraph.toLowerCase();

        // Remove special characters if present.
        paragraph = paragraph.replaceAll("[^a-z ]", "");

        // Split the paragraph into words.
        String[] words = paragraph.split(" ");

        // Create hash table.
        HashTableUc2 hashTable = new HashTableUc2(20);

        // Add every word into the hash table.
        for (int i = 0; i < words.length; i++) {

            hashTable.addWord(words[i]);
        }

        // Display the word frequency.
        hashTable.displayFrequency();
    }
}