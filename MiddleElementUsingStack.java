import java.util.*;
public class MiddleElementUsingStack {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static Node top = null;
    static void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }
    static void findMiddle() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        Node slow = top;
        Node fast = top;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("Middle Element: " + slow.data);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            push(sc.nextInt());
        }
        findMiddle();
    }
}
