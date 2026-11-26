import java.io.*;
import java.util.*;
class MatrixT
{   
	 public static void main(String args[])throws IOException    
	{        
		Scanner sc=new Scanner(System.in);        
		System.out.print("Enter row size");       
		 int r=sc.nextInt();        
		System.out.print("Entercolumn size");        
		int c=sc.nextInt();        
		int arr[][]=new int[r][c];        
		System.out.print("Enter elements of matrix");       
		 	for(int i=0;i<r;i++)       
		 	for(int j=0;j<c;j++)        
		arr[i][j]=sc.nextInt();        
		System.out.println(" matrix is");      
		  	for(int i=0;i<r;i++)       
		{           
			for(int j=0;j<c;j++)
			{                
					System.out.print(arr[i][j]+"\t\t");            
			}
		System.out.println();       
 		}
System.out.println("Transpose matrix is");        
for(int i=0;i<r;i++)       
 {            
	for(int j=0;j<c;j++)           
    {                
		System.out.print(arr[j][i]+"\t\t");            
	}            
		System.out.println();       
  }   
 }
}            
