interface A
{
    void display( );
}

class B
{
    void method1( )
    {
        System.out.println("Running method1 of class B");
    }
}

class C6 extends B implements A
{
    public void display( )
    {
        System.out.println("Running display method of interface A");
    }

    public static void main(String[ ] args)
    {
        C6 obj=new C6( );
        obj.method1( );
        obj.display( );
    }
}
