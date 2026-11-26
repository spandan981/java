import p1.Protection;
package p2;

class Protection2 extends p1.Protection {
    Protection2() {
        System.out.println("--- Protection2 Constructor (Different Package Subclass) ---");
        // System.out.println("n = " + n); // ERROR: default member not accessible across packages
        // System.out.println("n_pri = " + n_pri); // ERROR: private member not accessible
        System.out.println("n_pro = " + n_pro); // Accessible via inheritance
        System.out.println("n_pub = " + n_pub);
    }
}