public class tryfinally {
    public static void main(String[] args) 
    {
        try 
        {
            // Block of code to monitor for errors
            System.out.println("Executing try block...");
            
            // Simulating an operation that throws an exception
            int result = 10 / 0; 
            System.out.println("Result: " + result);
        } 
        finally 
        {
            // Block of code to be executed after try block
            System.out.println("Finally block executed: Performing mandatory cleanup.");
        }
    }
}