package Dsa_with_basic_question.Tree;

public class inorder_treversal {

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        inorder(root);
    }

    static void inorder(Node root) {

        if (root == null) {
            return;
        }

        // First visit Left
        inorder(root.left);

        // Then print Root
        System.out.print(root.data + " ");

        // Finally visit Right
        inorder(root.right);
    }
}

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


// output:
// 4 2 5 1 3 