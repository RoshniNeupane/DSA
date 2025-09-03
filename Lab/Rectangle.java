 class Rectangle1{
    int length;
    int breadth;
    int area;
    Rectangle1(int length,int breadth){
        this.length=length;
        this.breadth=breadth;

    }
    void Area(){
        System.out.println("Area is:"+length*breadth);
    }
}
public class Rectangle{


    public static void main(String[]args){
       Rectangle1 rectangle=new Rectangle1(10,20);
       rectangle.Area();
    }
    }