interface A {
    void printA();
}

interface B {
    void printB();
}

class Child implements A, B {

    public void printA() {
        System.out.println("Computer");
    }

    public void printB() {
        System.out.println("Science");
    }
}

public class Multiple {
    public static void main(String[] args) {
        Child c = new Child();
        c.printA();
        c.printB();
    }
}