class Base 
{
    public void display() 
    {
        System.out.println("Base class display method is called");
    }
}
class Derv1 extends Base 
{
    public void display() {
        System.out.println("Derv1 class display method is called");
    }
}
class Derv2 extends Base {
    public void display() {
        System.out.println("Derv2 class display method is called");
    }
}
public class SuperRef {
    public static void main(String[] args) 
    {
        Base ptr;  // parent reference
        Derv1 d1 = new Derv1();  //child object1
        Derv2 d2 = new Derv2();  // child object2
        ptr= d1;   // copying child objet1 refernece to parent reference
        d1.display(); 
        ptr =d2;  // coping child object2 reference to parent reference
        ptr.display();
       
    }
}