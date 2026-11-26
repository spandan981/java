interface Circle
{
    double pi=3.142;
    void calculate(int r);
    void display();
}

abstract class Demo implements Circle
{
    public void calculate(int r)
    {
        System.out.println(pi*r*r);
    }
}

class Sample extends Demo
{
    public void display()
    {
        System.out.println("Partial implementation example");
    }
}

public class I3
{
    public static void main(String[] args)
    {
        Sample s=new Sample();
        s.display();
        s.calculate(4);
    }
}