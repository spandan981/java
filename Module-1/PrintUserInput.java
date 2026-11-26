import java.util.Scanner;

public class PrintUserInput 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in); 		// Create Scanner object
        System.out.print("Enter a line: ");  		                  // Prompt user
        String input = sc.nextLine();      			  // Read user input
        System.out.println("You entered: " + input); 		// Print it
    }
}
