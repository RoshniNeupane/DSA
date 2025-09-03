public  class Stack{
   
    int maxsize;
    int top;
    int[]StackArray;
 
 Stack(int maxsize){
        this.maxsize=maxsize;
        top=-1;
        StackArray= new int[maxsize];
    }    
    boolean isEmpty(){
        if(top==-1)
            return true;
            else
            return false;
        }
     boolean isfull(){
            if(top==maxsize-1)
            return true;
            else
            return false;
        }
        void Push(int element){
        if(!isfull()){
        top++;
        StackArray[top]=element;
        System.out.println(element+"is pushed");
        } else
                       System.out.println("Stack is full");
        
        }
        void Pop(int element){
        if(!isEmpty()){
            element=StackArray[top];
            top=top-1;
            System.out.println(element+"is popped from stack");
        }else{
            System.out.println("Stack is empty");
        }


            public static void main(String[]args){
                for(int i=0;i<5;i++)
            //  System.out.println(isfull());
            Stack st=new Stack(5);
            st.Push();
            st.Pop();

            }
    }
}
