package Q2;
import Q1.Prog285b.CL285b;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import DataStructures.BinarySearchTree;
public class Prog285bBinaryTree {
    public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/prog285b.dat"));
            var tree=new BinarySearchTree<CL285b>();
            System.out.println("Id\tCode\tSales\tCommission");
            while (file.hasNext()) {
                int id=file.nextInt();
                int  c=file.nextInt();
                double s= file.nextDouble();
                var person= new CL285b(id,c,s);
                tree.insert(person);
            }
            file.close();
            tree.printinOrder();
            tree.delete(tree.getroot());
            tree.printinOrder();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
