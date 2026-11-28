class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
    }
}
class Stack {
    Node top;
    int count = 0;
    void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
    }
    int pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int data = top.data;
        top = top.next;
        count--;
        return data;
    }
    int peek() {
        if (top == null) {
            return -1;
        }
        return top.data;
    }
    boolean isEmpty() {
        return top == null;
    }
    int size() {
        return count;
    }
    void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class StackDemo {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        System.out.print("Stack: ");
        s.display();

        System.out.println("Peek: " + s.peek());
        System.out.println("Pop: " + s.pop());

        System.out.print("Stack: ");
        s.display();

        System.out.println("Size: " + s.size());
        System.out.println("Is Empty: " + s.isEmpty());
    }
}
