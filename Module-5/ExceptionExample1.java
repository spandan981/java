public class ExceptionExample1 
{
    public static void main(String[] args) {
        try 
        {
            String input = "0";
            int number = Integer.parseInt(input);
            int result = 100 / number; // May throw ArithmeticException
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) 
        {
            System.out.println("Error: Cannot divide by zero.");
        } 
        catch (NumberFormatException e) 
        {
            System.out.println("Error: Invalid number format.");
        } 
        finally 
        {
            System.out.println("Execution completed. Cleanup operations finished.");
        }
    }
}
