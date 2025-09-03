   class Node {
    int data;
    Node next;
    Node prev;

    public Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class LinkedList {
    Node head;
    Node tail;
    public LinkedList() {
        this.head = null;
        this.tail =null;
    }

    // Method to insert a node at the beginning of the list
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail= newNode;
            head.next = head;
            head.prev = head;

        } else {
            newNode.next = head;
            newNode.prev = tail;
            head.prev = newNode;
            head.next = newNode;
            head = newNode;
        }
    }

    // Method to print the circular doubly linked list
    public void printList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);
        System.out.println();
    }
    
//    public  void printList(){
//         Node currentNode;
//         currentNode= head;

//         do{
//             System.out.printf("%d\t", currentNode.data);
//             currentNode= currentNode.next;
//         }while(currentNode!=tail.next);
//         System.out.println();
// }
}

public class CircularDoublyLinkedList {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
         list.insertAtBeginning(2);
        list.insertAtBeginning(3);
        list.insertAtBeginning(4);

        System.out.println("Circular Doubly Linked List:");
        list.printList();
    }
}
