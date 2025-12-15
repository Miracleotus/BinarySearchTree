

public class Main {
    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        System.out.println("In-order traversal:");
        bst.inorder();

        System.out.println("Pre-order traversal:");
        bst.preorder();

        System.out.println("Post-order traversal:");
        bst.postorder();

        System.out.println("Search 40: " + bst.search(40));
        System.out.println("Search 100: " + bst.search(100));

        bst.delete(20);
        System.out.println("After deleting 20 (In-order):");
        bst.inorder();
    }
}