class Base 
{
    public void display() 
    {
        System.out.println("Base class display method is called");
    }
}

class Derv1 extends Base {
    @Override
    public void display() {
        System.out.println("Derv1 class display method is called");
    }
}

class Derv2 extends Base {
    @Override
    public void display() {
        System.out.println("Derv2 class display method is called");
    }
}

public class Polymorphism {
    public static void main(String[] args) {

        // Base class reference
        Base ptr;

        // Reference to Derv1 object
        Derv1 d1 = new Derv1();

        // Reference to Derv2 object
        Derv2 d2 = new Derv2();

        // ptr refers to Derv1 object
        ptr = d1;
        ptr.display();

        // ptr refers to Derv2 object
        ptr = d2;
        ptr.display();
    }
}