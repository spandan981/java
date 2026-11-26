class Outer 
{
    static int x = 10;

    static class Inner 
    {
        void show() {
            System.out.println("Value of x = " + x);
        }
    }
}

public class InnerClassExample1 {
    public static void main(String[] args) 
    {
        Outer.Inner inner = new Outer.Inner(); // directly using Outer.Inner
        inner.show();
    }
}