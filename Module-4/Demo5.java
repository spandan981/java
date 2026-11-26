interface Inf1
{
    public void method1();
}

interface Inf2 extends Inf1
{
    public void method2();
}

public class Demo5 implements Inf2
{
    public void method1()
    {
        System.out.println("Running method1");
    }

    public void method2()
    {
        System.out.println("Running method2");
    }

    public static void main(String args[ ])
    {
       Demo5 d = new Demo5();
       d.method1();
       d.method2();
       
       Inf1 o = new Demo5();
       o.method1();
       //o.method2();

        Inf2 obj = new Demo5();
        obj.method1();
        obj.method2();
    }
}
