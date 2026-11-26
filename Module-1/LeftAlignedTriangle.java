import java.util.Scanner;

public class LeftAlignedTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get number of rows from the user
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();

        // Outer loop for rows
        for (int i = 1; i <= rows; i++) {
            // Inner loop to print stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // Move to the next line after each row
            System.out.println();
        }

        sc.close(); // Close the scanner
    }
}
