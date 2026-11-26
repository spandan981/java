interface Circle
{
    double pi=3.142;
    void calculate(int r);
    void display();
}

public class I2 implements Circle
{
    public void calculate(int r)
    {
        System.out.println(pi*r*r);
    }

    public void display()
    {
        System.out.println("Example 2");
    }

    public static void main(String[] args)
    {
        I2 a=new I2();
        a.calculate(4);
        a.display();
    }
}