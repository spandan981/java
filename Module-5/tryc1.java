public class tryc1 
{
    public static void main(String[] args) 
    {
        try 
        {
            String invalidInput = "123abc";
            
            // Attempting to parse a non-numeric string into an integer
            int number = Integer.parseInt(invalidInput);
            System.out.println("Parsed number: " + number);
        } 
        catch (NumberFormatException e) {
            // Catches the error when parsing fails
            System.out.println("Error: Input string is not a valid integer.");
        }
    }
}