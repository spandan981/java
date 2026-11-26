class DefaultAccess 
{
    int a = 25; // Default access variable
    String str = "Java"; // Default access variable

    boolean m1() { // Default access method
        return true;
    }
}
public class Default1 
{
    public static void main(String[] args) {
        DefaultAccess obj = new DefaultAccess();
        System.out.println("Value of a: " + obj.a); // Accessible
        System.out.println("Value of str: " + obj.str); // Accessible
        System.out.println("Method m1 returns: " + obj.m1()); // Accessible
    }
}