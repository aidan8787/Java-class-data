package Q2;
import DataStructures.BinarySearchTree;
public class bigtree {
    public static void main(String[] args) {
        var tree= new BinarySearchTree<Integer>();
        var temp= new BinarySearchTree<Integer>();
        for(int x=0;x<50;x++){
        int num=(int)((Math.random()*100)+1);
        temp.insert(num);
        }
    temp.printinOrder();
    int tot=0;
    while(temp.height()+temp.width()>0){
        int n=temp.getroot();
        temp.delete(n);
        tot+=n;
        tree.insert(n);
    }
    tree.delete(0);
    System.out.println(tot);
    tree.printinOrder();
    if(tree.search(32)){
        System.out.println("32 is in the tree");
    }else{
        System.out.println("32 is not in the tree");
    }
    
    }
}
