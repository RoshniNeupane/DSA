class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;

    }
}
class Linkedlist{
    Node front,rear;
    Linkedlist(){
        front=null;
        rear=null;
    }
    boolean isEmpty(){
        return front==null && rear==null;
    }
    void enqueue(int data){
        Node newNode=new Node(data);
        if(isEmpty()){
            front=rear=newNode;
        }else{
            rear.next=newNode;
            rear=newNode;
        }
    }
       void dequeue(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
        }else{
            front=front.next;
        }
       }       
       void display(){
        Node current;
        current=front;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
      }
}
       public class QueueLinkedlist{
        public static void main(String[]args){
            Linkedlist list=new Linkedlist();
            list.enqueue(5);
            list.enqueue(7);
            list.enqueue(9);
            list.dequeue();
            list.display();
        }
       
    
}