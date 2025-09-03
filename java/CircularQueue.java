import java.util.Scanner;

public class circularQueue{
    static int rear;
    static int front;
    static int maxSize;
    static int cirQueue[];

    public circularQueue(int maxSize){
        this.maxSize= maxSize;
        rear= -1;
        front= -1;
        cirQueue= new int[maxSize]; 
    }

    static boolean isEmpty(){
        return front == -1 && rear == -1;
    }


    static boolean isFull(){
      if(front==(rear+1)%maxSize)
      return true;
      else
      return false;
    }



    static void adQue(int element){
        if(!isFull()){
            if(front==-1){
                front=0;
            }
           rear= (rear+1)%maxSize;
            cirQueue[rear]= element;
            System.out.println(element+" is added to queue");
        }
        else
        System.out.println("Queue is full cannot push element");
    }


    static void deQue(){
      int element= 0;

      if(!isEmpty()){
        element= cirQueue[front];
        front= (front+1)%maxSize;    
        System.out.println(element+ " is deleted from Queue");

      }

      else {
        System.out.println("Queue is empty");
      }

    }


    public static void Display(){
        int i;
        if(!isEmpty()){
          System.out.print("Queue list: ");
          for(i = front; i!=rear; i=(i+1)%maxSize){
            System.out.print(cirQueue[i]+" ");
          }
          System.out.print(cirQueue[i]+" ");
        }else{
          System.out.println("Queue is empty");
        }
      }


    public static void main(String[] args){
    circularQueue c= new circularQueue(3);

    adQue(5);
    adQue(6);
    adQue(1);
    deQue();
    deQue();
    
    // c.adQue(8);
    Display();

    // Scanner scan= new Scanner(System.in);
    // while(true){
    //     System.out.println("Menu:");
    //     System.out.println("1. adQueue:");
    //     System.out.println("2. deQueue");
    //     System.out.println("3. Display");


    //     System.out.println("Enter your choice:");
    //     int ch= scan.nextInt();

    //     switch(ch){
    //         case 1:
    //         System.out.println("Enter a number");
    //         int element= scan.nextInt();
    //         adQue(element);
    //         break;


    //         case 2:
    //         deQue();
    //         break;


    //         case 3:
    //         Display();
    //         break;


    //         default:
    //         System.out.println("Please enter a valid choice:");
        // }
    // }
    
       
    }


}