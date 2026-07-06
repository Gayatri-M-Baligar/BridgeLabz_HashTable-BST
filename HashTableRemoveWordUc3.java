package com.bridgeLabz.HashTable_BST;


class MyMapNodeUc3 {
// This program stores the words of a paragraph in a Hash Table
// and removes the word "avoidable" from the table.
// Node class to store word and its frequency.
    String key;
    int value;
    MyMapNodeUc3 next;

    // Constructor
    public MyMapNodeUc3(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

// Linked List implementation.
class MyLinkedListUc3 {

    MyMapNodeUc3 head;

    // Adds a word or increases its frequency.
    public void add(String key) {

        MyMapNodeUc3 temp = head;

        while (temp != null) {

            if (temp.key.equals(key)) {
                temp.value++;
                return;
            }

            temp = temp.next;
        }

        MyMapNodeUc3 newNode = new MyMapNodeUc3(key, 1);
        newNode.next = head;
        head = newNode;
    }

    // Removes a word from the linked list.
    public void remove(String key) {

        MyMapNodeUc3 temp = head;
        MyMapNodeUc3 previous = null;

        while (temp != null) {

            if (temp.key.equals(key)) {

                if (previous == null) {
                    head = temp.next;
                } else {
                    previous.next = temp.next;
                }

                return;
            }

            previous = temp;
            temp = temp.next;
        }
    }

    // Displays all words and frequencies.
    public void display() {

        MyMapNodeUc3 temp = head;

        while (temp != null) {

            System.out.println(temp.key + " : " + temp.value);

            temp = temp.next;
        }
    }
}

// Hash Table implementation.
class HashTableUc3 {

    private MyLinkedListUc3[] table;
    private int size;

    // Constructor
    public HashTableUc3(int size) {

        this.size = size;

        table = new MyLinkedListUc3[size];

        for (int i = 0; i < size; i++) {
            table[i] = new MyLinkedListUc3();
        }
    }

    // Returns hash index.
    private int getHashIndex(String key) {

        return Math.abs(key.hashCode()) % size;
    }

    // Adds word into the hash table.
    public void addWord(String word) {

        int index = getHashIndex(word);

        table[index].add(word);
    }

    // Removes a word from the hash table.
    public void removeWord(String word) {

        int index = getHashIndex(word);

        table[index].remove(word);
    }

    // Displays the word frequencies.
    public void displayFrequency() {

        System.out.println("\nWord Frequency Report");
        System.out.println("----------------------------");

        for (int i = 0; i < size; i++) {

            table[i].display();
        }
    }
}

// Driver class.
public class HashTableRemoveWordUc3 {

    public static void main(String[] args) {

        String paragraph =
                "Paranoids are not paranoid because they are paranoid "
                        + "but because they keep putting themselves deliberately "
                        + "into paranoid avoidable situations";

        // Convert to lowercase.
        paragraph = paragraph.toLowerCase();

        // Remove special characters.
        paragraph = paragraph.replaceAll("[^a-z ]", "");

        // Split paragraph into words.
        String[] words = paragraph.split(" ");

        HashTableUc3 hashTable = new HashTableUc3(20);

        // Add every word into the hash table.
        for (int i = 0; i < words.length; i++) {

            hashTable.addWord(words[i]);
        }

        System.out.println("Before Removing 'avoidable'");
        hashTable.displayFrequency();

        // Remove the word "avoidable".
        hashTable.removeWord("avoidable");

        System.out.println("\nAfter Removing 'avoidable'");
        hashTable.displayFrequency();
    }
}