interface Circle
{
    double pi=3.142;
    void display(int r);
}

public class I1 implements Circle
{
    public void display(int r)
    {
        System.out.println(pi*r*r);
    }

    public static void main(String[] args)
    {
        I1 a=new I1();
        a.display(4);
    }
}