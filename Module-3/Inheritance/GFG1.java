abstract class Base 
{
    final void fun() 
    {
        System.out.println("Base fun() called");
    }
}

class Derived extends Base 
{
    void fun1()
    {
        System.out.println("Overide");
    }
}

class GFG1 
{
    public static void main(String args[]) {
        // Creating object of abstract class
        Derived b = new Derived();
        // Calling method on object
        b.fun();
        b.fun1();
    }
}