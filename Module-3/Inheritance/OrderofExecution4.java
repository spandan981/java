class ParentClass {

    int a;

    ParentClass(int x) {
        a = x;
    }
}

class ChildClass extends ParentClass {

    int b;

    ChildClass(int x, int y) {
        super(x);
        b = y;
    }

    void show() {
        System.out.println("Value of a : " + a);
        System.out.println("Value of b : " + b);
    }
}

public class OrderofExecution4 {

    public static void main(String[] args) {

        System.out.println("Order of constructor execution...");

        ChildClass d = new ChildClass(79, 89);

        d.show();
    }
}

