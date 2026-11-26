public class ThrowableExample 
{

    public static void main(String[] args) 
    {
        System.out.println("--- Example 1: Catching an Exception via Throwable ---");
        try 
        {
            int result = 10 / 0; 
        } 
        catch (Throwable t) 
        {
            // Catching Throwable handles the exception
            printThrowableDetails(t);
        }
        System.out.println("\n--- Example 2: Catching an Error via Throwable ---");
        try 
        {
            // Intentionally triggering a StackOverflowError (subclass of Error -> Throwable)
            recursiveMethod();
        } 
        catch (Throwable t) 
        {
            // Catching Throwable also handles severe system errors
            printThrowableDetails(t);
        }
        
        System.out.println("\nProgram continues running normally...");
    }

    // Helper method to inspect methods available on the Throwable class
    public static void printThrowableDetails(Throwable t) {
        System.out.println("Caught a Throwable type: " + t.getClass().getName());
        System.out.println("Message: " + t.getMessage());
        
        // Prints the standard stack trace to the error stream
        System.out.print("Stack Trace: ");
        t.printStackTrace();
    }

    // A recursive method with no base case to trigger a StackOverflowError
    public static void recursiveMethod() 
    {
        recursiveMethod();
    }
}
