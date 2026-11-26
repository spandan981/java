import java.util.Scanner;
 class Threedarray
{
   public static void main(String[] args)
   {
      int one, two, three, i, j, k;
      Scanner scan = new Scanner(System.in);
      System.out.println("---Enter the Size of Dimensions---\n");
      System.out.print("How many elements to store in each 1D array: ");
      one = scan.nextInt();
      System.out.print("How many 1D array to create: ");
      two = scan.nextInt();
      System.out.print("How many 2D array to create: ");
      three = scan.nextInt();
      
      int[][][] arr = new int[three][two][one];
      
      System.out.print("\nEnter " +(one*two*three)+ " Elements for 3D Array: ");
      for(i=0; i<three; i++)
      {
         for(j=0; j<two; j++)
         {
            for(k=0; k<one; k++)
               arr[i][j][k] = scan.nextInt();
         }
      }
      
      System.out.println("\nThe elements with its indexes are: ");
      for(i=0; i<three; i++)
      {
         for(j=0; j<two; j++)
         {
            for(k=0; k<one; k++)
               System.out.print("arr["+i+"]["+j+"]["+k+"] = " +arr[i][j][k]+"\t");
            System.out.print("\n");
         }
      }
   }
}
