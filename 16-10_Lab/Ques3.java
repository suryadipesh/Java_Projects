import java.util.*;
public class Ques3 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
            prev = next = null;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node head = null;
        Node tail = null;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        int x = sc.nextInt();
        int p = sc.nextInt();
        Node curr = head;
        for (int i = 0; i < p; i++) {
            curr = curr.next;
        }
        Node newNode = new Node(x);
        newNode.prev = curr;
        newNode.next = curr.next;
        if (curr.next != null) {
            curr.next.prev = newNode;
        } else {
            tail = newNode;
        }
        curr.next = newNode;
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
        temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
}
