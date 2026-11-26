class ParentClass {

    ParentClass() {
        System.out.println("ParentClass constructor executed.");
    }
}

class ChildClass extends ParentClass {

    ChildClass() {
        System.out.println("ChildClass constructor executed.");
    }
}

public class OrderofExecution1 {

    public static void main(String[] args) {

        System.out.println("Order of constructor execution...");

        new ChildClass();
    }
}