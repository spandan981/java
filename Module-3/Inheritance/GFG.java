abstract class Helper 
{

    // Static method
    static void demofun() {
        System.out.println("Computer Science");
    }
}

public class GFG extends Helper 
{
    public static void main(String[] args) 
    {
        // Calling static method using the abstract class name
        Helper.demofun();
    }
}