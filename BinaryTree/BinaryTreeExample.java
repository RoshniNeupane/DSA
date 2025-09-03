class Node{
    int data;
    Node right,left;
    Node(int data){
        this.data=data;
        right=left=null;
    }
}
class BinaryTree{
    Node root;
    BinaryTree(){
        root=null;
    }

void preOrder(Node node){
    if(node!=null){
        System.out.print(node.data+" ");
        preOrder(node.left);
        preOrder(node.right);
    }    
  }

  void InOrder(Node node){
    if(node!=null){
      InOrder(node.left);
        System.out.print(node.data+" ");
        InOrder(node.right);
       
    }
    
  }
  void PostOrder(Node node){
    if(node!=null){
        PostOrder(node.left);
        PostOrder(node.right);
        System.out.print(node.data+" ");
    }
   
  }
  
}
public class BinaryTreeExample {
    public static void main(String[]args){
        BinaryTree bt=new BinaryTree();
        bt.root=new Node(1);
        bt.root.left=new Node(2);
        bt.root.left.left=new Node(4);
        bt.root.left.right=new Node(5);
        bt.root.left.left.left=new Node(8);
        bt.root.right=new Node(3);
        bt.root.right.left=new Node(6);
        bt.root.right.right=new Node(7);
        bt.root.right.left.left=new Node(9);
        bt.root.right.left.right=new Node(10);
       
        bt.preOrder(bt.root);
        System.out.println("PreOrder Traversal");
       
        bt.InOrder(bt.root);
        System.out.println("InOrder Traversal");
        
        bt.PostOrder(bt.root);
        System.out.println("PostOrder Traversal");
    }
}
