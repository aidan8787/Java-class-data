package Q2;
import DataStructures.BinarySearchTree;
public class TreeSizeTest {
    public static void main(String [] args){
    var tree= new BinarySearchTree<Integer>();
    for(int x : new int[]{5,1,3,9,8,2,4,6,7}){
        tree.insert(x);
    }
    tree.printinOrder();
    System.out.println();
    tree.delete(5);
    tree.printinOrder();
    System.out.println("Height: "+tree.height());
    System.out.println("Width: "+tree.width());
    tree.invert();
    tree.printinOrder();
    }
}