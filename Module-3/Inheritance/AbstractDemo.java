abstract class A {

    // Abstract method
    abstract void callme();

    // Concrete method is allowed in an abstract class
    void callmetoo()
    {
        System.out.println("This is a concrete method.");
    }
}

class B extends A {

    // Providing implementation for the abstract method
    @Override
    void callme() 
    {
        System.out.println("B's implementation of callme.");
    }
}
public class AbstractDemo 
{
    public static void main(String[] args) 
    {
        // Creating object of child class
        B b = new B();
        // Calling overridden abstract method
        b.callme();
        // Calling concrete method inherited from A
        b.callmetoo();
    }
}