/** Write a Java program that takes a doubly linked list and two integers X and Y as input. Insert a new node with value
X at the beginning of the list and a new node with value Y at the end of the list. For the new head, set its next to
the old head and the prev of the old head to the new node. For the new tail, set its prev to the old tail and the next
of the old tail to the new node. **/

import java.util.Scanner;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
        prev = null;
        next = null;
    }
}
public class Ques2 {
    static Node head = null;
    static Node tail = null;
    static void insert(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    static void insertBeginning(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }
    static void insertEnd(int value) {
        Node newNode = new Node(value);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    static void printForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    static void printBackward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            insert(value);
        }
        int x = sc.nextInt();
        int y = sc.nextInt();
        insertBeginning(x);
        insertEnd(y);
        printForward();
        printBackward();
    }
}
