package Q2;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import DataStructures.BinarySearchTree;
public class Msoe2024_8 {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/MSOE2024_8.dat"));
             int length=-1;
             int current=0;
             int best=0;
            BinarySearchTree<String> x=new BinarySearchTree<>();
            String y="";
            String t=file.next();
            while (file.hasNextLine()) {
                y=file.next()+" ";
                current=0;
                best=0;
                if(!t.contains(y)){
                    if(!y.contains(t)){
                        String temp1=t;
                        String temp2=y;
                        for(int i=0;i<temp2.length();i++)
                        {
                            if(temp1.contains(temp2.substring(i,i+1))){
                                temp1=temp1.substring(temp1.indexOf(temp2.substring(i,i+1))+1);
                                current++;
                            }else{
                                best=Math.max(current,best);
                                current=0;
                                temp1=t;
                            }
                        }
                        current=best;
                        if(length<current){
                            x= new BinarySearchTree<>();
                            x.insert(y);
                            length=current;
                        }else{
                            if(current==length){
                                x.insert(y);
                            }
                        }
                    }
                }
            }
          if(length==-1)
          {
            System.out.println("No embeddings found");
          }else{
            x.printinOrder();
          }
            file.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}