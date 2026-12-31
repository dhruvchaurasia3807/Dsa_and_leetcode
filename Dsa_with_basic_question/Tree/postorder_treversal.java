package Dsa_with_basic_question.Tree;

public class postorder_treversal {

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        postorder(root);
    }

    static void postorder(Node root) {

        // Base case
        if (root == null) {
            return;
        }

        // First visit Left
        postorder(root.left);

        // Then visit Right
        postorder(root.right);

        // Finally print Root
        System.out.print(root.data + " ");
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
// 4 5 2 3 1 
