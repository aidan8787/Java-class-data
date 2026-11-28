package DataStructures;
@SuppressWarnings("unused")
public class BinarySearchTree<T extends Comparable <T>> {
    protected class Node implements Comparable<Node>{
        T data;
        Node left;
        Node right;
        Node(T data){
            this.data=data;
            left=null;
            right=null;
        }
          public int compareTo (Node o) {
                return data.compareTo(o.data);
            }
    }

    protected Node root;

    public BinarySearchTree(){
        root=null;
    }

    public void insert(T element){
        root=insert(root,element);
    }

    private Node insert(Node node,T element){
        if(node==null){
            return new Node(element);
        }
        if(element.compareTo(node.data)<0){
            node.left=insert(node.left, element);
        }else if(element.compareTo(node.data)>0){
            node.right=insert(node.right, element);
        }
        return node;
    }

    private Node findmin(Node node){
        while(node.left!=null){ 
            node=node.left;
        }
        return node; //sucessor
    }

    private Node findmax(Node node){
        while(node.right!=null){ 
            node=node.right;
        }
        return node; // predecessor
    }

    public void delete(T element){
        root=delete(root,element);
    }
    private Node delete(Node node,T element){
        if(node==null){
            return null;
        }
        if(element.compareTo(node.data)<0){
            node.left=delete(node.left,element);
        } else if(element.compareTo(node.data)>0){
            node.right=delete(node.right,element);
        }else{
            if(node.left==null){
                return node.right;
            }
            if(node.right==null){
                return node.left;
            }
            Node min=findmin(node.right);
            node.data=min.data;
            node.right=delete(node.right,min.data);
        }
        return node;
    }

    public T getroot(){
        return root.data;
    }

    public boolean search(T element){
        return search(root,element);
    }

    private boolean search(Node node,T element){
        if(node==null){
            return false;
        }
        if(element.compareTo(node.data)<0){
          return search(node.left,element);
        } else if(element.compareTo(node.data)>0){
            return search(node.right,element);
    }
    return true;
  }

  public void printinOrder(){
    inorder(root);
    System.out.println();
  }

  private void inorder(Node node){
    if(node==null){
        return;
    }
    inorder(node.left);
    System.out.println(node.data+" ");
    inorder(node.right);
  }

}