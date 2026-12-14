/** Write a Java program that takes N integers as input and builds a doubly linked list from them, inserting each value
at the end so the nodes stay in the same order as the input. For every new node, set its prev reference to the
current last node and the next reference of the current last node to the new node. Then print the list from head to
tail using the next references, and from tail to head using the prev references. **/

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
public class Ques1 {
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
    static void printFrwd() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    static void printBcrd() {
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
            int data = sc.nextInt();
            insert(data);
        }
        printFrwd();
        printBcrd();
    }
}
