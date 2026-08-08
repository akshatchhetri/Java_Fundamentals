/**
 * DataStructuresDemo.java
 *
 * Hand-rolled implementations of a singly linked list and a stack,
 * built from scratch (not using java.util) to demonstrate understanding
 * of the underlying mechanics rather than just calling a library.
 */
public class DataStructuresDemo {

    // --- Singly Linked List ---
    static class LinkedList {
        private static class Node {
            int value;
            Node next;

            Node(int value) {
                this.value = value;
            }
        }

        private Node head;

        void addFirst(int value) {
            Node newNode = new Node(value);
            newNode.next = head;
            head = newNode;
        }

        void addLast(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        boolean remove(int value) {
            if (head == null) return false;
            if (head.value == value) {
                head = head.next;
                return true;
            }
            Node current = head;
            while (current.next != null) {
                if (current.next.value == value) {
                    current.next = current.next.next;
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        void print() {
            StringBuilder sb = new StringBuilder("[");
            Node current = head;
            while (current != null) {
                sb.append(current.value);
                if (current.next != null) sb.append(" -> ");
                current = current.next;
            }
            sb.append("]");
            System.out.println(sb);
        }
    }

    // --- Stack (array-backed, fixed capacity, with resizing) ---
    static class Stack {
        private int[] data;
        private int top = -1;

        Stack(int capacity) {
            data = new int[capacity];
        }

        void push(int value) {
            if (top == data.length - 1) {
                resize();
            }
            data[++top] = value;
        }

        int pop() {
            if (isEmpty()) throw new RuntimeException("Stack underflow");
            return data[top--];
        }

        boolean isEmpty() {
            return top == -1;
        }

        private void resize() {
            int[] newData = new int[data.length * 2];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Linked List ---");
        LinkedList list = new LinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addFirst(5);
        list.print(); // expect [5 -> 10 -> 20]
        list.remove(10);
        list.print(); // expect [5 -> 20]

        System.out.println("\n--- Stack ---");
        Stack stack = new Stack(2); // small capacity to trigger resize
        stack.push(1);
        stack.push(2);
        stack.push(3); // triggers resize
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }
    }
}
