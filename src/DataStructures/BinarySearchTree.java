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
        if(node.data==element)
        {
            return true;
        }
        if(element.compareTo(node.data)<0){
          return search(node.left,element);
        }else if(element.compareTo(node.data)>0){
            return search(node.right,element);
    }
    return true;
  }
   public T getElement(T element) {
    return getElement(root, element);
}

private T getElement(Node node, T element) {
    if (node == null) return null;
    if (element.compareTo(node.data) < 0)
        return getElement(node.left, element);
    else if (element.compareTo(node.data) > 0)
        return getElement(node.right, element);
    else
        return node.data;
}

  public void printpostOrder(){
    postorder(root);
    System.out.println();
  }

  private void postorder(Node node){
    if(node==null){
        return;
    }
    postorder(node.left);
    postorder(node.right);
    System.out.println(node.data+" ");
  }
 public void printpreOrder(){
    preorder(root);
    System.out.println();
  }

  private void preorder(Node node){
    if(node==null){
        return;
    }
     System.out.println(node.data+" ");
    preorder(node.left);
    preorder(node.right);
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

  public void breadthfirstSearch(){
    Queue<Node> queue=new Queue<>();
    queue.enqueue(root);
    while(!queue.IsEmpty()){
        Node node=queue.deque();
        System.out.print(node.data+" ");
        if(node.left!=null){
            queue.enqueue(node.left);
        }
        if(node.right!=null){
            queue.enqueue(node.right);
        }
    }
    System.out.println();
  }

   public void depthfirstSearch(){
    Stack<Node> stack=new Stack<>();
    stack.push(root);
    while(!stack.IsEmpty()){
        Node node=stack.pop();
        System.out.print(node.data+" ");
        if(node.right!=null){
            stack.push(node.right);
        }
         if(node.left!=null){
           stack.push(node.left);
        }
    }
    System.out.println();
  }

  public void invert(){root=invert(root);}
  public int height(){return height(root);}
  public int width(){return width(root);}
  
  private Node invert(Node node){
    if(node==null){return null;}
    Node left=invert(node.left);
    node.left=invert(node.right);
    node.right=left;
    return node;
  }

  private int height(Node node){
    if(node==null){
        return 0;
    }
    return 1+Math.max(height(node.left),height(node.right));
  }

  private int width(Node node){
    if(node==null){
        return 0;
    }
    Queue<Node> queue=new Queue<>();
    queue.enqueue(node);
    int max=0;
    while(!queue.IsEmpty()){
        int count=queue.size();
        max=Math.max(count,max);
        while(count-- >0){
            Node current=queue.deque();
            if(current.left!=null){
             queue.enqueue(current.left);   
            }
            if(current.right!=null){
             queue.enqueue(current.right);   
            }
        }
    }
    return max;
  }

}