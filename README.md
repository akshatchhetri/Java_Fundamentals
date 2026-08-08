# Java Fundamentals

A set of small, self-contained Java programs written to practice and
demonstrate core CS fundamentals: object-oriented programming, data
structures, and classic algorithms.

This is coursework/practice-level code, not a production application —
it's meant to show hands-on understanding of Java syntax and fundamental
CS concepts alongside my primary project work (which is mostly Python).

## Contents

| File | Demonstrates |
|---|---|
| `OOPConceptsDemo.java` | Encapsulation, inheritance, polymorphism, abstraction (Shape → Circle/Rectangle) |
| `DataStructuresDemo.java` | Singly linked list and a resizable array-backed stack, implemented from scratch (no `java.util` collections) |
| `AlgorithmsDemo.java` | Binary search (O(log n)) and quicksort (O(n log n) average), implemented from scratch |

## Running

```bash
cd src
javac *.java
java OOPConceptsDemo
java DataStructuresDemo
java AlgorithmsDemo
```

All three compile and run cleanly with no external dependencies.
