import java.util.Scanner;

public class ReverseTriangle {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        // Ask the user for number of rows
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();

        // Outer loop for rows
        for (int i = rows; i >= 1; i--) 
            {
            // Inner loop for stars
            for (int j = 1; j <= i; j++) 
            {
                System.out.print("* ");
            }
            // Move to next line
            System.out.println();
        }

        sc.close(); // Close the scanner
    }
}