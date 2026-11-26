import java.util.Scanner;
public class StarRectangle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);  			// Create Scanner object

        // Take input for rows
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        // Take input for columns
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        // Print rectangle using nested for loop
        for (int i = 1; i <= rows; i++)
        {
            for (int j = 1; j <= cols; j++) 
            {
                System.out.print("* ");
            }
            System.out.println();  					// Move to next line after each row
        }
        sc.close();  						// Close the scanner
    }
}