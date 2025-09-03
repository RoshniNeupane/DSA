
class Node{
    int data;
    Node right,left;
    Node(int data){
        this.data=data;
        right=left=null;
    }
}

class Binary{
    Node root;
    Binary(){
        root=null;
    }

void preOrder(Node node){
    if(node!=null){
        System.out.println(node.data+" ");
        preOrder(node.left);
        preOrder(node.right);
    }
  }
}
public class BinaryTreeExample {
    public static void main(String[]args){
        Binary bt=new Binary();
        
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
    }
}

