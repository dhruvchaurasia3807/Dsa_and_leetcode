package Dsa_with_basic_question.Tree;
class Node {

    int data;
    Node left;
    Node right;

    Node(int data) {

        this.data = data;
        left = null;
        right = null;
    }
}
public class tree_first_program {

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println(root.data);
        System.out.println(root.left.data);
        System.out.println(root.right.data);
    }
}

// output:
// 1
// 2
// 3