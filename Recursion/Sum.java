//Sum upto n number;
// import java.util.Scanner;
// public class Sum{
    
//     public static void main(String[]args){
//         Scanner keyboard=new Scanner(System.in);
         
//         System.out.println("Enter number");
//         int num = keyboard.nextInt();
//         System.out.println("Sum is:");
//         int sum=0;
//         for(int i=1;i<=num;i++){
//             sum=sum+i;
            
//         }
//         System.out.println(sum);
//     }
// }

//Sum using Recursion
//Find the sum of 1 to n number
// Java program to calculate the sum of
// the elements of the array recursively



class Sum {
	// recursive function
	public static int calculate_sum_using_recursion(int arr[], int i,
								int length)
	{
		// base condition - when reached end of the array
		// return 0
		if (i == length) {
			return 0;
		}
	
		// recursive condition - current element + sum of
		// (n-1) elements
	
		return arr[i]
		+ calculate_sum_using_recursion(arr, i + 1,length);
	
	}

	public static void main(String[] args)
	{
	
		int N = 5, total_sum = 0;
	
		// create 1-D array to store numbers
		int arr[] = { 89, 75, 82, 60, 95 };
	
		// call function to calculate sum
		total_sum = calculate_sum_using_recursion(arr, 0, N);
	
		// print total sum
		System.out.println("The total of N numbers is : "
						+ total_sum);
	}
}




// import java.util.Scanner;
// public class Sum{
//    public static void main(String[] args){
//    Scanner keyboard= new Scanner(System.in);
//    System.out.println("enter num");
//    int num= keyboard.nextInt();
//   //  System.out.println(num);
//   int sum=0;
//   for(int i=1;i<=num;i++){
//     sum=sum+i;
//   }  
//   System.out.println(sum); 
// } 

// }