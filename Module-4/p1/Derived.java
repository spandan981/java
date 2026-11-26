package p1;

class Derived extends Protection {
    Derived() {
        System.out.println("--- Derived Constructor (Same Package Subclass) ---");
        System.out.println("n = " + n);
        // System.out.println("n_pri = " + n_pri); // ERROR: private member not accessible
        System.out.println("n_pro = " + n_pro);
        System.out.println("n_pub = " + n_pub);
    }
}