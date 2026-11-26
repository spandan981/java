abstract class Base {

    // Final method cannot be overridden
    final void fun() {
        System.out.println("Base fun() called");
    }
}

class Derived extends Base {
    // No need to override fun()
}

public class AbstractFinal {

    public static void main(String[] args) {

        // Creating object of Derived class
        // using Base class reference
        Base b = new Derived();

        // Calling final method
        b.fun();
    }
}