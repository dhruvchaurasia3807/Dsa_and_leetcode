package Dsa_with_basic_question.TwoPointer.fast_slow_pointer;
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class linked_list {
    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle: " + slow.data);
    }
}

// output:Middle: 30