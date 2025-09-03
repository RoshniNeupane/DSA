

public class TowerOfHanoi{
    static void TowerOfHanoi(int n,char source,char auxiliary,char destination){

        if(n==1){
            System.out.println("Source disk "+source +" is moved to destination "+ destination);
        }else{
          TowerOfHanoi(n-1,source,destination,auxiliary);
          System.out.println("Move nth disk from source "+source +" to destination "+ destination);
          TowerOfHanoi(n-1,auxiliary,source,destination);
        }
    }
    public static void main(String[]args){
        TowerOfHanoi.TowerOfHanoi(3,'a','b','c');
    }
}
