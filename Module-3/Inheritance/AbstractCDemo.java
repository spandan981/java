abstract class Base 
{
   // Constructor of abstract class
    Base() 
    {
        System.out.println("Base Constructor Called");
    }

    // Abstract method
    abstract void fun();
}

class Derived extends Base {

    // Constructor of Derived class
    Derived() 
    {
        System.out.println("Derived Constructor Called");
    }

    // Implementing the abstract method
    @Override
    void fun() 
    {
        System.out.println("Derived fun() called");
    }
}
public class AbstractCDemo 
{
    public static void main(String[] args) 
    {
        // Creating object of Derived class
        Derived obj = new Derived();
        // Calling the implemented abstract method
        obj.fun();
    }
}