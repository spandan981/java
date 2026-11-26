public class Varaible 
{
    
    int data=99;
        static int a=1;
        void method()
        {
            int b=90;
            System.out.println("Local variable b = " + b);
        }
    public static void main(String args[])
    {
        System.out.println("Static variable a = " + Varaible.a);
        Varaible obj = new Varaible();
        System.out.println("Instance variable data = " + obj.data);
        obj.method();
    }
}
