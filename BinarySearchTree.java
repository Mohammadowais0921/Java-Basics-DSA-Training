import java.util.*;

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BinarySearchTree {
    public Node insert(Node root, int newdata) {
        if (root == null) {
            return new Node(newdata);
        }
        if (newdata < root.data) {
            root.left = insert(root.left, newdata);
        }
        if (newdata > root.data) {
            root.right = insert(root.right, newdata);
        }
        return root;
    }

    public void inOrder(Node root) {
        if (root == null) {
            return;
        } else {
            inOrder(root.left);
            System.err.println(root.data + " ");
            inOrder(root.right);

        }
    }

    public static void main(String[] args) {
        Node root = null;
        Scanner sc = new Scanner(System.in);
        BinarySearchTree bst_obj = new BinarySearchTree();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int newdata = sc.nextInt();
            root = bst_obj.insert(root, newdata);
        }
        System.out.println();
        bst_obj.inOrder(root);
    }
}
