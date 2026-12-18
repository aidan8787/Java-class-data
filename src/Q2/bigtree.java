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
     int avrage=(int)(.5*((tot*1.0)/(tree.height()+tree.width())));  
     int num=avrage;
     int num2=avrage;
     while(!(tree.search(num)||tree.search(num2))){
        num--;
        num2++;
     }
     if(tree.search(num2)){
        tree.delete(num2);
        System.out.println(avrage+"   "+num2);
     }else{
        tree.delete(num);
        System.out.println(avrage+"   "+num);
     }
     System.out.println("Pre Order:");
     tree.printpreOrder();
     System.out.println("Post Order:");
     tree.printpostOrder();
     System.out.println("In Order:");
     tree.printinOrder();
    }
}
