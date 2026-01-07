public class BinaryTree {

    public void traverseTree(Node root) {
        if (root == null) return;

        traverseTree(root.left);
        System.out.println(root.data);
        traverseTree(root.right);
    }

}

