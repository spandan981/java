package p1;

class SamePackage {
    SamePackage() {
        Protection p = new Protection();
        System.out.println("--- SamePackage Constructor (Same Package Non-subclass) ---");
        System.out.println("n = " + p.n);
        // System.out.println("n_pri = " + p.n_pri); // ERROR: private member not accessible
        System.out.println("n_pro = " + p.n_pro);
        System.out.println("n_pub = " + p.n_pub);
    }
}