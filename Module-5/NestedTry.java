public class NestedTry 
{
    public static void main(String[] args) 
    {
        String[] data = {"100", "invalid_number", "300"};

        // Outer try block: Guards the overall array iteration process
        try {
            for (int i = 0; i <= data.length; i++) 
            { 
             
                try 
                {
                    int value = Integer.parseInt(data[i]);
                    System.out.println("Successfully processed item: " + value);
                } 
                catch (NumberFormatException e) 
                {
                    // Inner catch handles bad data locally so the loop can continue
                    System.out.println("Inner Catch: Invalid format for element '" + data[i] + "'. Skipping...");
                }

            }
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            // Outer catch handles overall array boundary issues
            System.out.println("Outer Catch: Array index limit reached. Stopping batch processing.");
        }

        System.out.println("Batch processing completed.");
    }
}