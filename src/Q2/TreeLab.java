package Q2;
import DataStructures.BinarySearchTree;
public class TreeLab {
    public static void main(String[] args) {
        var tree = new BinarySearchTree<Integer>();
        var rand=new java.util.Random(42);
        for(int i=0;i<100;i++){
            tree.insert(rand.nextInt(100));
        }
        System.out.println("BfS: ");
        tree.breadthfirstSearch();
        System.out.println("DfS: ");
        tree.depthfirstSearch();
         System.out.println("Inorder: ");
        tree.printinOrder();
    }
}
