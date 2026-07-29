import java.util.*;

class Node {
    int data;
    Node left;
    Node right;
    
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BST {
    Node root;
    
    BST() {
        this.root = null;
    }
    
    // Method to insert a node into the BST
    public Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }
    
    // Preorder Traversal: Root -> Left -> Right
    public void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Inorder Traversal: Left -> Root -> Right
    public void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    
    // Postorder Traversal: Left -> Right -> Root
    public void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BST bst = new BST();
        
        System.out.println("Enter elements for the BST (enter -1 to stop):");
        while (true) {
            int a = sc.nextInt();
            if (a == -1) {
                break;
            }
            bst.root = bst.insert(bst.root, a);
        }
        
        System.out.println("\n--- Tree Traversals ---");
        
        System.out.print("Preorder: ");
        bst.preorder(bst.root);
        System.out.println();
        
        System.out.print("Inorder: ");
        bst.inorder(bst.root);
        System.out.println();
        
        System.out.print("Postorder: ");
        bst.postorder(bst.root);
        System.out.println();
        
        sc.close();
    }
}
