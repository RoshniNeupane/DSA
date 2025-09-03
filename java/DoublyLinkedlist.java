class Node{
    int data;
    Node next;
    Node previous;

   Node(int data){
        this.data=data;
        this.next=null;
        this.previous=null;
    }
}
class linkedList{
    Node head;
    Node currNode;
  linkedList(){
    this.head=null;
    this.currNode=null;
   }
   public void insertAtBeginning(int data){
  Node newNode=new Node(data);
  if(head==null){
    head=newNode;
  }
  newNode.next=head;
  head.previous=newNode;
  head=newNode;
  }

}

public class DoublyLinkedlist{
 

    public static void main(String[]args){
        linkedList LinkedList=new linkedList();
      Linkedlist.insertAtBeginning(20);
    }
}