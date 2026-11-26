import java.util.Scanner;
public class OneDArrayInput 
{ 
	 public static void main(String args[]) 
	{
		Scanner sc = new Scanner(System.in);         // creating object of Scanner class 
		System.out.println("Enter length of Array: ");    
		int arrLength = sc.nextInt();    
		
		int[] anArray = new int[arrLength];    
		
		System.out.println("Enter the elements of the Array");    
		for (int i = 0; i < arrLength; i++) 
		{
			anArray[i] = sc.nextInt();         // taking array input 
		 }
		
		System.out.println("One dimensional array elements are:"); 
		 for (int i = 0; i <anArray.length; i++)
		 {
			System.out.print(anArray[i] + " "); // printing array elements 

		  }  
	     }
}
