public class OrderofExecution3 {

    // Default constructor
    OrderofExecution3() {
        this("CallParam");

        System.out.println("Default constructor executed.");
    }

    // Parameterized constructor
    OrderofExecution3(String str) {
        System.out.println("Parameterized constructor executed.");
    }

    public static void main(String[] args) {

        System.out.println("Order of constructor execution...");

        OrderofExecution3 obj = new OrderofExecution3();
    }
}
