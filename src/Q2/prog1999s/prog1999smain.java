package Q2.prog1999s;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import DataStructures.*;
public class prog1999smain {
      public static void main(String[] args) {
        try {
            var file = new Scanner(new File("Langdat/prog1999s.txt"));
            int num;
            var catalog= new BinarySearchTree<recipe>();
            var inventory=new DynamicArray<ingredient>();
            var ship=new DoublyLinkedList<shipment>();
            var orders= new Queue<order>();
            var meals= new Deque<String>();
            var views= new Stack<String>();
                num=file.nextInt();
                file.nextLine();
                for(int i=0;i<num;i++){
                    var r= new recipe(file.nextLine());
                    catalog.insert(r);
                }
                num=file.nextInt();
                file.nextLine();
                for(int i=0;i<num;i++){
                    var in= new ingredient(file.nextLine());
                    inventory.add(in);
                }
                num=file.nextInt();
                file.nextLine();
                for(int i=0;i<num;i++){
                    var sh= new shipment(file.nextLine());
                    ship.addsorted(sh);
                }
                num=file.nextInt();
                file.nextLine();
                for(int i=0;i<num;i++){
                    var or= new order(file.nextLine());
                    orders.enqueue(or);
                }
                 num=file.nextInt();
                 file.nextLine();
                for(int i=0;i<num;i++){
                    String s=file.next();
                    switch(s){
                        case "ADD_FRONT":
                            String word=file.next();
                            meals.enqueFront(word);
                            break;
                        case "ADD_BACK":
                            String w=file.next();
                            meals.enqueRear(w);
                            break;
                        case "REMOVE_FRONT":
                            meals.dequeFront();
                            break;
                        case "REMOVE_BACK": 
                            meals.dequeRear();
                            break;
                    }
                }
                 num=file.nextInt();
                 file.nextLine();
                for(int i=0;i<num;i++){
                    file.next();
                    String word=file.next();
                    views.push(word);
                }
            // calculate inventory after shipments
            while(ship.size()>1){
                var s=ship.pop();
                for(int c=0;c<s.size();c++)
                {
                int i=0;
                if(inventory.contains(s.getingredient(c)))
                {
                i=inventory.indexOf(s.getingredient(c));
                var old=inventory.get(i);
                var now = s.getingredient(c);
                int tot=old.getquantity()+now.getquantity();
                var current= new ingredient((old.name+":"+tot));
                inventory.set(i,current);
                }else{
                    inventory.add(s.getingredient(c));
                }
            }
            }
            var a=ship.get(0);
                for(int c=0;c<a.size();c++)
                {
                int i=0;
                if(inventory.contains(a.getingredient(c)))
                {
                i=inventory.indexOf(a.getingredient(c));
                var old=inventory.get(i);
                var now = a.getingredient(c);
                int tot=old.getquantity()+now.getquantity();
                var current= new ingredient((old.name+":"+tot));
                inventory.set(i,current);
                }else{
                    inventory.add(a.getingredient(c));
                }
            }
            // calculate orders
            while(!orders.IsEmpty()){
                var o=orders.deque();
                var t=new recipe(o.name+" a:"+o.getquantity());
                var d=catalog.getElement(t);
                int n=o.getquantity();
                 for(int c=0;c<d.size();c++)
                {
                var s= new ingredient(d.get(c));
                int i=0;
                if(inventory.contains(s))
                {
                i=inventory.indexOf(s);
                var old=inventory.get(i);
                int tot=old.getquantity()-(s.getquantity()*n);
                var current= new ingredient((old.name+" "+tot));
                inventory.set(i,current);
                }else{
                    
                }

            }
        }
            System.out.println("Final Inventory:");
            for(var x:inventory){
                System.out.print(x);
            }
            System.out.println("Featured Meals:");
            while(!meals.IsEmpty())
            {
                System.out.println(meals.dequeFront());
            }
            System.out.println("Reccently Viewed:\n"+views.pop());
            file.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

class recipe implements Comparable<recipe>{
    private ArrayList<Integer> quantity=new ArrayList<>();
    private ArrayList<String> names=new ArrayList<>();
    private String name;
    public recipe(String s){
        var temp=s.split(" ");
        name=temp[0];
        for(int i=1;i<temp.length;i++){
            var parts=temp[i].split(":");
            names.add(parts[0]);
            quantity.add(Integer.valueOf(parts[1]));
        }
    }
    public String get(int index){
        String print= names.get(index)+" "+quantity.get(index);
        return print;
    }
    public String toString(){
        String print=name+"\n";
        for(int i=0;i<size();i++){
            print+=get(i)+"\n";
        }
        return print;
    }
    public int size(){
        return quantity.size();
    }
       public int compareTo (recipe o) {
                return name.compareTo(o.name);
        }

}
class ingredient implements Comparable<ingredient>{
    private Integer quantity;
    public String name;
    public ingredient(String s){
        var temp=s.split(" ");
        name=temp[0];
        quantity=Integer.parseInt(temp[1]);
    }
    public String toString(){
        return name+" "+quantity+"\n";
    }
    public int getquantity(){
        return quantity;
    }
       public int compareTo (ingredient o) {
                return name.compareTo(o.name);
            }
}
class shipment implements Comparable<shipment>{
    private ArrayList<ingredient> ingredients= new ArrayList<>();
    public shipment(String s){
        var temp=s.split(" ");
        for(int i=0;i<temp.length;i++){
           var in=new ingredient(temp[i].replace(":"," "));
           ingredients.add(in);
        }
    }
    public ingredient getingredient(int index){
        return ingredients.get(index);
    }
    public int size(){
        return ingredients.size();
    }
     public int compareTo (shipment o) {
                return ingredients.get(0).compareTo(o.ingredients.get(0));
     }
}
class order implements Comparable<order>{
    private Integer quantity;
    public String name;
    public order(String s){
        var temp=s.split(" ");
        name=temp[0];
        quantity=Integer.parseInt(temp[1]);
    }
    public String toString(){
        return name+" "+quantity;
    }
    public int getquantity(){
        return quantity;
    }
       public int compareTo (order o) {
                return name.compareTo(o.name);
            }
}
// Final Inventory:
// Pasta 6
// Sauce 2
// Cheese 1
// Quinoa 2
// Chickpeas 2
// Tortillas 4
// Beans 4
// Salsa 2
// Herbs 4
// Spinach 3
// Lemons 4
// Featured Meals:
// VeganBowl
// SpicyTacos
// Reccently Viewed:
// GrilledSalmon