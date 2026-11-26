package p2;

class OtherPackage 
{
    OtherPackage() 
    {
        p1.Protection p = new p1.Protection();
        System.out.println("--- OtherPackage Constructor (Different Package Non-subclass) ---");
        // System.out.println("n = " + p.n); // ERROR: default member not accessible
        // System.out.println("n_pri = " + p.n_pri); // ERROR: private member not accessible
        // System.out.println("n_pro = " + p.n_pro); // ERROR: protected member not accessible
        System.out.println("n_pub = " + p.n_pub); // Accessible
    }
}