package Q2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import DataStructures.BinarySearchTree;
public class Msoe2024_7 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/MSOE2024_7.dat"));
            Double num=0.0;
             double s1=0.0;
             double s2=0.0;
             double s3=0.0;
             int spot=-1;
            BinarySearchTree<box> tree=new BinarySearchTree<>();
            ArrayList<BinarySearchTree<box>> groups=new ArrayList<>();
            String name;
            while (file.hasNextLine()) {
                name=file.next();
                s1=file.nextDouble();
                s2=file.nextDouble();
                s3=file.nextDouble();
                num=s1*s2*s3;
                box current=new box(num,name);
                for(int i=0;i<groups.size();i++)
                {
                    tree=groups.get(i);
                    while(tree.height()>0){
                        if((tree.getroot().volume/current.volume>=1.55&&tree.getroot().volume/current.volume<=1.65)||(current.volume/tree.getroot().volume>=1.55&&current.volume/tree.getroot().volume<=1.65)){
                            spot=i;
                            i=groups.size();
                            break;
                        }else{
                            tree.delete(tree.getroot());
                        }
                    }
            }
                if(spot!=-1)
                {
                var t=groups.get(spot);
                t.insert(current);
                groups.set(spot,t);
              }else{
                var trees=new BinarySearchTree<box>();
                trees.insert(current);
                groups.add(trees);
              }
            }
            file.close();
            var maxtree=groups.get(0);
            int max=groups.get(0).width()+groups.get(0).height();
            for(var x:groups){
                if(Math.max(max,x.width()+x.height())==x.width()+x.height())
                {
                max=x.width()+x.height();
                maxtree=x;
                }
            }
            if(maxtree.width()+maxtree.height()>1)
            {
            maxtree.printinOrder();
            }else{
                System.out.println("No available pairs");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
class box implements Comparable<box>{
    public Double volume;
    private String name;
    public box(double n,String s){
        name=s;
        volume=n;
    }
    public String toString(){
        return name+" "+volume;
    }
       public int compareTo (box o) {
                return volume.compareTo(o.volume);
            }
}