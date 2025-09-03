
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
    // System.out.println( " \n");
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
 
  Node insert(Node root,int value){
    if(root==null){
        root=new Node(value);
        return root;
    }
    if(value<root.data){
        root.left=insert(root.left,value);
    }else{
        root.right=insert(root.right,value);
        
    }
    return root;
  }
  
}
public class InsertData {
    public static void main(String[]args){
        BinaryTree bt=new BinaryTree();
        bt.root=bt.insert(bt.root,50);
        bt.root=bt.insert(bt.root,24);
        bt.preOrder(bt.root);
        // bt.InOrder(bt.root);
        // bt.PostOrder(bt.root);
    }
}
