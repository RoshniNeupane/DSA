class Node{
    int data;
    Node next;

    public Node(int data){
        this.data= data;
        this.next= null;
    }
}


class linkList{
    Node head;

    public linkList(){
        this.head=null;
    }


    void insertAtBegining(int data){
        Node newNode= new Node(data);

        if(head==null){
            head= newNode;
            return;
        }
        
        else{
        newNode.next= head;
        head= newNode;
        }
    }


    void insertAtLast(int data){

        Node newNode= new Node(data);
        Node currentNode= head;

        while(currentNode.next!=null){
            currentNode= currentNode.next;
        }

        currentNode.next= newNode;
    }


    void insertAtPosition(int data, int position){
        Node newNode= new Node(data);
        Node currentNode= head;

        int i=1;
        while(i!=position-1){
            currentNode= currentNode.next;
            i++;
        }

        newNode.next= currentNode.next;
        currentNode.next= newNode;
        
    }


    void deleteAtPosition(int position){
       
        Node currentNode= head;
        int i=1;
        while(i!=position-1){
            currentNode= currentNode.next;
            i++;
        }
        currentNode.next= currentNode.next.next;
    }


    void deleteAtFirst(){
        head= head.next;
    }


    void deleteAtLast(){
        Node currentNode= head;
        while(currentNode.next.next!=null){
            currentNode= currentNode.next;
        }
        currentNode.next= null;
    }

    void insertAfterNode(int node, int data){
        Node newNode= new Node(data);
        Node currentNode= head;
        while(currentNode.data!=node){
            currentNode= currentNode.next;
        }

        newNode.next= currentNode.next;
        currentNode.next= newNode;

    }


    void display(){
        Node currentNode;
        currentNode= head;

        while(currentNode!=null){
            System.out.printf("%d\t", currentNode.data);
            currentNode= currentNode.next;
        }
        System.out.println();
    }
}


public class Node1 {
   public static void main(String[] args){
    linkList ll= new linkList();
 
    ll.insertAtBegining(23);
    ll.insertAtBegining(45);

    ll.insertAtLast(65);
    ll.insertAtLast(56);
    ll.insertAtPosition(12,2);
    
    // ll.deleteAtFirst();
    // ll.deleteAtFirst();
    // ll.deleteAtPosition(3);
    // ll.deleteAtLast();
    // ll.deleteAtLast();
    ll.insertAfterNode(23,100);
    ll.display();
    
   }
}