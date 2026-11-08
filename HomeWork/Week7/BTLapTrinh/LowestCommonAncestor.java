import java.io.*;
import java.util.*;

public class LowestCommonAncestor {

    static class Node {
        int val;
        Node left, right;

        Node(int data) {
            this.val = data;
        }
    }

    static Node insert(Node root, int data) {
        if (root == null) return new Node(data);

        if (data < root.val)
            root.left = insert(root.left, data);
        else if (data > root.val)
            root.right = insert(root.right, data);

        return root;
    }

    static Node ancestor(Node node, int a, int b) {
        if (node == null) return null;
        if (node.val < Math.min(a, b)) return ancestor(node.right, a, b);
        else if (node.val > Math.max(a, b)) return ancestor(node.left, a, b);
        else return  node;
    }

    static void preOrder(Node root) {
        if (root == null) return;

        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args) {
        // STDIN: Read input
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node root = null;

        for (int i = 0; i < n; i++) {
            int data = sc.nextInt();
            root = insert(root, data);
        }

        int a = sc.nextInt();
        int b = sc.nextInt();

        // STDOUT: Print output
        Node ans  = ancestor(root, a, b);
        System.out.println(ans.val);
        sc.close();
    }
}