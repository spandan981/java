class Outer {
    int num = 100; // data member of outer class

    // inner class
    class Inner {
        void show() {
            System.out.println("Value of num = " + num);
        }
    }
}

public class InnerClassExample2 {
    public static void main(String[] args) {
        // Create object of outer class
        Outer outer = new Outer();

        // Create object of inner class using outer object
        Outer.Inner inner = outer.new Inner();

        // Call method of inner class
        inner.show();
    }
}