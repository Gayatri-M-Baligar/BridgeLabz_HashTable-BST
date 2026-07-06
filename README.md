# Hash Table and Binary Search Tree

## Overview

This project contains the implementation of Hash Table and Binary Search Tree (BST) programs in Java. The programs were developed to understand the basic working of these data structures and to perform operations such as inserting, searching, counting frequencies, removing elements, and traversing the tree.

The implementation is done using simple Java concepts without using the built-in `HashMap` or other collection classes for the main logic.

---

## Concepts Covered

- Hash Tables
- Hash Functions (`hashCode()`)
- Linked List
- Key-Value Pair
- Binary Search Tree (BST)
- Generics
- Comparable Interface
- Recursion
- Object-Oriented Programming

---

## Hash Table Programs

### UC1 - Word Frequency in a Sentence

- Created a Hash Table using Linked List.
- Counted the frequency of each word in the sentence:
  > "To be or not to be"

### UC2 - Word Frequency in a Paragraph

- Used `hashCode()` to generate the hash index.
- Stored words and their frequencies using Linked Lists.
- Counted the frequency of every word in the paragraph.

### UC3 - Remove a Word

- Removed the word **"avoidable"** from the paragraph.
- Displayed the updated Hash Table after removing the word.

---

## Binary Search Tree Programs

### UC1 - Create a Binary Search Tree

- Created a Binary Search Tree by inserting:
  - 56
  - 30
  - 70

### UC2 - Create Complete Binary Search Tree

Inserted the following nodes:

```
56, 30, 70, 22, 40, 60, 95, 11, 25, 65
```

- Displayed the tree using Inorder Traversal.
- Implemented the `size()` method to count the total number of nodes.

### UC3 - Search in Binary Search Tree

- Implemented a recursive search method.
- Searched for the value **63** in the Binary Search Tree.
- Displayed whether the element is present or not.

---

## Project Structure

```
HashTable_BST
│
├── HashTableFrequencyUc1.java
├── HashTableFrequencyUc2.java
├── HashTableRemoveWordUc3.java
├── BinarySearchTreeUc1.java
├── BinarySearchTreeUc2.java
└── BinarySearchTreeUc3.java
```

---

## How to Run

1. Open the project in Eclipse.
2. Compile the required Java file.
3. Run the program.
4. Check the output in the console.

---

## What I Learned

- Creating a Hash Table using Linked List.
- Finding the frequency of words using hashing.
- Removing elements from a Hash Table.
- Creating and traversing a Binary Search Tree.
- Searching elements recursively in BST.
- Counting the number of nodes using the `size()` method.
- Using Generics and the `Comparable` interface while implementing data structures.
